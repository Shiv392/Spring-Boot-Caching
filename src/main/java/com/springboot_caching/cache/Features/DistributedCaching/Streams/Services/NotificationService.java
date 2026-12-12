package com.springboot_caching.cache.Features.DistributedCaching.Streams.Services;

import java.util.Map;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.springboot_caching.cache.Features.DistributedCaching.Streams.Classes.NotificationEvent;

@Service
public class NotificationService {
    private final StringRedisTemplate redisTemplate;

    public NotificationService(
        StringRedisTemplate _redisTemplate
    ){
        this.redisTemplate = _redisTemplate;
    }


    //prdocuer methods to send event data into the emiail-notification stream
    public <T> boolean sendEmailNotification(NotificationEvent<T> notification){
        Map<String, String> event = Map.of(
            "message", notification.message(),
            "recipient" , notification.recipient(),
            "message-id", String.valueOf(notification.id())
        );

        this.redisTemplate.opsForStream().add("email-notification", event);
        return true;
    }


    //prdocuer methods to send event data into the slack-notification stream
    public <T> boolean sendSlackNotificaiton(NotificationEvent<T> notification){
        Map<String, String>event = Map.of(
            "message", notification.message(),
            "recipient" , notification.recipient(),
            "message-id" , String.valueOf(notification.id())
        );

        this.redisTemplate.opsForStream().add("slack-notification", event);
        return true;
    }
}
