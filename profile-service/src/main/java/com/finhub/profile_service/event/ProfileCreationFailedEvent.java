package com.finhub.profile_service.event;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ProfileCreationFailedEvent {
    private String userId;
    private String reason;
}
