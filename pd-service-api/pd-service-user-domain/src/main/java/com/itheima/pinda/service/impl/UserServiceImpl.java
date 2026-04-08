package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.Member;
import com.itheima.pinda.DTO.LoginRequest;
import com.itheima.pinda.DTO.LoginResponse;
import com.itheima.pinda.mapper.UserMapper;
import com.itheima.pinda.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * 用户服务实现类
 * @author pinda
 * @since 2025-08-12
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, Member> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public LoginResponse login(LoginRequest request) {
        // 这里应该实现真实的登录逻辑，包括密码验证、JWT生成等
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
        response.setLoginTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        // 模拟角色和权限
        response.setRoles(Arrays.asList("CUSTOMER"));
        response.setPermissions(Arrays.asList("order:create", "order:view"));
        
        return response;
    }

    @Override
    public boolean register(Member member) {
        try {
            // 生成ID
            if (StringUtils.isEmpty(member.getId())) {
                member.setId(UUID.randomUUID().toString());
            }
            
            // 保存用户
            return save(member);
        } catch (Exception e) {
            log.error("用户注册失败", e);
            return false;
        }
    }

    @Override
    public Member getByPhone(String phone) {
        if (StringUtils.isEmpty(phone)) {
            return null;
        }
        return userMapper.selectByPhone(phone);
    }

    @Override
    public Member getByUsername(String username) {
        if (StringUtils.isEmpty(username)) {
            return null;
        }
        return userMapper.selectByUsername(username);
    }

    @Override
    public Member getByAuthId(String authId) {
        if (StringUtils.isEmpty(authId)) {
            return null;
        }
        return userMapper.selectByAuthId(authId);
    }

    @Override
    public List<Member> getUserList(String keyword, Integer status, Integer page, Integer size) {
        // 构建查询条件
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Member::getName, keyword)
                  .or()
                  .like(Member::getPhone, keyword);
        }
        
        if (status != null) {
            // 这里需要根据实际的Member实体字段来调整
            // wrapper.eq(Member::getStatus, status);
        }
        
        wrapper.orderByDesc(Member::getId);
        
        // 分页查询
        Page<Member> pageParam = new Page<>(page, size);
        IPage<Member> pageResult = page(pageParam, wrapper);
        
        return pageResult.getRecords();
    }

    @Override
    public long getUserCount(String keyword, Integer status) {
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Member::getName, keyword)
                  .or()
                  .like(Member::getPhone, keyword);
        }
        
        if (status != null) {
            // wrapper.eq(Member::getStatus, status);
        }
        
        return count(wrapper);
    }

    @Override
    public boolean updateUser(Member member) {
        try {
            return updateById(member);
        } catch (Exception e) {
            log.error("更新用户失败", e);
            return false;
        }
    }

    @Override
    public boolean deleteUser(String userId) {
        try {
            return removeById(userId);
        } catch (Exception e) {
            log.error("删除用户失败", e);
            return false;
        }
    }

    @Override
    public boolean changePassword(String userId, String oldPassword, String newPassword) {
        // 这里应该实现真实的密码修改逻辑
        // 包括验证旧密码、加密新密码等
        try {
            Member member = getById(userId);
            if (member == null) {
                return false;
            }
            
            // 验证旧密码（这里应该实现真实的密码验证）
            // if (!passwordEncoder.matches(oldPassword, member.getPassword())) {
            //     return false;
            // }
            
            // 设置新密码（这里应该对新密码进行加密）
            // member.setPassword(passwordEncoder.encode(newPassword));
            
            return updateById(member);
        } catch (Exception e) {
            log.error("修改密码失败", e);
            return false;
        }
    }

    @Override
    public boolean resetPassword(String userId, String newPassword) {
        try {
            Member member = getById(userId);
            if (member == null) {
                return false;
            }
            
            // 设置新密码（这里应该对新密码进行加密）
            // member.setPassword(passwordEncoder.encode(newPassword));
            
            return updateById(member);
        } catch (Exception e) {
            log.error("重置密码失败", e);
            return false;
        }
    }
}
