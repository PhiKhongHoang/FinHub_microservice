package com.finhub.auth_service.listener;

import com.finhub.auth_service.event.*;
import com.finhub.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * UserCreateListener: theo dõi success/fail từng userId.
 * Khi phát hiện fail -> publish user-create-failed-topic -> delete user
 * Khi cả 2 success -> publish user-create-completed-topic (notify)
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class UserCreateListener {

    private final UserRepository userRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    // Simple in-memory state: userId -> [profileOk, walletOk]
    private final ConcurrentHashMap<String, SagaState> states = new ConcurrentHashMap<>();

    record SagaState(boolean profileOk, boolean walletOk) {
        SagaState withProfile(boolean v){ return new SagaState(v, this.walletOk); }
        SagaState withWallet(boolean v){ return new SagaState(this.profileOk, v); }
    }

    private SagaState getOrCreate(String userId){
        return states.computeIfAbsent(userId, id -> new SagaState(false, false));
    }

    @KafkaListener(
            topics = "profile-created-topic",
            groupId = "auth-group",
            containerFactory = "profileCreatedEventListenerFactory"
    )
    public void onProfileCreated(ProfileCreatedEvent ev){
        log.info("✅ profile-created-topic for userId={}", ev.getUserId());
        SagaState s = getOrCreate(ev.getUserId()).withProfile(true);
        states.put(ev.getUserId(), s);
        checkAndComplete(ev.getUserId(), s);
    }

    @KafkaListener(
            topics = "wallet-created-topic",
            groupId = "auth-group",
            containerFactory = "walletCreatedEventListenerFactory"
    )
    public void onWalletCreated(WalletCreatedEvent ev){
        log.info("✅ wallet-created-topic for userId={}", ev.getUserId());
        SagaState s = getOrCreate(ev.getUserId()).withWallet(true);
        states.put(ev.getUserId(), s);
        checkAndComplete(ev.getUserId(), s);
    }

    @KafkaListener(
            topics = "profile-create-failed-topic",
            groupId = "auth-group",
            containerFactory = "profileCreationFailedEventListenerFactory"
    )
    public void onProfileFailed(ProfileCreationFailedEvent ev){
        log.error("❌ profile-create-failed-topic for userId={}, reason={}", ev.getUserId(), ev.getReason());
        // publish user-create-failed-topic để tất cả service rollback
        UserCreateFailedEvent fail = UserCreateFailedEvent.builder()
                .userId(ev.getUserId())
                .reason("PROFILE_FAILED:" + ev.getReason())
                .build();
        kafkaTemplate.send("user-create-failed-topic", fail);
        // delete user local
        rollbackAuth(ev.getUserId());
    }

    @KafkaListener(
            topics = "wallet-create-failed-topic",
            groupId = "auth-group",
            containerFactory = "walletCreationFailedEventListenerFactory"
    )
    public void onWalletFailed(WalletCreationFailedEvent ev){
        log.error("❌ wallet-create-failed-topic for userId={}, reason={}", ev.getUserId(), ev.getReason());
        UserCreateFailedEvent fail = UserCreateFailedEvent.builder()
                .userId(ev.getUserId())
                .reason("WALLET_FAILED:" + ev.getReason())
                .build();
        kafkaTemplate.send("user-create-failed-topic", fail);
        rollbackAuth(ev.getUserId());
    }

    private void checkAndComplete(String userId, SagaState s){
        if (s.profileOk && s.walletOk) {
            log.info("🎉 Saga COMPLETE for userId={}", userId);
            kafkaTemplate.send("user-create-completed-topic", new UserCreateCompletedEvent(userId));
            // cleanup state
            states.remove(userId);
        }
    }

    private void rollbackAuth(String userId){
        try {
            if (userRepository.existsById(userId)) {
                userRepository.deleteById(userId);
                log.warn("🔄 Rollback Auth user record userId={}", userId);
            }
            // remove state if any
            states.remove(userId);
        } catch (Exception e){
            log.error("⚠️ Lỗi rollback auth userId={}: {}", userId, e.getMessage(), e);
        }
    }

}
