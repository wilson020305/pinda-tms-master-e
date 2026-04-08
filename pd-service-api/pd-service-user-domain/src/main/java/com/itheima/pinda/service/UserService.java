package com.itheima.pinda.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Member;
import com.itheima.pinda.DTO.LoginRequest;
import com.itheima.pinda.DTO.LoginResponse;

import java.util.List;

/**
 * 用户服务接口
 * @author pinda
 * @since 2025-08-12
 */
public interface UserService extends IService<Member> {

    /**
     * 用户登录
     */
    LoginResponse login(LoginRequest request);

    /**
     * 用户注册
     */
    boolean register(Member member);

    /**
     * 根据手机号查询用户
     */
    Member getByPhone(String phone);

    /**
     * 根据用户名查询用户
     */
    Member getByUsername(String username);

    /**
     * 根据认证ID查询用户
     */
    Member getByAuthId(String authId);

    /**
     * 查询用户列表
     */
    List<Member> getUserList(String keyword, Integer status, Integer page, Integer size);

    /**
     * 查询用户总数
     */
    long getUserCount(String keyword, Integer status);

    /**
     * 更新用户信息
     */
    boolean updateUser(Member member);

    /**
     * 删除用户
     */
    boolean deleteUser(String userId);

    /**
     * 修改密码
     */
    boolean changePassword(String userId, String oldPassword, String newPassword);

    /**
     * 重置密码
     */
    boolean resetPassword(String userId, String newPassword);
}
