package com.springboot_caching.cache.Features.DistributedCaching.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service 
public class RedisSetService {
    private final StringRedisTemplate redisTemplate;
    private final String setTypeKeyName;

    public RedisSetService(
        StringRedisTemplate _redisTemplate,
        @Value("${app.redis-settype-keyname}") String keyName
    ){
        redisTemplate = _redisTemplate;
        setTypeKeyName = keyName;
    }

    //get all element in the setTypeKeyname redis set type data .
    public List<String> getSetTypeUserList(){
        return this.redisTemplate.opsForSet().members(setTypeKeyName).stream().toList();
    }

    //add new element in to the set 
    public boolean addName(String name){
        this.redisTemplate.opsForSet().add(setTypeKeyName, name);
        return true;
    }

    //check if element is in the the set or not 
    public boolean checkName(String name){
        return this.redisTemplate.opsForSet().isMember(setTypeKeyName, name);
    }

    //remove element from the set
    public boolean removeName(String name){
         this.redisTemplate.opsForSet().remove(setTypeKeyName, name);
         return true;
    }
}
