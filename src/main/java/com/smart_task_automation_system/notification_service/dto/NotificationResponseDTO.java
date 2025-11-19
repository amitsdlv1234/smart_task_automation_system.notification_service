package com.smart_task_automation_system.notification_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationResponseDTO {
    private String status;
    private String detail;
}
