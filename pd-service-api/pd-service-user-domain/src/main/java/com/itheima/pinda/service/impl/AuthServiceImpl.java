package com.itheima.pinda.service.impl;

import com.itheima.pinda.DTO.LoginRequest;
import com.itheima.pinda.DTO.LoginResponse;
import com.itheima.pinda.service.AuthService;
import com.itheima.pinda.service.UserService;
import com.itheima.pinda.service.RoleService;
import com.itheima.pinda.service.PermissionService;
import com.itheima.pinda.entity.Member;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * 认证服务实现类
 * @author pinda
 * @since 2025-08-12
 */
@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private PermissionService permissionService;

    @Override
    public LoginResponse authenticate(LoginRequest request) {
        try {
            // 这里应该实现真实的认证逻辑
            // 1. 验证用户名密码
            // 2. 生成JWT Token
            // 3. 获取用户角色和权限
            
            // 目前返回模拟数据
            LoginResponse response = new LoginResponse();
            response.setUserId(UUID.randomUUID().toString());
            response.setUsername(request.getUsername());
            response.setRealName("测试用户");
            response.setPhone("13800138000");
            response.setAvatar("https://example.com/avatar.jpg");
            response.setToken("mock-jwt-token-" + System.currentTimeMillis());
            response.setRefreshToken("mock-refresh-token-" + System.currentTimeMillis());
            response.setExpiresIn(7200L);
            response.setLoginTime(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            
            // 模拟角色和权限
            response.setRoles(Arrays.asList("CUSTOMER"));
            response.setPermissions(Arrays.asList("order:create", "order:view"));
            
            return response;
        } catch (Exception e) {
            log.error("用户认证失败", e);
            throw new RuntimeException("认证失败");
        }
    }

    @Override
    public String generateToken(String userId) {
        if (StringUtils.isEmpty(userId)) {
            return null;
        }
        
        try {
            // 这里应该实现真实的JWT Token生成逻辑
            // 包括设置过期时间、签名等
            
            // 目前返回模拟Token
            return "mock-jwt-token-" + userId + "-" + System.currentTimeMillis();
        } catch (Exception e) {
            log.error("生成Token失败", e);
            return null;
        }
    }

    @Override
    public boolean validateToken(String token) {
        if (StringUtils.isEmpty(token)) {
            return false;
        }
        
        try {
            // 这里应该实现真实的JWT Token验证逻辑
            // 包括验证签名、检查过期时间等
            
            // 目前简单验证Token格式
            return token.startsWith("mock-jwt-token-");
        } catch (Exception e) {
            log.error("验证Token失败", e);
            return false;
        }
    }

    @Override
    public String getUserIdFromToken(String token) {
        if (!validateToken(token)) {
            return null;
        }
        
        try {
            // 这里应该从JWT Token中解析出用户ID
            // 目前简单解析模拟Token
            if (token.startsWith("mock-jwt-token-")) {
                String[] parts = token.split("-");
                if (parts.length >= 4) {
                    return parts[3]; // 用户ID部分
                }
            }
            return null;
        } catch (Exception e) {
            log.error("从Token获取用户ID失败", e);
            return null;
        }
    }

    @Override
    public String refreshToken(String refreshToken) {
        if (StringUtils.isEmpty(refreshToken)) {
            return null;
        }
        
        try {
            // 这里应该实现真实的Token刷新逻辑
            // 包括验证refreshToken、生成新的accessToken等
            
            // 目前返回模拟的新Token
            return "mock-jwt-token-refreshed-" + System.currentTimeMillis();
        } catch (Exception e) {
            log.error("刷新Token失败", e);
            return null;
        }
    }

    @Override
    public boolean logout(String userId) {
        if (StringUtils.isEmpty(userId)) {
            return false;
        }
        
        try {
            // 这里应该实现真实的登出逻辑
            // 包括使Token失效、清除缓存等
            
            log.info("用户登出成功: {}", userId);
            return true;
        } catch (Exception e) {
            log.error("用户登出失败", e);
            return false;
        }
    }

    @Override
    public boolean hasRole(String userId, String roleCode) {
        if (StringUtils.isEmpty(userId) || StringUtils.isEmpty(roleCode)) {
            return false;
        }
        
        try {
            // 获取用户角色列表
            List<com.itheima.pinda.entity.Role> userRoles = roleService.getRolesByUserId(userId);
            
            // 检查是否包含指定角色
            return userRoles.stream()
                .anyMatch(role -> roleCode.equals(role.getCode()));
                
        } catch (Exception e) {
            log.error("检查用户角色失败", e);
            return false;
        }
    }

    @Override
    public boolean hasPermission(String userId, String permissionCode) {
        if (StringUtils.isEmpty(userId) || StringUtils.isEmpty(permissionCode)) {
            return false;
        }
        
        try {
            // 直接调用权限服务检查权限
            return permissionService.hasPermission(userId, permissionCode);
        } catch (Exception e) {
            log.error("检查用户权限失败", e);
            return false;
        }
    }
}
