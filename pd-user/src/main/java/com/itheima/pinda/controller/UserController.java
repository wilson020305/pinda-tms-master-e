package com.itheima.pinda.controller;

import com.itheima.pinda.entity.User;
import com.itheima.pinda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 查询所有用户
     */
    @GetMapping("/list")
    public Map<String, Object> getAllUsers() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<User> users = userService.findAllUsers();
            result.put("success", true);
            result.put("data", users);
            result.put("message", "查询成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 根据用户名查询用户
     */
    @GetMapping("/findByUsername")
    public Map<String, Object> findByUsername(@RequestParam String username) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = userService.findByUsername(username);
            result.put("success", true);
            result.put("data", user);
            result.put("message", "查询成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 创建用户
     */
    @PostMapping("/create")
    public Map<String, Object> createUser(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = userService.createUser(user);
            result.put("success", success);
            result.put("message", success ? "创建成功" : "创建失败");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "创建失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 用户服务状态检查
     */
    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-user");
        result.put("status", "RUNNING");
        result.put("database", "CONNECTED");
        result.put("features", "用户管理,数据库操作,业务功能");
        return result;
    }
}
