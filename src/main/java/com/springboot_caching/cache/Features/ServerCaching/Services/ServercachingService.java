package com.springboot_caching.cache.Features.ServerCaching.Services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.springboot_caching.cache.Entities.UserEntity;
import com.springboot_caching.cache.Repository.UserRepository;
import com.springboot_caching.cache.Utils.Exceptions.NoRecordException;


@Service 
public class ServercachingService {
    private final UserRepository userRepository;
    private final Logger logger = LoggerFactory.getLogger(ServercachingService.class);

    public ServercachingService(UserRepository _userRepository){
        this.userRepository = _userRepository;
    }


    //cache key must be present in the methods as perameter else it will return Illegal argument exception at run time.
    @Cacheable(value = "userCache", key = "#id")
    public UserEntity getUserById(Long id){

        logger.info("Fetching user from db......................");
        return this.userRepository.findById(id)
        .orElseThrow(() -> new NoRecordException("No user found with id: " + id));
    }


    //cache key must be present in the methods as perameter else it will return Illegal argument exception at run time.
    @CachePut(value = "userCache", key = "#id")
    public UserEntity updatedUserById(UserEntity updatedUser, Long id){

        UserEntity user = this.userRepository.findById(id)
        .orElseThrow(() -> new NoRecordException("No user found with id: " + id));

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setStatus(updatedUser.getStatus());

        return this.userRepository.saveAndFlush(user);
    }


    //CacheEvict is used to remove the cache entry for the given key when the method is called.
    //cache key must be present in the methods as perameter else it will return Illegal
    @CacheEvict(value = "userCache", key = "#id")
    public boolean deleteUserById(Long id){
        boolean exists = this.userRepository.existsById(id);
        if(!exists){
            throw new NoRecordException("No user found with id: " + id);
        }

        this.userRepository.deleteById(id);
        return true;
    }
}
