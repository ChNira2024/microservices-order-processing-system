package com.microservice.notification.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/notify")
@Slf4j
public class NotificationController {

    @PostMapping
    public String notifyUser() {
        log.info("Notification sent");
        return "NOTIFIED";
    }
}
