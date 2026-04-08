package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.Permission;
import com.itheima.pinda.entity.RolePermission;
import com.itheima.pinda.entity.UserRole;
import com.itheima.pinda.mapper.PermissionMapper;
import com.itheima.pinda.mapper.RolePermissionMapper;
import com.itheima.pinda.mapper.UserRoleMapper;
import com.itheima.pinda.service.PermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 权限服务实现类
 * @author pinda
 * @since 2025-08-12
 */
@Slf4j
@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {

    @Autowired
    private PermissionMapper permissionMapper;

    @Autowired
    private RolePermissionMapper rolePermissionMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public List<Permission> getPermissionsByRoleId(String roleId) {
        if (StringUtils.isEmpty(roleId)) {
            return new ArrayList<>();
        }
        return permissionMapper.selectByRoleId(roleId);
    }

    @Override
    public List<Permission> getPermissionsByUserId(String userId) {
        if (StringUtils.isEmpty(userId)) {
            return new ArrayList<>();
        }
        return permissionMapper.selectByUserId(userId);
    }

    @Override
    public Permission getByCode(String code) {
        if (StringUtils.isEmpty(code)) {
            return null;
        }
        return permissionMapper.selectByCode(code);
    }

    @Override
    public List<Permission> getPermissionTree(Integer status) {
        // 查询所有权限
        LambdaQueryWrapper<Permission> wrapper = new LambdaQueryWrapper<>();
        if (status != null) {
            wrapper.eq(Permission::getStatus, status);
        }
        wrapper.orderByAsc(Permission::getSort);
        
        List<Permission> allPermissions = list(wrapper);
        
        // 构建权限树
        return buildPermissionTree(allPermissions, null);
    }

    @Override
    public List<Permission> getPermissionList(String keyword, Integer type, Integer status, Integer page, Integer size) {
        // 构建查询条件
        LambdaQueryWrapper<Permission> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Permission::getName, keyword)
                  .or()
                  .like(Permission::getCode, keyword);
        }
        
        if (type != null) {
            wrapper.eq(Permission::getType, type);
        }
        
        if (status != null) {
            wrapper.eq(Permission::getStatus, status);
        }
        
        wrapper.orderByAsc(Permission::getSort)
               .orderByDesc(Permission::getCreateTime);
        
        // 分页查询
        Page<Permission> pageParam = new Page<>(page, size);
        IPage<Permission> pageResult = page(pageParam, wrapper);
        
        return pageResult.getRecords();
    }

    @Override
    public long getPermissionCount(String keyword, Integer type, Integer status) {
        LambdaQueryWrapper<Permission> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Permission::getName, keyword)
                  .or()
                  .like(Permission::getCode, keyword);
        }
        
        if (type != null) {
            wrapper.eq(Permission::getType, type);
        }
        
        if (status != null) {
            wrapper.eq(Permission::getStatus, status);
        }
        
        return count(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createPermission(Permission permission) {
        try {
            // 检查权限编码是否已存在
            Permission existingPermission = getByCode(permission.getCode());
            if (existingPermission != null) {
                log.warn("权限编码已存在: {}", permission.getCode());
                return false;
            }
            
            // 设置创建时间
            permission.setCreateTime(LocalDateTime.now());
            permission.setUpdateTime(LocalDateTime.now());
            
            // 生成ID
            if (StringUtils.isEmpty(permission.getId())) {
                permission.setId(UUID.randomUUID().toString());
            }
            
            // 保存权限
            return save(permission);
        } catch (Exception e) {
            log.error("创建权限失败", e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePermission(Permission permission) {
        try {
            // 检查权限编码是否已被其他权限使用
            Permission existingPermission = getByCode(permission.getCode());
            if (existingPermission != null && !existingPermission.getId().equals(permission.getId())) {
                log.warn("权限编码已被其他权限使用: {}", permission.getCode());
                return false;
            }
            
            permission.setUpdateTime(LocalDateTime.now());
            return updateById(permission);
        } catch (Exception e) {
            log.error("更新权限失败", e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePermission(String permissionId) {
        try {
            // 检查是否有角色使用该权限
            List<String> roleIds = rolePermissionMapper.selectRoleIdsByPermissionId(permissionId);
            if (!roleIds.isEmpty()) {
                log.warn("权限正在被角色使用，无法删除: {}", permissionId);
                return false;
            }
            
            // 检查是否有子权限
            LambdaQueryWrapper<Permission> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Permission::getParentId, permissionId);
            long childCount = count(wrapper);
            if (childCount > 0) {
                log.warn("权限有子权限，无法删除: {}", permissionId);
                return false;
            }
            
            // 删除权限
            return removeById(permissionId);
        } catch (Exception e) {
            log.error("删除权限失败", e);
            return false;
        }
    }

    @Override
    public List<String> getUserPermissionCodes(String userId) {
        if (StringUtils.isEmpty(userId)) {
            return Collections.emptyList();
        }
        
        try {
            // 获取用户角色ID列表
            List<String> roleIds = userRoleMapper.selectRoleIdsByUserId(userId);
            if (roleIds.isEmpty()) {
                return Collections.emptyList();
            }
            
            // 获取角色权限ID列表
            Set<String> permissionIds = new HashSet<>();
            for (String roleId : roleIds) {
                List<String> rolePermissionIds = rolePermissionMapper.selectPermissionIdsByRoleId(roleId);
                permissionIds.addAll(rolePermissionIds);
            }
            
            // 获取权限编码列表
            if (permissionIds.isEmpty()) {
                return Collections.emptyList();
            }
            
            List<Permission> permissions = new ArrayList<>(listByIds(permissionIds));
            return permissions.stream()
                .map(Permission::getCode)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
                
        } catch (Exception e) {
            log.error("获取用户权限编码失败", e);
            return Collections.emptyList();
        }
    }

    @Override
    public boolean hasPermission(String userId, String permissionCode) {
        if (StringUtils.isEmpty(userId) || StringUtils.isEmpty(permissionCode)) {
            return false;
        }
        
        List<String> userPermissions = getUserPermissionCodes(userId);
        return userPermissions.contains(permissionCode);
    }

    /**
     * 构建权限树
     */
    private List<Permission> buildPermissionTree(List<Permission> allPermissions, String parentId) {
        List<Permission> tree = new ArrayList<>();
        
        for (Permission permission : allPermissions) {
            if (Objects.equals(permission.getParentId(), parentId)) {
                // 递归构建子权限
                List<Permission> children = buildPermissionTree(allPermissions, permission.getId());
                // 这里可以设置子权限到父权限中，如果Permission实体有children字段的话
                tree.add(permission);
            }
        }
        
        return tree;
    }
}
