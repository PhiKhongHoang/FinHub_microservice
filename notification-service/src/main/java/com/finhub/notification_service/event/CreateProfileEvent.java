package com.finhub.notification_service.event;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CreateProfileEvent {
    private Long userId;
    private String fullName;
    private String email;
    private String phone;
}
