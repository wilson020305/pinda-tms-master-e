package com.itheima.pinda.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Role;

import java.util.List;

/**
 * 角色服务接口
 * @author pinda
 * @since 2025-08-12
 */
public interface RoleService extends IService<Role> {

    /**
     * 根据用户ID查询角色列表
     */
    List<Role> getRolesByUserId(String userId);

    /**
     * 根据角色编码查询角色
     */
    Role getByCode(String code);

    /**
     * 查询角色列表
     */
    List<Role> getRoleList(String keyword, Integer status, Integer page, Integer size);

    /**
     * 查询角色总数
     */
    long getRoleCount(String keyword, Integer status);

    /**
     * 创建角色
     */
    boolean createRole(Role role);

    /**
     * 更新角色
     */
    boolean updateRole(Role role);

    /**
     * 删除角色
     */
    boolean deleteRole(String roleId);

    /**
     * 分配角色权限
     */
    boolean assignPermissions(String roleId, List<String> permissionIds);

    /**
     * 获取角色权限ID列表
     */
    List<String> getRolePermissionIds(String roleId);
}
