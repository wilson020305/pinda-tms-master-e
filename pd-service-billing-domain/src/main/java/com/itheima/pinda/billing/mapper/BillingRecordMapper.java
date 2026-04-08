package com.itheima.pinda.billing.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.billing.entity.BillingRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 计费记录Mapper接口
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Mapper
public interface BillingRecordMapper extends BaseMapper<BillingRecord> {

    /**
     * 根据订单ID查询计费记录
     * 
     * @param orderId 订单ID
     * @return 计费记录列表
     */
    List<BillingRecord> selectByOrderId(@Param("orderId") String orderId);

    /**
     * 根据客户ID查询计费记录
     * 
     * @param customerId 客户ID
     * @return 计费记录列表
     */
    List<BillingRecord> selectByCustomerId(@Param("customerId") String customerId);

    /**
     * 根据订单ID和客户ID查询计费记录
     * 
     * @param orderId    订单ID
     * @param customerId 客户ID
     * @return 计费记录列表
     */
    List<BillingRecord> selectByOrderIdAndCustomerId(@Param("orderId") String orderId, 
                                                     @Param("customerId") String customerId);

    /**
     * 更新计费记录状态
     * 
     * @param id     记录ID
     * @param status 状态
     * @return 更新的记录数
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}


