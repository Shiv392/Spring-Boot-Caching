package com.springboot_caching.cache.Utils;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.springboot_caching.cache.Utils.Exceptions.NoRecordException;

@RestControllerAdvice 
public class GlobalExceptionHandler {
    @ExceptionHandler(NoRecordException.class)
    public ResponseEntity<GlobalApiResponse> handleNoRecordException(NoRecordException ex) {
        return ResponseEntity.status(404).
        body(new GlobalApiResponse(ex.getMessage(), false, null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlobalApiResponse> handleGenericException(Exception ex) {
        return ResponseEntity.status(500).
        body(new GlobalApiResponse("An unexpected error occurred: " + ex.getMessage(), false, null));
    }
}
    