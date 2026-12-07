package com.springboot_caching.cache.Features.ServerCaching.Services;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    public UserEntity getUserById(Long id){
        Optional<UserEntity> user = this.userRepository.findById(id);
        if(user.isEmpty()) {
            throw new NoRecordException("No record found for id: " + id);
        }

        UserEntity userEntity = user.get();
        logger.info("User fetched successfully for id: {}", userEntity.getId());
        return user.get();
    }
}
