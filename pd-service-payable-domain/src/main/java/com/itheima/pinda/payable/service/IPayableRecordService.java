package com.itheima.pinda.payable.service;

import com.itheima.pinda.payable.entity.PayableRecord;

import java.util.List;

/**
 * 应付账款记录服务接口
 *
 * @author TMS开发团队
 * @since 2025-08-26
 */
public interface IPayableRecordService {

    /**
     * 根据订单ID查询应付账款记录
     * 
     * @param orderId 订单ID
     * @return 应付账款记录列表
     */
    List<PayableRecord> getByOrderId(String orderId);

    /**
     * 根据供应商ID查询应付账款记录
     * 
     * @param supplierId 供应商ID
     * @return 应付账款记录列表
     */
    List<PayableRecord> getBySupplierId(String supplierId);

    /**
     * 根据状态查询应付账款记录
     * 
     * @param status 状态
     * @return 应付账款记录列表
     */
    List<PayableRecord> getByStatus(Integer status);

    /**
     * 更新付款状态
     * 
     * @param id 记录ID
     * @param paidAmount 已付金额
     * @return 是否成功
     */
    boolean updatePaymentStatus(String id, java.math.BigDecimal paidAmount);

    /**
     * 创建应付账款记录
     * 
     * @param payableRecord 应付账款记录
     * @return 是否成功
     */
    boolean createPayableRecord(PayableRecord payableRecord);

    /**
     * 分页查询应付账款记录
     * 
     * @param current 当前页
     * @param size 页大小
     * @param supplierId 供应商ID（可选）
     * @param status 状态（可选）
     * @return 分页结果
     */
    com.baomidou.mybatisplus.core.metadata.IPage<PayableRecord> pageQuery(
            long current, long size, String supplierId, Integer status);
}
