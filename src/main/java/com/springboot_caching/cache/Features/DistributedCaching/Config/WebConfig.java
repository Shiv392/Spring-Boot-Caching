package com.springboot_caching.cache.Features.DistributedCaching.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.springboot_caching.cache.Features.DistributedCaching.Interceptors.RateLimitInterceptor;


@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final RateLimitInterceptor rateLimiterInterceptor;

    public WebConfig(
        RateLimitInterceptor _rateLimitInterceptor
    ){
        this.rateLimiterInterceptor = _rateLimitInterceptor;
    }


    //now every request comes with api will pass through this config file. 
    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(rateLimiterInterceptor)
        .addPathPatterns("/api/**");
    }
}
