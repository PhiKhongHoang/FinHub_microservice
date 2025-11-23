package com.finhub.auth_service.repository.httpclient;

import com.finhub.auth_service.dto.ApiResponse;
import com.finhub.auth_service.dto.request.ProfileCreationRequest;
import com.finhub.auth_service.dto.response.ProfileResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "profile-service")
public interface ProfileClient {

    @PostMapping("/api/v1/profiles")
    ApiResponse<ProfileResponse> createProfile(@RequestBody ProfileCreationRequest request);

}