package com.springboot_caching.cache.Features.ServerCaching.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_caching.cache.Entities.UserEntity;
import com.springboot_caching.cache.Features.ServerCaching.Services.ServercachingService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;


@RestController 
@RequestMapping("/api/server-caching/user")
public class ServerCachingController {

    private final ServercachingService servercachingService;

    public ServerCachingController(ServercachingService _servercachingService){
        this.servercachingService = _servercachingService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GlobalApiResponse<UserEntity>> getUserById(@PathVariable Long id) {
        UserEntity user = this.servercachingService.getUserById(id);
        return ResponseEntity.ok(new GlobalApiResponse<>("User fetched successfully", true, user));
    }
    
}
