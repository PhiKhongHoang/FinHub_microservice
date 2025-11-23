package com.finhub.profile_service.controller;

import com.finhub.profile_service.dto.ApiResponse;
import com.finhub.profile_service.dto.PageResponse;
import com.finhub.profile_service.dto.request.UpdateProfileRequest;
import com.finhub.profile_service.dto.response.ProfileResponse;
import com.finhub.profile_service.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class ProfileController {

    ProfileService profileService;

    // -------- GET BY ID --------
    @GetMapping("/{uuid}")
    public ResponseEntity<ApiResponse<ProfileResponse>> getById(@PathVariable String uuid) {
        ProfileResponse response = profileService.getByUuid(uuid);
        return ResponseEntity.ok(ApiResponse.<ProfileResponse>builder()
                .message("Get user successfully")
                .result(response)
                .build());
    }

    // -------- GET BY USER ID --------
    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<ProfileResponse>> getByUserId(@PathVariable String userId) {
        ProfileResponse response = profileService.getByUserId(userId);
        return ResponseEntity.ok(ApiResponse.<ProfileResponse>builder()
                .message("Get profile by user id successfully")
                .result(response)
                .build());
    }

    // -------- SEARCH / PAGINATION --------
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PageResponse<ProfileResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProfileResponse> result = profileService.search(keyword, isActive, pageable);

        PageResponse<ProfileResponse> pageResponse = PageResponse.<ProfileResponse>builder()
                .data(result.getContent())
                .currentPage(result.getNumber())
                .pageSize(result.getSize())
                .totalElements(result.getTotalElements())
                .totalPages(result.getTotalPages())
                .build();

        return ResponseEntity.ok(ApiResponse.<PageResponse<ProfileResponse>>builder()
                .message("Search users successfully")
                .result(pageResponse)
                .build());
    }

    // -------- UPDATE PROFILE --------
    @PutMapping("/{uuid}")
    public ResponseEntity<ApiResponse<ProfileResponse>> update(
            @PathVariable String uuid,
            @RequestBody UpdateProfileRequest request) {

        ProfileResponse response = profileService.update(uuid, request);
        return ResponseEntity.ok(ApiResponse.<ProfileResponse>builder()
                .message("Update profile successfully")
                .result(response)
                .build());
    }
    
}
