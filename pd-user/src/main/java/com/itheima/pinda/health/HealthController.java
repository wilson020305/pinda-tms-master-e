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
        result.put("service", "pd-user");
        result.put("timestamp", LocalDateTime.now());
        result.put("message", "pd-user service is running");
        result.put("port", "8186");
        return result;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-user");
        result.put("version", "1.0.0-SNAPSHOT");
        result.put("description", "TMS用户服务");
        result.put("port", "8186");
        result.put("features", "用户管理,权限控制,健康检查");
        return result;
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-user");
        result.put("status", "RUNNING");
        result.put("uptime", "Service is up and running");
        result.put("database", "DISABLED");
        result.put("seata", "DISABLED");
        result.put("nacos", "DISABLED");
        return result;
    }
}
