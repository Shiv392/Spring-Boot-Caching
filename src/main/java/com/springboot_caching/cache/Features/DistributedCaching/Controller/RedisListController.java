package com.springboot_caching.cache.Features.DistributedCaching.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_caching.cache.Features.DistributedCaching.Services.RedisListService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;



@RestController 
@RequestMapping("/api/distributed-caching/list-type/user")
public class RedisListController {
    private final RedisListService redisListService;

    public RedisListController(
        RedisListService _redisListService
    ){
        redisListService = _redisListService;
    }

    @GetMapping("")
    public ResponseEntity<GlobalApiResponse> getUsersList() {
        List<String>users = this.redisListService.getListData();

        return ResponseEntity.status(200)
        .body(
            new GlobalApiResponse(
                "Successfully fetch user name list",
                true,
                users
            )
        );
    }

    @PostMapping("/left/{name}")
    public ResponseEntity<GlobalApiResponse> addAtLeft(@PathVariable String name) {
        boolean success = this.redisListService.leftPush(name);

        if(success){
            return ResponseEntity.status(201)
            .body(
                new GlobalApiResponse(name+" has been added", true, null)
            );
        }
        else{
            return ResponseEntity.status(500)
            .body(
                new GlobalApiResponse("Server error", false, null)
            );
        }
    }
    
    @PostMapping("/right/{name}")
    public ResponseEntity<GlobalApiResponse> addAtRight(@PathVariable String name) {
        boolean success = this.redisListService.rightPush(name);

        if(success){
            return ResponseEntity.status(201)
            .body(
                new GlobalApiResponse(name+" has been added", true, null)
            );
        }
        else{
            return ResponseEntity.status(500)
            .body(
                new GlobalApiResponse("Server error", false, null)
            );
        }
    }

    @DeleteMapping("/left")
    public ResponseEntity<GlobalApiResponse> deleteLeft() {
        String data = this.redisListService.removeFromLeft();

        return ResponseEntity.status(201)
            .body(
                new GlobalApiResponse(data+" has deleted from left", true, data)
            );
    }

    @DeleteMapping("/right")
    public ResponseEntity<GlobalApiResponse> deleteRight() {
        String data = this.redisListService.removeFromRight();
        return ResponseEntity.status(201)
            .body(
                new GlobalApiResponse(data+" has deleted from right", true, data)
            );
    }
}
