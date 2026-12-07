package com.springboot_caching.cache.Features.DistributedCaching.Services;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.springboot_caching.cache.Entities.UserEntity;
import com.springboot_caching.cache.Repository.UserRepository;
import com.springboot_caching.cache.Utils.Exceptions.NoRecordException;

@Service 
public class DistributedCacheService {

    private final UserRepository userRepository;
    private final Logger logger = LoggerFactory.getLogger(DistributedCacheService.class);
    private final StringRedisTemplate redisTemplate;

    public DistributedCacheService(UserRepository userRepository, StringRedisTemplate redisTemplate){
        this.userRepository = userRepository;
        this.redisTemplate = redisTemplate;
    }

    public UserEntity getUserById(Long id){
        String key = "user:"+id;
        String cachedUser = redisTemplate.opsForValue().get(key);
        if(cachedUser!=null){
            return convertStringToUserEntity(cachedUser);
        }

        this.logger.info("fetch user from db..............................");
        return this.userRepository.findById(id)
        .orElseThrow(()-> new NoRecordException("No user found with id: " + id));
    }
    private UserEntity convertStringToUserEntity(String userString){
        String[]parts = userString.split(",");
        UserEntity user = new UserEntity();

        user.setId((long) Long.parseLong(parts[0]));
        user.setName(parts[1]);
        user.setEmail(parts[2]);
        return user;
    }
}
