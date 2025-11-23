package com.finhub.auth_service.service.impl;

import com.finhub.auth_service.dto.request.ChangePasswordRequest;
import com.finhub.auth_service.dto.request.UserCreationRequest;
import com.finhub.auth_service.dto.response.UserResponse;
import com.finhub.auth_service.entity.Role;
import com.finhub.auth_service.entity.User;
import com.finhub.auth_service.event.UserCreatedEvent;
import com.finhub.auth_service.event.DeleteProfileEvent;
import com.finhub.auth_service.exception.AppException;
import com.finhub.auth_service.exception.ErrorCode;
import com.finhub.auth_service.mapper.ProfileMapper;
import com.finhub.auth_service.mapper.UserMapper;
import com.finhub.auth_service.repository.RoleRepository;
import com.finhub.auth_service.repository.UserRepository;
import com.finhub.auth_service.repository.httpclient.ProfileClient;
import com.finhub.auth_service.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class UserServiceImpl implements UserService {
    UserRepository userRepository;
    RoleRepository roleRepository;
    UserMapper userMapper;
    ProfileMapper profileMapper;
    PasswordEncoder passwordEncoder;
    ProfileClient profileClient;
    KafkaTemplate<String, Object> kafkaTemplate;

    // Tạo user và publish user-created-topic để bắt đầu saga
    @Override
    @Transactional
    public UserResponse createUser(UserCreationRequest req) {

        User user = userRepository.save(userMapper.toUser(req));

        user.setPassword(passwordEncoder.encode(req.getPassword()));
        HashSet<Role> roles = new HashSet<>();

        roles.add(new Role("USER", "Role user"));

        user.setRoles(roles);

        // Publish UserCreatedEvent (start saga)
        UserCreatedEvent event = UserCreatedEvent.builder()
                .userId(user.getId())
                .fullName(req.getFullName())
                .email(user.getEmail())
                .phoneNumber(req.getPhoneNumber())
                .build();

        try {
            kafkaTemplate.send("user-created-topic", event);
            log.info("📨 Published UserCreatedEvent: userId={}", user.getId());
        } catch (Exception e) {
            log.error("⚠️ Failed to publish UserCreatedEvent for userId={}: {}", user.getId(), e.getMessage(), e);
            // nếu muốn, bạn có thể throw exception để rollback user, hoặc không throw nếu muốn commit user anyway
        }

        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse getMyInfo() {
        var context = SecurityContextHolder.getContext();
        String userId = context.getAuthentication().getName();

        User user = userRepository.findById(userId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse changePassword(String userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(String userId) {

        // 1. Kiểm tra user tồn tại
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        // 2. Gửi event yêu cầu Profile Service xóa profile
        DeleteProfileEvent event = DeleteProfileEvent.builder()
                .userId(userId)
                .build();

        kafkaTemplate.send("profile-delete-topic", event);
        log.info("📨 Published DeleteProfileEvent: userId={}", userId);

        // 🔥 CHÚ Ý: KHÔNG xóa user ở đây
    }


    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getUsers() {
        log.info("In method get Users");
        return userRepository.findAll().stream().map(userMapper::toUserResponse).toList();
    }

    @Override
    public UserResponse getUser(String id) {
        return userMapper.toUserResponse(
                userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED)));
    }

}
