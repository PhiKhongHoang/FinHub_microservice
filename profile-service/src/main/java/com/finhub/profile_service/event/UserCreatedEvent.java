package com.finhub.profile_service.event;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCreatedEvent {
    private String userId;
    private String fullName;
    private String email;
    private String phoneNumber;
}