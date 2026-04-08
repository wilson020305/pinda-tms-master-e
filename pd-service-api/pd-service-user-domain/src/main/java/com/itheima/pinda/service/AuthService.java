package com.itheima.pinda.service;

import com.itheima.pinda.DTO.LoginRequest;
import com.itheima.pinda.DTO.LoginResponse;

/**
 * 认证服务接口
 * @author pinda
 * @since 2025-08-12
 */
public interface AuthService {

    /**
     * 用户登录认证
     */
    LoginResponse authenticate(LoginRequest request);

    /**
     * 生成JWT Token
     */
    String generateToken(String userId);

    /**
     * 验证JWT Token
     */
    boolean validateToken(String token);

    /**
     * 从Token中获取用户ID
     */
    String getUserIdFromToken(String token);

    /**
     * 刷新Token
     */
    String refreshToken(String refreshToken);

    /**
     * 用户登出
     */
    boolean logout(String userId);

    /**
     * 检查用户是否有指定角色
     */
    boolean hasRole(String userId, String roleCode);

    /**
     * 检查用户是否有指定权限
     */
    boolean hasPermission(String userId, String permissionCode);
}
