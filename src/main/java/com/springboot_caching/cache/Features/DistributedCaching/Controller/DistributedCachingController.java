package com.springboot_caching.cache.Features.DistributedCaching.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.springboot_caching.cache.Entities.UserEntity;
import com.springboot_caching.cache.Features.DistributedCaching.Services.DistributedCacheService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;


@RestController 
@RequestMapping("/api/distributed-caching/user")
public class DistributedCachingController {

    private final DistributedCacheService distributedCacheService;

    public DistributedCachingController(
        DistributedCacheService _distributedCacheService
    ){
        this.distributedCacheService = _distributedCacheService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GlobalApiResponse> getUserById(@PathVariable Long id) {
        UserEntity user = this.distributedCacheService.getUserById(id);
        return ResponseEntity.ok(new GlobalApiResponse("User found successfully", true, user));
    }
    
}
