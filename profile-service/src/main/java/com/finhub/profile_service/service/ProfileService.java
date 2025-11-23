package com.finhub.profile_service.service;

import com.finhub.profile_service.dto.request.UpdateProfileRequest;
import com.finhub.profile_service.dto.response.ProfileResponse;
import com.finhub.profile_service.entity.Profile;
import com.finhub.profile_service.event.UserCreatedEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProfileService {
    Profile create(UserCreatedEvent event);
    ProfileResponse getByUuid(String uuid);
    ProfileResponse getByUserId(String userId);
    Page<ProfileResponse> search(String keyword, Boolean isActive, Pageable pageable);
    ProfileResponse update(String uuid, UpdateProfileRequest request);
    void deleteByUserId(String userId);
}
