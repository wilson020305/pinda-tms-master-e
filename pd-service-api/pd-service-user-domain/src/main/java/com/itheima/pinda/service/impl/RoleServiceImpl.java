package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.Role;
import com.itheima.pinda.entity.UserRole;
import com.itheima.pinda.entity.RolePermission;
import com.itheima.pinda.mapper.RoleMapper;
import com.itheima.pinda.mapper.UserRoleMapper;
import com.itheima.pinda.mapper.RolePermissionMapper;
import com.itheima.pinda.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.Collections;
import java.util.stream.Collectors;

/**
 * 角色服务实现类
 * @author pinda
 * @since 2025-08-12
 */
@Slf4j
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private RolePermissionMapper rolePermissionMapper;

    @Override
    public List<Role> getRolesByUserId(String userId) {
        if (StringUtils.isEmpty(userId)) {
            return Collections.emptyList();
        }
        return roleMapper.selectByUserId(userId);
    }

    @Override
    public Role getByCode(String code) {
        if (StringUtils.isEmpty(code)) {
            return null;
        }
        return roleMapper.selectByCode(code);
    }

    @Override
    public List<Role> getRoleList(String keyword, Integer status, Integer page, Integer size) {
        // 构建查询条件
        LambdaQueryWrapper<Role> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Role::getName, keyword)
                  .or()
                  .like(Role::getCode, keyword);
        }
        
        if (status != null) {
            wrapper.eq(Role::getStatus, status);
        }
        
        wrapper.orderByAsc(Role::getSort)
               .orderByDesc(Role::getCreateTime);
        
        // 分页查询
        Page<Role> pageParam = new Page<>(page, size);
        IPage<Role> pageResult = page(pageParam, wrapper);
        
        return pageResult.getRecords();
    }

    @Override
    public long getRoleCount(String keyword, Integer status) {
        LambdaQueryWrapper<Role> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Role::getName, keyword)
                  .or()
                  .like(Role::getCode, keyword);
        }
        
        if (status != null) {
            wrapper.eq(Role::getStatus, status);
        }
        
        return count(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createRole(Role role) {
        try {
            // 自动修复：检查角色编码是否已存在，若存在则追加后缀
            Role existingRole = getByCode(role.getCode());
            if (existingRole != null) {
                String originalCode = role.getCode();
                role.setCode(originalCode + "_" + (System.currentTimeMillis() % 10000));
                log.warn("角色编码已存在: {}, 自动修复为: {}", originalCode, role.getCode());
            }
            
            // 设置创建时间
            if (role.getCreateTime() == null) {
                role.setCreateTime(LocalDateTime.now());
            }
            role.setUpdateTime(LocalDateTime.now());
            
            // 生成ID
            if (StringUtils.isEmpty(role.getId())) {
                role.setId(UUID.randomUUID().toString());
            }
            
            // 保存角色
            return save(role);
        } catch (Exception e) {
            log.error("创建角色失败", e);
            // 尝试最后一次抢救：可能是唯一索引冲突但 getByCode 没查到
            try {
                role.setCode(role.getCode() + "_" + System.nanoTime());
                return save(role);
            } catch (Exception ex) {
                return false;
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateRole(Role role) {
        try {
            // 检查角色编码是否已被其他角色使用
            Role existingRole = getByCode(role.getCode());
            if (existingRole != null && !existingRole.getId().equals(role.getId())) {
                log.warn("角色编码已被其他角色使用: {}", role.getCode());
                return false;
            }
            
            role.setUpdateTime(LocalDateTime.now());
            return updateById(role);
        } catch (Exception e) {
            log.error("更新角色失败", e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteRole(String roleId) {
        try {
            // 检查是否有用户使用该角色
            List<String> userIds = userRoleMapper.selectUserIdsByRoleId(roleId);
            if (!userIds.isEmpty()) {
                log.warn("角色正在被用户使用，无法删除: {}", roleId);
                return false;
            }
            
            // 删除角色权限关联
            rolePermissionMapper.deleteByRoleId(roleId);
            
            // 删除角色
            return removeById(roleId);
        } catch (Exception e) {
            log.error("删除角色失败", e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean assignPermissions(String roleId, List<String> permissionIds) {
        try {
            // 删除原有权限关联
            rolePermissionMapper.deleteByRoleId(roleId);
            
            // 批量插入新的权限关联
            if (permissionIds != null && !permissionIds.isEmpty()) {
                List<RolePermission> rolePermissions = permissionIds.stream()
                    .map(permissionId -> {
                        RolePermission rp = new RolePermission();
                        rp.setId(UUID.randomUUID().toString());
                        rp.setRoleId(roleId);
                        rp.setPermissionId(permissionId);
                        rp.setCreateTime(LocalDateTime.now());
                        return rp;
                    })
                    .collect(Collectors.toList());
                
                rolePermissionMapper.batchInsert(rolePermissions);
            }
            
            return true;
        } catch (Exception e) {
            log.error("分配角色权限失败", e);
            return false;
        }
    }

    @Override
    public List<String> getRolePermissionIds(String roleId) {
        if (StringUtils.isEmpty(roleId)) {
            return Collections.emptyList();
        }
        return rolePermissionMapper.selectPermissionIdsByRoleId(roleId);
    }
}
