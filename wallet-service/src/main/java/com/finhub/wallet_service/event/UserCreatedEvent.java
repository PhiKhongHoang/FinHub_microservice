package com.finhub.wallet_service.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCreatedEvent {
    private String userId;
    private String fullName;
    private String email;
    private String phoneNumber;
}