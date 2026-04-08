package com.itheima.pinda.controller;

import com.itheima.pinda.entity.User;
import com.itheima.pinda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 登录控制器
 */
@RestController
@RequestMapping("/user")
public class LoginController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> loginData) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            String username = loginData.get("username");
            String password = loginData.get("password");
            
            if (username == null || password == null) {
                result.put("success", false);
                result.put("message", "用户名和密码不能为空");
                return result;
            }
            
            // 查询用户
            User user = userService.findByUsername(username);
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户不存在");
                return result;
            }
            
            // 验证密码（简单验证，生产环境应使用加密）
            if (!password.equals(user.getPassword())) {
                result.put("success", false);
                result.put("message", "密码错误");
                return result;
            }
            
            // 检查用户状态
            if (user.getStatus() != 1) {
                result.put("success", false);
                result.put("message", "用户已被禁用");
                return result;
            }
            
            // 生成token（简单实现）
            String token = UUID.randomUUID().toString().replace("-", "");
            
            // 返回登录成功信息
            Map<String, Object> userData = new HashMap<>();
            userData.put("id", user.getId());
            userData.put("username", user.getUsername());
            userData.put("realName", user.getRealName());
            userData.put("phone", user.getPhone());
            userData.put("email", user.getEmail());
            userData.put("token", token);
            
            result.put("success", true);
            result.put("message", "登录成功");
            result.put("data", userData);
            result.put("token", token);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "登录失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/info")
    public Map<String, Object> getUserInfo(@RequestParam(required = false) String token) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 简单实现：返回默认用户信息
            // 生产环境应该根据token解析用户信息
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", 1);
            userInfo.put("username", "admin");
            userInfo.put("realName", "管理员");
            userInfo.put("roles", new String[]{"admin"});
            userInfo.put("permissions", new String[]{"*:*:*"});
            
            result.put("success", true);
            result.put("data", userInfo);
            result.put("message", "获取用户信息成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取用户信息失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 退出登录
     */
    @PostMapping("/logout")
    public Map<String, Object> logout() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "退出登录成功");
        return result;
    }

    /**
     * 获取登录页面配置
     */
    @GetMapping("/config")
    public Map<String, Object> getLoginConfig() {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> config = new HashMap<>();
        
        config.put("title", "品达TMS运输管理系统");
        config.put("subtitle", "Transportation Management System");
        config.put("version", "v2.0");
        config.put("copyright", "© 2025 品达物流科技有限公司");
        config.put("enableCaptcha", false); // 暂时禁用验证码
        
        result.put("success", true);
        result.put("data", config);
        result.put("message", "获取配置成功");
        
        return result;
    }
}
