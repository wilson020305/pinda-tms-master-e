package com.itheima.pinda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * API网关控制器
 * 用于统一前后端API路径，解决前后端对接问题
 */
@RestController
@RequestMapping("/tms-api")
public class ApiGatewayController {

    @Autowired
    private RestTemplate restTemplate;

    /**
     * 用户服务代理 - 获取用户列表
     */
    @GetMapping("/user/list")
    public ResponseEntity<?> getUserList() {
        try {
            String url = "http://localhost:8186/user-api/user/list";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "用户服务不可用: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * 用户服务代理 - 根据用户名查询用户
     */
    @GetMapping("/user/findByUsername")
    public ResponseEntity<?> findUserByUsername(@RequestParam String username) {
        try {
            String url = "http://localhost:8186/user-api/user/findByUsername?username=" + username;
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "用户查询失败: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * 用户服务代理 - 获取服务状态
     */
    @GetMapping("/user/status")
    public ResponseEntity<?> getUserServiceStatus() {
        try {
            String url = "http://localhost:8186/user-api/user/status";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "用户服务状态查询失败: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * 基础服务代理 - 健康检查
     */
    @GetMapping("/base/health")
    public ResponseEntity<?> getBaseHealth() {
        try {
            String url = "http://localhost:8185/health";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "基础服务不可用: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * 订单服务代理 - 健康检查
     */
    @GetMapping("/oms/health")
    public ResponseEntity<?> getOmsHealth() {
        try {
            String url = "http://localhost:8187/oms-api/health";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "订单服务不可用: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * API网关状态
     */
    @GetMapping("/gateway/status")
    public Map<String, Object> getGatewayStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("service", "API Gateway");
        status.put("status", "RUNNING");
        status.put("version", "1.0.0");
        status.put("description", "TMS系统API网关，统一前后端接口");
        status.put("supported_services", new String[]{"pd-user", "pd-base", "pd-oms"});
        return status;
    }
}
