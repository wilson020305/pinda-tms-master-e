package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色Mapper接口
 * @author pinda
 * @since 2025-08-12
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {

    /**
     * 根据用户ID查询角色列表
     */
    List<Role> selectByUserId(@Param("userId") String userId);

    /**
     * 根据角色编码查询角色
     */
    Role selectByCode(@Param("code") String code);

    /**
     * 查询角色列表
     */
    List<Role> selectList(@Param("keyword") String keyword, 
                          @Param("status") Integer status,
                          @Param("offset") Integer offset, 
                          @Param("limit") Integer limit);

    /**
     * 查询角色总数
     */
    long selectCount(@Param("keyword") String keyword, @Param("status") Integer status);
}
