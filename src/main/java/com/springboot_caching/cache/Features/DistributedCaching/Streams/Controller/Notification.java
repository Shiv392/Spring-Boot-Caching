package com.springboot_caching.cache.Features.DistributedCaching.Streams.Controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_caching.cache.Features.DistributedCaching.Streams.Classes.NotificationEvent;
import com.springboot_caching.cache.Features.DistributedCaching.Streams.Services.NotificationService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;


@RestController
@RequestMapping("/api/redis-stream/notification")
public class Notification {

    private final NotificationService notificationService;

    public Notification(
        NotificationService _notificationService
    ){
        this.notificationService = _notificationService;
    }
    
    @PostMapping("/email")
    public ResponseEntity<GlobalApiResponse> sendEmail(@RequestParam String message, @RequestParam String recipient) {
        
        this.notificationService.sendEmailNotification(new NotificationEvent(message, recipient, UUID.randomUUID().toString()));
        return ResponseEntity.status(201)
        .body(
            new GlobalApiResponse(
                "email has been sent to "+recipient,
                true,
                null
            )
        );
    }

    @PostMapping("/slack")
    public ResponseEntity<GlobalApiResponse> sendSlack(@RequestParam String message, @RequestParam String recipient) {
        
        this.notificationService.sendSlackNotificaiton(new NotificationEvent(message, recipient, UUID.randomUUID().toString()));
        return ResponseEntity.status(201)
        .body(
            new GlobalApiResponse(
                "email has been sent to "+recipient,
                true,
                null
            )
        );
    }
    
}
