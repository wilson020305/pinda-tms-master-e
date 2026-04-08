package com.itheima.pinda.config;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器
 * 专门处理OpenFeign相关的异常
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理NoSuchFieldError异常（特别是MULTIPART_RELATED字段缺失）
     */
    @ExceptionHandler(NoSuchFieldError.class)
    public ResponseEntity<Map<String, Object>> handleNoSuchFieldError(NoSuchFieldError e) {
        log.error("捕获到NoSuchFieldError异常: {}", e.getMessage(), e);
        
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("error", "字段缺失错误");
        
        if (e.getMessage() != null && e.getMessage().contains("MULTIPART_RELATED")) {
            response.put("message", "OpenFeign版本兼容性问题: MULTIPART_RELATED字段缺失");
            response.put("solution", "请检查OpenFeign和Spring Cloud版本兼容性");
        } else {
            response.put("message", "字段缺失: " + e.getMessage());
        }
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    /**
     * 处理FeignException异常
     */
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> handleFeignException(FeignException e) {
        log.error("捕获到FeignException异常: {}", e.getMessage(), e);
        
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", e.status());
        response.put("error", "微服务调用异常");
        response.put("message", "Feign客户端调用失败: " + e.getMessage());
        response.put("detail", e.contentUTF8());
        
        return ResponseEntity.status(e.status()).body(response);
    }

    /**
     * 处理通用异常
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(Exception e) {
        log.error("捕获到未处理的异常: {}", e.getMessage(), e);
        
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("error", "内部服务错误");
        response.put("message", e.getMessage());
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    /**
     * 处理运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException e) {
        log.error("捕获到运行时异常: {}", e.getMessage(), e);
        
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("error", "运行时错误");
        response.put("message", e.getMessage());
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}