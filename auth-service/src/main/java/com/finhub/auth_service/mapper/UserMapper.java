package com.finhub.auth_service.mapper;

import com.finhub.auth_service.dto.request.UserCreationRequest;
import com.finhub.auth_service.dto.request.ChangePasswordRequest;
import com.finhub.auth_service.dto.response.UserResponse;
import com.finhub.auth_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);

    @Mapping(target = "roles", ignore = true)
    void updateUser(@MappingTarget User user, ChangePasswordRequest request);
}
