package com.springboot_caching.cache.Features.DistributedCaching.Interceptors;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.springboot_caching.cache.Features.DistributedCaching.RateLimiter.Services.RateLimiterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitInterceptor implements  HandlerInterceptor {
    private final RateLimiterService rateLimiterService;

    public RateLimitInterceptor(
        RateLimiterService _rateLimiterService
    ){
        this.rateLimiterService = _rateLimiterService;
    }

    @Override
    public boolean preHandle(
        HttpServletRequest request,
        HttpServletResponse response,
        Object handle
    ) throws  IOException{
        String ip = request.getRemoteAddr(); //get the ip first. 

        if(!this.rateLimiterService.allowRequest(ip)){
            response.setStatus(429);
            response.getWriter().write("Too many request");
            return false;
        }

        return true;
    }
}
