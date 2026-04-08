package com.itheima.pinda.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 登录日志控制器
 * 
 * @author pinda-tms
 */
@Slf4j
@Api(tags = "登录日志")
@RestController
@RequestMapping("/authority/loginLog")
public class LoginLogController {

    /**
     * 分页查询登录日志
     */
    @ApiOperation(value = "分页查询登录日志", notes = "根据条件分页查询登录日志信息")
    @GetMapping("/page")
    public Map<String, Object> getLoginLogPage(
            @ApiParam(value = "页码", required = true) @RequestParam(defaultValue = "1") Integer current,
            @ApiParam(value = "每页大小", required = true) @RequestParam(defaultValue = "10") Integer size,
            @ApiParam(value = "用户名") @RequestParam(required = false) String username,
            @ApiParam(value = "登录状态") @RequestParam(required = false) String status) {
        
        log.info("分页查询登录日志，页码: {}, 每页大小: {}, 用户名: {}, 登录状态: {}", current, size, username, status);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        
        // 模拟分页数据
        Map<String, Object> data = new HashMap<>();
        data.put("current", current);
        data.put("size", size);
        data.put("total", 2);
        data.put("pages", 1);
        
        // 模拟登录日志数据
        data.put("records", new Object[]{
            new HashMap<String, Object>() {{
                put("id", "1");
                put("username", "admin");
                put("ip", "192.168.1.100");
                put("location", "北京市");
                put("browser", "Chrome");
                put("os", "Windows 10");
                put("status", "成功");
                put("msg", "登录成功");
                put("loginTime", System.currentTimeMillis());
            }},
            new HashMap<String, Object>() {{
                put("id", "2");
                put("username", "user1");
                put("ip", "192.168.1.101");
                put("location", "上海市");
                put("browser", "Firefox");
                put("os", "macOS");
                put("status", "成功");
                put("msg", "登录成功");
                put("loginTime", System.currentTimeMillis());
            }}
        });
        
        result.put("data", data);
        return result;
    }

    /**
     * 记录登录日志
     */
    @ApiOperation(value = "记录登录日志", notes = "记录用户登录日志")
    @PostMapping("/anno/login/{username}")
    public Map<String, Object> recordLoginLog(
            @PathVariable String username,
            @RequestParam(defaultValue = "登录成功") String description) {
        log.info("记录登录日志，用户名: {}, 描述: {}", username, description);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "登录日志记录成功");
        result.put("data", null);
        
        return result;
    }

    /**
     * 清空登录日志
     */
    @ApiOperation(value = "清空登录日志", notes = "清空所有登录日志")
    @DeleteMapping("/clear")
    public Map<String, Object> clearLoginLog() {
        log.info("清空登录日志");
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "登录日志清空成功");
        result.put("data", null);
        
        return result;
    }
}
