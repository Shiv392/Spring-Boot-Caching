package com.springboot_caching.cache.Features.DistributedCaching.Services;


import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.springboot_caching.cache.Entities.UserEntity;
import com.springboot_caching.cache.Repository.UserRepository;
import com.springboot_caching.cache.Utils.Exceptions.NoRecordException;

import tools.jackson.databind.ObjectMapper;

@Service 
public class DistributedCacheService {

    private final UserRepository userRepository;
    private final Logger logger = LoggerFactory.getLogger(DistributedCacheService.class);
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public DistributedCacheService(UserRepository userRepository, StringRedisTemplate redisTemplate, ObjectMapper objectMapper){
        this.userRepository = userRepository;
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public UserEntity getUserById(Long id){
        String key = "user:"+id;

        //check if key is present in redis cache or not
        boolean isExists = this.redisTemplate.opsForValue().getOperations().hasKey(key);
        if(isExists){
            String userString = this.redisTemplate.opsForValue().get(key);
            this.logger.info("fetch user from redis cache.............................."+userString);
            return convertStringToUserEntity(userString);
        }

        this.logger.info("fetch user from db..............................");

        UserEntity user =  this.userRepository.findById(id)
        .orElseThrow(()-> new NoRecordException("No user found with id: " + id));

        //serialize the user object to a JSON string and store it in Redis with a TTL of 10 minutes. 
        String userString = this.objectMapper.writeValueAsString(user);

        this.redisTemplate.opsForValue().set(key, userString, Duration.ofMinutes(10));
        return user;
    }


    public UserEntity updateUserById(UserEntity updatedUser){
        Long id = updatedUser.getId();

        UserEntity user = this.userRepository.findById(id)
        .orElseThrow(()-> new NoRecordException("No user found with id: " + id));

        String key = "user:"+id;

        user.setName(updatedUser.getName());

        this.userRepository.saveAndFlush(user);
        this.redisTemplate.opsForValue().set(key, 
            this.objectMapper.writeValueAsString(user),
            Duration.ofMinutes(10)
        );

        return user;
    }

    private UserEntity convertStringToUserEntity(String userString){
        //deserialize the JSON string back to a UserEntity object
        return this.objectMapper.readValue(userString, UserEntity.class);
    }

    public boolean deleteUserById(Long id){
        boolean exists = this.userRepository.existsById(id);
        if(!exists){
            throw new NoRecordException("No user found with id: " + id);
        }

        this.userRepository.deleteById(id);

        String key = "user:"+id;
        this.redisTemplate.opsForValue().getOperations().delete(key);

        return true;
    }
}
