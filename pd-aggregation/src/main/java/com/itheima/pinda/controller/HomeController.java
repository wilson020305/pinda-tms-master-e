package com.itheima.pinda.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * 首页控制器 - 处理根路径请求
 * 
 * @author pinda-tms
 */
@Slf4j
@Api(tags = "系统首页")
@RestController
public class HomeController {

    @Autowired
    private RestTemplate restTemplate;

    /**
     * 系统首页
     */
    @ApiOperation(value = "系统首页", notes = "TMS系统欢迎页面")
    @GetMapping("/")
    public Map<String, Object> home() {
        log.info("访问系统首页");
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "TMS运输管理系统欢迎您！");
        result.put("data", new HashMap<String, Object>() {{
            put("system", "品达TMS运输管理系统");
            put("version", "2.0.0");
            put("description", "现代化的运输管理解决方案");
            put("timestamp", System.currentTimeMillis());
        }});
        
        return result;
    }

    /**
     * 系统状态
     */
    @ApiOperation(value = "系统状态", notes = "获取系统运行状态")
    @GetMapping("/status")
    public Map<String, Object> status(@RequestParam(required = false) String id) {
        log.info("检查系统状态: {}", id);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "系统运行正常");
        result.put("data", new HashMap<String, Object>() {{
            put("status", "running");
            put("uptime", System.currentTimeMillis());
            put("version", "2.0.0");
        }});
        
        return result;
    }

    /**
     * 健康检查
     */
    @ApiOperation(value = "健康检查", notes = "系统健康状态检查")
    @GetMapping("/health")
    public Map<String, Object> health() {
        log.info("执行健康检查");
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "系统健康");
        result.put("data", new HashMap<String, Object>() {{
            put("status", "UP");
            put("timestamp", System.currentTimeMillis());
        }});
        
        return result;
    }

    /**
     * API信息
     */
    @ApiOperation(value = "API信息", notes = "获取API接口信息")
    @GetMapping("/api-info")
    public Map<String, Object> apiInfo() {
        log.info("获取API信息");
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "API信息获取成功");
        result.put("data", new HashMap<String, Object>() {{
            put("basePath", "/tms-api");
            put("swagger", "/swagger-ui.html");
            put("endpoints", new String[]{
                "/authority/anno/login",
                "/authority/anno/captcha",
                "/webManager/**",
                "/appCourier/**",
                "/appDriver/**",
                "/test/**"
            });
        }});
        
        return result;
    }

    /**
     * 用户服务代理 - 获取用户列表
     */
    @ApiOperation(value = "用户列表", notes = "代理用户服务获取用户列表")
    @GetMapping("/user/list")
    public ResponseEntity<?> getUserList() {
        try {
            String url = "http://localhost:8186/user-api/user/list";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            log.error("代理用户服务失败", e);
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "用户服务不可用: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * 用户服务代理 - 获取用户状态
     */
    @ApiOperation(value = "用户服务状态", notes = "代理用户服务获取状态")
    @GetMapping("/user/status")
    public ResponseEntity<?> getUserServiceStatus() {
        try {
            String url = "http://localhost:8186/user-api/user/status";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            log.error("代理用户服务状态查询失败", e);
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "用户服务状态查询失败: " + e.getMessage());
            return ResponseEntity.ok(error);
        }
    }
}
