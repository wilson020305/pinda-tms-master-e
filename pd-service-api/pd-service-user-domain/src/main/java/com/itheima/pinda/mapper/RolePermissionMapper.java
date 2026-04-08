package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.RolePermission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色权限关联Mapper接口
 * @author pinda
 * @since 2025-08-12
 */
@Mapper
public interface RolePermissionMapper extends BaseMapper<RolePermission> {

    /**
     * 根据角色ID查询权限ID列表
     */
    List<String> selectPermissionIdsByRoleId(@Param("roleId") String roleId);

    /**
     * 根据权限ID查询角色ID列表
     */
    List<String> selectRoleIdsByPermissionId(@Param("permissionId") String permissionId);

    /**
     * 批量插入角色权限关联
     */
    int batchInsert(@Param("rolePermissions") List<RolePermission> rolePermissions);

    /**
     * 根据角色ID删除权限关联
     */
    int deleteByRoleId(@Param("roleId") String roleId);

    /**
     * 根据权限ID删除角色关联
     */
    int deleteByPermissionId(@Param("permissionId") String permissionId);
}
