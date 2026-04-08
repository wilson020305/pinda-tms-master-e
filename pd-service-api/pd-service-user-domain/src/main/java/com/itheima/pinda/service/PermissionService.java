package com.itheima.pinda.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Permission;

import java.util.List;

/**
 * 权限服务接口
 * @author pinda
 * @since 2025-08-12
 */
public interface PermissionService extends IService<Permission> {

    /**
     * 根据角色ID查询权限列表
     */
    List<Permission> getPermissionsByRoleId(String roleId);

    /**
     * 根据用户ID查询权限列表
     */
    List<Permission> getPermissionsByUserId(String userId);

    /**
     * 根据权限编码查询权限
     */
    Permission getByCode(String code);

    /**
     * 查询权限树
     */
    List<Permission> getPermissionTree(Integer status);

    /**
     * 查询权限列表
     */
    List<Permission> getPermissionList(String keyword, Integer type, Integer status, Integer page, Integer size);

    /**
     * 查询权限总数
     */
    long getPermissionCount(String keyword, Integer type, Integer status);

    /**
     * 创建权限
     */
    boolean createPermission(Permission permission);

    /**
     * 更新权限
     */
    boolean updatePermission(Permission permission);

    /**
     * 删除权限
     */
    boolean deletePermission(String permissionId);

    /**
     * 获取用户权限编码列表
     */
    List<String> getUserPermissionCodes(String userId);

    /**
     * 检查用户是否有指定权限
     */
    boolean hasPermission(String userId, String permissionCode);
}
