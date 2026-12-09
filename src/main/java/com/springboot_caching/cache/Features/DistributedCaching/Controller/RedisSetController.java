package com.springboot_caching.cache.Features.DistributedCaching.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_caching.cache.Features.DistributedCaching.Services.RedisSetService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;



@RestController 
@RequestMapping("/api/distributed-caching/set-type/user")
public class RedisSetController {
    private final RedisSetService redisSetService;

    public RedisSetController(
        RedisSetService _redisSetService
    ){
        this.redisSetService = _redisSetService;
    }

    @GetMapping("")
    public ResponseEntity<GlobalApiResponse> getMethodName() {
        List<String>names = this.redisSetService.getSetTypeUserList();

        return ResponseEntity.status(200)
        .body(
            new GlobalApiResponse("Successfully fetch all user name", true, names)
        );
    }
    

    @PostMapping("/{name}")
    public ResponseEntity<GlobalApiResponse> postMethodName(@PathVariable String name) {
        boolean success = this.redisSetService.addName(name);
        return ResponseEntity.status(201)
        .body(
            new GlobalApiResponse(name+" has been added", true, true)
        );
    }
    
}
