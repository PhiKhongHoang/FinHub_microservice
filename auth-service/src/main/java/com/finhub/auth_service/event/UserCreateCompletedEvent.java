package com.finhub.auth_service.event;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCreateCompletedEvent {
    private String userId;
}