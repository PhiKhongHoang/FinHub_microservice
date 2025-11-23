package com.finhub.notification_service.service;

import com.finhub.notification_service.event.ProfileCreatedEvent;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendCreatedProfileEmail(ProfileCreatedEvent event) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom("hello@demomailtrap.co");
            helper.setTo(event.getEmail());
            helper.setSubject("Welcome to FinHub" + event.getFullName());

            String body = "<p>Xin chào <b>" + event.getFullName() + "</b>,</p>" +
                    "<p>Chào mừng bạn đến với FinHub! Tài khoản của bạn đã được tạo thành công.</p>" +
                    "<p>Chúng tôi rất vui được hỗ trợ bạn trên hành trình tài chính của mình.</p>" +
                    "<br>" +
                    "<p>Trân trọng,</p>" +
                    "<p>Đội ngũ FinHub</p>";

            helper.setText(body, true);

            mailSender.send(message);
            System.out.println("📧 Gửi email thành công!");

        } catch (MessagingException e) {
            System.err.println("❌ Gửi email thất bại: " + e.getMessage());
        }
    }

}
