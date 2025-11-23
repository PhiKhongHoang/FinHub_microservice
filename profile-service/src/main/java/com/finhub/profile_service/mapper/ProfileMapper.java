package com.finhub.profile_service.mapper;

import com.finhub.profile_service.dto.response.ProfileResponse;
import com.finhub.profile_service.entity.Profile;
import com.finhub.profile_service.event.UserCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileResponse toResponse(Profile entity);

    // SAGA event mapping
    @Mapping(target = "id", ignore = true)
    Profile fromEvent(UserCreatedEvent event);

}
