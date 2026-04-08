package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.Permission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 权限Mapper接口
 * @author pinda
 * @since 2025-08-12
 */
@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {

    /**
     * 根据角色ID查询权限列表
     */
    List<Permission> selectByRoleId(@Param("roleId") String roleId);

    /**
     * 根据用户ID查询权限列表
     */
    List<Permission> selectByUserId(@Param("userId") String userId);

    /**
     * 根据权限编码查询权限
     */
    Permission selectByCode(@Param("code") String code);

    /**
     * 查询权限树
     */
    List<Permission> selectTree(@Param("status") Integer status);

    /**
     * 查询权限列表
     */
    List<Permission> selectList(@Param("keyword") String keyword, 
                                @Param("type") Integer type,
                                @Param("status") Integer status,
                                @Param("offset") Integer offset, 
                                @Param("limit") Integer limit);

    /**
     * 查询权限总数
     */
    long selectCount(@Param("keyword") String keyword, 
                     @Param("type") Integer type, 
                     @Param("status") Integer status);
}
