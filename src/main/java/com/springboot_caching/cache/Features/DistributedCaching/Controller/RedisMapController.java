package com.springboot_caching.cache.Features.DistributedCaching.Controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_caching.cache.Features.DistributedCaching.Services.RedisMapService;
import com.springboot_caching.cache.Utils.GlobalApiResponse;



@RestController 
@RequestMapping("/api/distributed-caching/map-type/user")
public class RedisMapController {
    private final RedisMapService redisMapService;

    public RedisMapController(
        RedisMapService _redisMapService
    ){
        this.redisMapService = _redisMapService;
    }

    @GetMapping("")
    public ResponseEntity<GlobalApiResponse> getMethodName() {
        Map<Object, Object>map = this.redisMapService.getMapData();

        return ResponseEntity.status(200)
        .body(
            new GlobalApiResponse(
                "Successfully fetche keys and value",
                true,
                map
            )
        );
    }

    @PostMapping("")
    public ResponseEntity<GlobalApiResponse> addMapData(@RequestParam String key, @RequestParam String value) {
        this.redisMapService.addMapData(key, value);
        return ResponseEntity.status(200)
        .body(
            new GlobalApiResponse(
                "added key with value",
                true,
                null
            )
        );
    }
    
}
