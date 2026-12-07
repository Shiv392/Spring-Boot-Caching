package com.springboot_caching.cache.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot_caching.cache.Entities.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    
}
