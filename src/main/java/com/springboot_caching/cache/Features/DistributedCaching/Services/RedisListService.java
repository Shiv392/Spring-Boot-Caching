package com.springboot_caching.cache.Features.DistributedCaching.Services;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisListService {

    private final StringRedisTemplate redisTemplate;
    private final String listTypeKeyName;
    private final Logger logger = LoggerFactory.getLogger(RedisListService.class);

    public RedisListService(StringRedisTemplate _RedisTemplate,
            @Value("${app.redis-listype-keyname}") String keyName
    ) {
        redisTemplate = _RedisTemplate;
        this.listTypeKeyName = keyName;
    }

    public List<String> getListData() {
        //get the size of the list cache with key name
        Long size = this.redisTemplate.opsForList().size(listTypeKeyName);
        logger.info("Size of the list element of key..."+listTypeKeyName+" is "+size);
        
        List<String> userNames = this.redisTemplate.opsForList().range(listTypeKeyName, 0, -1);
        return userNames;
    }

    public boolean leftPush(String name) {
        this.redisTemplate.opsForList().leftPush(listTypeKeyName, name);
        return true;
    }

    public boolean rightPush(String name) {
        this.redisTemplate.opsForList().rightPush(listTypeKeyName, name);
        return true;
    }

    public String removeFromLeft(){
        return this.redisTemplate.opsForList().leftPop(listTypeKeyName);
    }

    public String removeFromRight(){
        return this.redisTemplate.opsForList().rightPop(listTypeKeyName);
    }
}
