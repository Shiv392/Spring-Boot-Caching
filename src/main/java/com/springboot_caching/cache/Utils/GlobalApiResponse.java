package com.springboot_caching.cache.Utils;

public record GlobalApiResponse<T>(
    String message, 
    Boolean status, 
    T data
) {
}
