package com.finhub.profile_service.service.impl;

import com.finhub.profile_service.dto.request.UpdateProfileRequest;
import com.finhub.profile_service.dto.response.ProfileResponse;
import com.finhub.profile_service.entity.Profile;
import com.finhub.profile_service.event.UserCreatedEvent;
import com.finhub.profile_service.exception.AppException;
import com.finhub.profile_service.exception.ErrorCode;
import com.finhub.profile_service.mapper.ProfileMapper;
import com.finhub.profile_service.repository.ProfileRepository;
import com.finhub.profile_service.service.ProfileService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
@Transactional
public class ProfileServiceImpl implements ProfileService {
    ProfileMapper profileMapper;
    ProfileRepository profileRepository;

    @Override
    public Profile create(UserCreatedEvent event) {
        Profile profile = profileMapper.fromEvent(event);
        return profileRepository.save(profile);
    }


    @Override
    @Cacheable(value = "getProfile", key = "'all'")
    public ProfileResponse getByUuid(String uuid) {
        Profile profile = findByUuid(uuid);
        System.out.println("⏳ Querying DB...");
        return profileMapper.toResponse(profile);
    }


    @Override
    public ProfileResponse getByUserId(String userId) {
        Profile profile = findByUserId(userId);

        return profileMapper.toResponse(profile);
    }

    @Override
    public Page<ProfileResponse> search(String keyword, Boolean isActive, Pageable pageable) {
        Page<Profile> profiles = profileRepository.search(keyword, isActive, pageable);
        List<ProfileResponse> responses = profiles.getContent()
                .stream()
                .map(profileMapper::toResponse)
                .toList();
        return new PageImpl<>(responses, pageable, profiles.getTotalElements());
    }

    @Override
    public ProfileResponse update(String uuid, UpdateProfileRequest request) {
        Profile existing = findByUuid(uuid);

        existing.setFullName(request.getFullName());
        existing.setPhoneNumber(request.getPhoneNumber());
        existing.setActive(request.getActive());

        Profile updated = profileRepository.save(existing);
        return profileMapper.toResponse(updated);
    }

    @Override
    public void deleteByUserId(String userId) {

        // Nếu không có profile → vẫn xem như đã delete thành công (idempotent)
        if (!profileRepository.existsByUserId(userId)) {
            return;
        }

        profileRepository.deleteByUserId(userId);
    }


    // -------- Private Helpers --------
    private Profile findByUuid(String uuid) {
        return profileRepository.findByUuid(uuid)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

    private Profile findByUserId(String userId) {
        return profileRepository.findByUserId(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

}
