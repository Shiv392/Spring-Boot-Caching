package com.springboot_caching.cache.Features.DistributedCaching.RateLimiter.Services;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


@Service
public class RateLimiterService {
    private final StringRedisTemplate redisTemplate;
    private final int requestLimit = 5;

    public RateLimiterService(
        StringRedisTemplate _stringRedisTemplate
    ){
        this.redisTemplate = _stringRedisTemplate;
    }

    public boolean allowRequest(String ip){
        String key = "rate_limit:"+ip;

        Long count = this.redisTemplate.opsForValue().increment(key);
        if(count == 1){
            redisTemplate.expire(key, Duration.ofMinutes(1));
        }

        return count<=requestLimit;
    }
}
