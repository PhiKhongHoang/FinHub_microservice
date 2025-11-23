package com.finhub.notification_service.event;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ProfileCreationFailedEvent {
    private Long userId;
    private String reason;
}
