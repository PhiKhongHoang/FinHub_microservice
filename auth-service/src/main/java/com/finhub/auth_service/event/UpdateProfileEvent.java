package com.finhub.auth_service.event;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateProfileEvent {
    String userId;
    String profileUuid;
    String fullName;
    String phoneNumber;
    Boolean active;

    List<String> roles;
}
