package com.finhub.auth_service.service;
import com.finhub.auth_service.dto.request.ChangePasswordRequest;
import com.finhub.auth_service.dto.request.UserCreationRequest;
import com.finhub.auth_service.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreationRequest request);
    UserResponse getMyInfo();
    UserResponse changePassword(String userId, ChangePasswordRequest request);
    void deleteUser(String userId);
    List<UserResponse> getUsers();
    UserResponse getUser(String id);
}
