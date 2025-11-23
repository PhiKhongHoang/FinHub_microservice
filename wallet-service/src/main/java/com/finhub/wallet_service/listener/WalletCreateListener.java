package com.finhub.wallet_service.listener;

import com.finhub.wallet_service.dto.response.WalletResponse;
import com.finhub.wallet_service.entity.Wallet;
import com.finhub.wallet_service.event.UserCreateFailedEvent;
import com.finhub.wallet_service.event.UserCreatedEvent;
import com.finhub.wallet_service.event.WalletCreatedEvent;
import com.finhub.wallet_service.event.WalletCreationFailedEvent;
import com.finhub.wallet_service.service.WalletService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class WalletCreateListener {

    private final WalletService walletService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(
            topics = "user-created-topic",
            groupId = "wallet-group",
            containerFactory = "userCreatedEventListenerFactory"
    )
    public void onUserCreated(UserCreatedEvent ev) {
        try {
            WalletResponse w = walletService.create(ev);

            kafkaTemplate.send("wallet-created-topic", new WalletCreatedEvent(ev.getUserId()));
            log.info("💰 Wallet created for userId={}", ev.getUserId());
        } catch (Exception ex) {
            log.error("❌ Failed to create wallet userId={}: {}", ev.getUserId(), ex.getMessage());
            kafkaTemplate.send("wallet-create-failed-topic",
                    new WalletCreationFailedEvent(ev.getUserId(), ex.getMessage()));
        }
    }

    @KafkaListener(
            topics = "user-create-failed-topic",
            groupId = "wallet-group",
            containerFactory = "userCreateFailedEventListenerFactory"
    )
    public void onUserCreateFailed(UserCreateFailedEvent ev) {
        try {
            walletService.deleteByUserId(ev.getUserId());

            log.warn("🔄 Wallet rolled back for userId={}", ev.getUserId());
        } catch (Exception ex) {
            log.error("⚠️ Failed to rollback wallet userId={}: {}", ev.getUserId(), ex.getMessage());
        }
    }

}


