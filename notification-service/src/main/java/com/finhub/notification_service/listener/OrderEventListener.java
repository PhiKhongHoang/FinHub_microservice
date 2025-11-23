package com.finhub.notification_service.listener;

import com.finhub.notification_service.event.ProfileCreatedEvent;
import com.finhub.notification_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.MailException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener {

    private final EmailService emailService;

    @KafkaListener(
            topics = "profile-created-topic",
            groupId = "notification-group",
            containerFactory = "profileCreatedEventListenerFactory"
    )
    public void handleOrderEvent(ProfileCreatedEvent event) {
        log.info("📨 Nhận được event từ Kafka: {}", event);

        try {
            // Thực hiện gửi email
            emailService.sendCreatedProfileEmail(event);
        } catch (MailException e) {
            // Bắt lỗi gửi email, log và không throw ra
            log.error("❌ Gửi email thất bại cho {}: {}", event.getEmail(), e.getMessage());
        } catch (Exception e) {
            // Bắt các lỗi khác để listener không crash
            log.error("❌ Lỗi khi xử lý ProfileCreatedEvent: {}", e.getMessage(), e);
        }
    }

}

