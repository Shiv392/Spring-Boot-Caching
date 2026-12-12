package com.springboot_caching.cache.Features.DistributedCaching.Streams.Services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.springboot_caching.cache.Features.DistributedCaching.Streams.Classes.NotificationEvent;

@Service
public class NotificationService {
    private final StringRedisTemplate redisTemplate;
    private final String emailStreamName;
    private final String slackStreamName;

    public NotificationService(
        StringRedisTemplate _redisTemplate,
        @Value("${app.redis-stream-name.email}") String _emailStreamName,
        @Value("${app.redis-stream-name.slack}") String _slackStreamName
    ){
        this.redisTemplate = _redisTemplate;
        this.emailStreamName = _emailStreamName;
        this.slackStreamName = _slackStreamName;
    }


    //prdocuer methods to send event data into the emiail-notification stream
    public <T> boolean sendEmailNotification(NotificationEvent<T> notification){
        Map<String, String> event = Map.of(
            "message", notification.message(),
            "recipient" , notification.recipient(),
            "message-id", String.valueOf(notification.id())
        );

        this.redisTemplate.opsForStream().add(this.emailStreamName, event);
        return true;
    }


    //prdocuer methods to send event data into the slack-notification stream
    public <T> boolean sendSlackNotificaiton(NotificationEvent<T> notification){
        Map<String, String>event = Map.of(
            "message", notification.message(),
            "recipient" , notification.recipient(),
            "message-id" , String.valueOf(notification.id())
        );

        this.redisTemplate.opsForStream().add(this.slackStreamName, event);
        return true;
    }
}
