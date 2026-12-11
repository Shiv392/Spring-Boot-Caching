package com.springboot_caching.cache.Features.DistributedCaching.RateLimiter.Services;

import java.time.Duration;
import java.util.List;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

@Service
public class RateLimiterLuaScriptService {

    private final StringRedisTemplate redisTemplate;
    private final int requestLimit = 5;

    //lua script definition
    private static final DefaultRedisScript<Long> RATE_LIMIT_SCRIPT = new DefaultRedisScript<>();

    static{
        RATE_LIMIT_SCRIPT.setScriptText("""
            -- Step 1: Increment the request counter
            local count = redis.call('INCR', KEYS[1])

            -- Step 2: Set expiry only for the first request
            if count == 1 then
                redis.call('EXPIRE', KEYS[1], ARGV[1])
            end

            -- Step 3: Check whether request is within the limit
            if count <= tonumber(ARGV[2]) then
                return 1
            end

            -- Step 4: Reject request if limit is exceeded
            return 0

            """);

        // Tell Spring that Lua script returns a Long value
        RATE_LIMIT_SCRIPT.setResultType(Long.class);
    }

    public RateLimiterLuaScriptService(
        StringRedisTemplate _redisTemplate
    ){
        this.redisTemplate = _redisTemplate;
    }

    

    public boolean allowRequest(String ip){
        String key = "rate_limit:"+ip;
        
        Long result = redisTemplate.execute(
            RATE_LIMIT_SCRIPT,

            //key[1] in lau
            List.of(key),

            // ARGV[1] = expiry in seconds
            // ARGV[2] = maximum request limit
            String.valueOf(Duration.ofMinutes(1).toSeconds()),
            String.valueOf(requestLimit)
        );

        return Long.valueOf(1).equals(result);
    }
    
}
