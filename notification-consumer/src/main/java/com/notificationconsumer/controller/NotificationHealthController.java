package com.notificationconsumer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationHealthController {

    @GetMapping("/api/notification/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Notification Consumer is up");
    }
}
