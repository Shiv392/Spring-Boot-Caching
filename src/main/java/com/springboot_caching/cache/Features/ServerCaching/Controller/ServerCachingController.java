package com.springboot_caching.cache.Features.ServerCaching.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_caching.cache.Entities.UserEntity;
import com.springboot_caching.cache.Features.ServerCaching.Services.ServercachingService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;



@RestController 
@RequestMapping("/api/server-caching/user")
public class ServerCachingController {
    private final ServercachingService servercachingService;
    private final Logger logger = LoggerFactory.getLogger(ServerCachingController.class);

    public ServerCachingController(ServercachingService _servercachingService){
        this.servercachingService = _servercachingService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GlobalApiResponse<UserEntity>> getUserById(@PathVariable Long id) {
        logger.info("Received request to fetch user with id: {}", id);

        UserEntity user = this.servercachingService.getUserById(id);
        return ResponseEntity.ok(new GlobalApiResponse<>("User fetched successfully", true, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalApiResponse<UserEntity>> putMethodName(@PathVariable Long id, @RequestBody UserEntity requestBody) {
        UserEntity updatedUser = this.servercachingService.updatedUserById(requestBody, id);
        return ResponseEntity.ok(new GlobalApiResponse<>("User updated successfully", true, updatedUser));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<GlobalApiResponse<Boolean>> deleteUserById(@PathVariable Long id) {
        boolean deleted = this.servercachingService.deleteUserById(id);
        return ResponseEntity.ok(new GlobalApiResponse<>("User deleted successfully", true, deleted));
    }
}
