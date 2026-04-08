package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户Mapper接口
 * @author pinda
 * @since 2025-08-12
 */
@Mapper
public interface UserMapper extends BaseMapper<Member> {

    /**
     * 根据手机号查询用户
     */
    Member selectByPhone(@Param("phone") String phone);

    /**
     * 根据用户名查询用户
     */
    Member selectByUsername(@Param("username") String username);

    /**
     * 根据认证ID查询用户
     */
    Member selectByAuthId(@Param("authId") String authId);

    /**
     * 查询用户列表
     */
    List<Member> selectList(@Param("keyword") String keyword, 
                           @Param("status") Integer status,
                           @Param("offset") Integer offset, 
                           @Param("limit") Integer limit);

    /**
     * 查询用户总数
     */
    long selectCount(@Param("keyword") String keyword, @Param("status") Integer status);
}
