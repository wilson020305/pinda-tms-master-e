package com.itheima.pinda.billing.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.billing.entity.BillingRecord;

import java.util.List;

/**
 * 计费记录服务接口
 * 
 * @author itheima
 * @since 2024-01-01
 */
public interface IBillingRecordService extends IService<BillingRecord> {

    /**
     * 获取计费记录列表
     * 
     * @param orderId    订单ID
     * @param customerId 客户ID
     * @return 计费记录列表
     */
    List<BillingRecord> getBillingRecords(String orderId, String customerId);

    /**
     * 根据订单ID获取计费记录
     * 
     * @param orderId 订单ID
     * @return 计费记录列表
     */
    List<BillingRecord> getByOrderId(String orderId);

    /**
     * 根据客户ID获取计费记录
     * 
     * @param customerId 客户ID
     * @return 计费记录列表
     */
    List<BillingRecord> getByCustomerId(String customerId);

    /**
     * 创建计费记录
     * 
     * @param billingRecord 计费记录
     * @return 是否成功
     */
    boolean createBillingRecord(BillingRecord billingRecord);

    /**
     * 更新计费记录状态
     * 
     * @param id     记录ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateStatus(Long id, Integer status);
}


