package com.smart_task_automation_system.notification_service.dto;

import lombok.Data;

@Data
public class NotificationRequestDTO {
    private String to;
    private String subject;
    private String message;
    private String type;  // LOG or EMAIL (future: SMS)
}
