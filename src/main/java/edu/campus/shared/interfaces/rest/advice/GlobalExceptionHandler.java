package edu.campus.shared.interfaces.rest.advice;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleRuntimeException(RuntimeException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("code", "RESOURCE_NOT_FOUND");
        error.put("message", ex.getMessage());
        error.put("timestamp", System.currentTimeMillis());
        return error;
    }
    
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleIllegalStateException(IllegalStateException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("code", "BUSINESS_CONFLICT");
        error.put("message", ex.getMessage());
        error.put("timestamp", System.currentTimeMillis());
        return error;
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleGenericException(Exception ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("code", "SYSTEM_ERROR");
        error.put("message", ex.getMessage());
        error.put("timestamp", System.currentTimeMillis());
        return error;
    }
}
