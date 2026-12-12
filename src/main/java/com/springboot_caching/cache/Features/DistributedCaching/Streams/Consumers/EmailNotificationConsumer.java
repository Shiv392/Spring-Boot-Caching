package com.springboot_caching.cache.Features.DistributedCaching.Streams.Consumers;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.springboot_caching.cache.Features.DistributedCaching.Streams.Classes.ConsumeNotificationEvent;

import tools.jackson.databind.ObjectMapper;


@Service
public class EmailNotificationConsumer {

    private final Logger logger = LoggerFactory.getLogger(EmailNotificationConsumer.class);
    private final ObjectMapper objectMapper;
    private final StringRedisTemplate redisTemplate;
    private final String emailStreamName;
    private final String emailConsumerGroup;

    public EmailNotificationConsumer(
        ObjectMapper _objectMapper,
        StringRedisTemplate _redisTemplate,
        @Value("${app.redis-stream-name.email}") String _emailStreamName,
        @Value("${app.consumer-group.email}") String emailConsumerGroup
    ){
        this.objectMapper = _objectMapper;
        this.redisTemplate = _redisTemplate;
        this.emailStreamName = _emailStreamName;
        this.emailConsumerGroup = emailConsumerGroup;
    }

    public void consume(MapRecord<String, String, String>record){

        //get the event value using getValue() of type map
        Map<String, String>event = record.getValue();

        //get data from the event 
        String message = event.get("message");
        String recipient = event.get("recipient");
        String message_id = event.get("message-id");

        //get the record id using getId();
        RecordId eventId = record.getId();

        ConsumeNotificationEvent consumerEvent = new ConsumeNotificationEvent(
            message,
            recipient,
            message_id,
            eventId
        );

        //also acknowledge after sending email
        this.redisTemplate.opsForStream().acknowledge(this.emailStreamName, this.emailConsumerGroup, record.getId());

        logger.info("email stream event data: "+ this.objectMapper.writeValueAsString(consumerEvent));
    }
}
