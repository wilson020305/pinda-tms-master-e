package com.itheima.pinda.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查Controller - 独立包，不依赖数据库
 */
@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("service", "pd-dispatch");
        result.put("timestamp", LocalDateTime.now());
        result.put("message", "pd-dispatch service is running");
        result.put("port", "8189");
        return result;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-dispatch");
        result.put("version", "1.0.0-SNAPSHOT");
        result.put("description", "TMS调度服务");
        result.put("port", "8189");
        result.put("features", "任务调度,路线规划,健康检查");
        return result;
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-dispatch");
        result.put("status", "RUNNING");
        result.put("uptime", "Service is up and running");
        result.put("database", "DISABLED");
        result.put("seata", "DISABLED");
        result.put("nacos", "DISABLED");
        result.put("feign", "DISABLED");
        return result;
    }
}
