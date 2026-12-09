package com.springboot_caching.cache.Features.DistributedCaching.Services;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service 
public class RedisMapService {
    private final StringRedisTemplate redisTemplate;
    private final String mapKeyName;

    public RedisMapService(
        StringRedisTemplate _redisTemplate,
        @Value("${app.redis-maptype-keyname}")String keyName
    ){
        redisTemplate = _redisTemplate;
        mapKeyName = keyName;
    }

    
    //list all keys and values of the map dat type
    public Set<Object> getKeys(){
        return this.redisTemplate.opsForHash().keys(mapKeyName);
    }

    //list of all values 
    public List<Object> getValue(){
        return this.redisTemplate.opsForHash().values(mapKeyName);
    }

    public Map<Object, Object> getMapData(){
        return this.redisTemplate.opsForHash().entries(mapKeyName);
    }

    public boolean addMapData(String key, String value){
        this.redisTemplate.opsForHash().put(mapKeyName, key, value);
        return true;
    }
}
