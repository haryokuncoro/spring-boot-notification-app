package com.project.kafka_notification.controller;

import com.project.kafka_notification.producer.NotificationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationProducer producer;

    @PostMapping
    public String sendNotification(@RequestParam String message) {
        producer.sendMessage(message);
        return "Notification sent!";
    }

    @GetMapping
    public String test() {
        return "Notification endpoint is working!";
    }
}