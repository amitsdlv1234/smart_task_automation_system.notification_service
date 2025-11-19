package com.smart_task_automation_system.notification_service.controller;

import com.smart_task_automation_system.notification_service.dto.NotificationRequestDTO;
import com.smart_task_automation_system.notification_service.dto.NotificationResponseDTO;
import com.smart_task_automation_system.notification_service.service.NotificationService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    @PostMapping("/send")
    public ResponseEntity<NotificationResponseDTO> send(@RequestBody NotificationRequestDTO dto) {
        return ResponseEntity.ok(service.send(dto));
    }
}
