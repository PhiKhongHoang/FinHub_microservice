package com.finhub.profile_service.listener;

import com.finhub.profile_service.entity.Profile;
import com.finhub.profile_service.event.*;
import com.finhub.profile_service.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProfileCreateListener {

    private final ProfileService profileService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    // Nhận event bắt đầu saga
    @KafkaListener(
            topics = "user-created-topic",
            groupId = "profile-group",
            containerFactory = "userCreatedEventListenerFactory"
    )
    public void onUserCreated(UserCreatedEvent ev) {
        try {
            Profile p = profileService.create(ev);
            kafkaTemplate.send("profile-created-topic", new ProfileCreatedEvent(ev.getUserId(), ev.getFullName(), ev.getEmail()));
            log.info("✅ Profile created for userId={}", ev.getUserId());
        } catch (Exception ex) {
            log.error("❌ Failed to create profile userId={}: {}", ev.getUserId(), ex.getMessage());
            kafkaTemplate.send("profile-create-failed-topic",
                    new ProfileCreationFailedEvent(ev.getUserId(), ex.getMessage()));
        }
    }

    // Rollback khi auth publish user-create-failed-topic
    @KafkaListener(
            topics = "user-create-failed-topic",
            groupId = "profile-group",
            containerFactory = "userCreateFailedEventListenerFactory"
    )
    public void onUserCreateFailed(UserCreateFailedEvent ev) {
        try {
            profileService.deleteByUserId(ev.getUserId());
            log.warn("🔄 Profile rolled back for userId={}", ev.getUserId());
        } catch (Exception ex) {
            log.error("⚠️ Failed to rollback profile userId={}: {}", ev.getUserId(), ex.getMessage());
        }
    }

}


