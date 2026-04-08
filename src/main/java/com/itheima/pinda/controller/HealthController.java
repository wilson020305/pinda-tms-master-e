package com.itheima.pinda.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查Controller
 */
@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("service", "pd-base");
        result.put("timestamp", LocalDateTime.now());
        result.put("message", "pd-base service is running");
        return result;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-base");
        result.put("version", "1.0.0-SNAPSHOT");
        result.put("description", "TMS基础服务");
        result.put("port", "8080");
        return result;
    }
}
