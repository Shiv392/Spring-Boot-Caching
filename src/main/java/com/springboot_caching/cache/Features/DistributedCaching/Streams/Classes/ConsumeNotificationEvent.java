package com.springboot_caching.cache.Features.DistributedCaching.Streams.Classes;

import org.springframework.data.redis.connection.stream.RecordId;

public record ConsumeNotificationEvent<T>(
    String message,
    String recipient,
    T message_id,
    RecordId eventId
) {
    
}
