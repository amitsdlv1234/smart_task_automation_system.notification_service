package com.smart_task_automation_system.notification_service.service;

import com.smart_task_automation_system.notification_service.dto.NotificationRequestDTO;
import com.smart_task_automation_system.notification_service.dto.NotificationResponseDTO;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final JavaMailSender mailSender;

    public NotificationResponseDTO send(NotificationRequestDTO dto) {

        if ("EMAIL".equalsIgnoreCase(dto.getType())) {
            sendEmail(dto);
            return NotificationResponseDTO.builder()
                    .status("SUCCESS")
                    .detail("Email sent to " + dto.getTo())
                    .build();
        }

        System.out.println("====== LOG NOTIFICATION ======");
        System.out.println("To: " + dto.getTo());
        System.out.println("Subject: " + dto.getSubject());
        System.out.println("Message: " + dto.getMessage());
        System.out.println("==============================");

        return NotificationResponseDTO.builder()
                .status("SUCCESS")
                .detail("Logged notification")
                .build();
    }

    private void sendEmail(NotificationRequestDTO dto) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(dto.getTo());
        msg.setSubject(dto.getSubject());
        msg.setText(dto.getMessage());
        mailSender.send(msg);
    }
}
