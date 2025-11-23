package com.finhub.profile_service.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProfileResponse {
    String uuid;
    String userId;
    String fullName;
    String phoneNumber;
    Boolean active;
//    Instant createdAt;
//    Instant updatedAt;
}
