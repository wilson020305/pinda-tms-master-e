package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.CustomerInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 客户扩展信息Mapper
 */
@Mapper
@Repository
public interface CustomerInfoMapper extends BaseMapper<CustomerInfo> {
    
    /**
     * 根据用户ID查询客户关联信息
     */
    CustomerInfo selectByUserId(@Param("userId") Long userId);
    
    /**
     * 根据客户ID查询扩展信息
     */
    CustomerInfo selectByCustomerId(@Param("customerId") Long customerId);
}
