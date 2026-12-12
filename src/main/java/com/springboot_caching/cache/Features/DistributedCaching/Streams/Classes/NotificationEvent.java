package com.springboot_caching.cache.Features.DistributedCaching.Streams.Classes;

public record NotificationEvent<T>(
     String message,
     String recipient,
     T id
) {
    
}
