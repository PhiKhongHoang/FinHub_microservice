package com.finhub.auth_service.mapper;

import com.finhub.auth_service.dto.request.ProfileCreationRequest;
import com.finhub.auth_service.dto.request.UserCreationRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreationRequest toProfileCreationRequest(UserCreationRequest request);
}
