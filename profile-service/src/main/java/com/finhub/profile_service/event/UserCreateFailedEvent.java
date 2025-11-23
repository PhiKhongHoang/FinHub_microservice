package com.finhub.profile_service.event;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCreateFailedEvent {
    private String userId;
    private String reason;
}
