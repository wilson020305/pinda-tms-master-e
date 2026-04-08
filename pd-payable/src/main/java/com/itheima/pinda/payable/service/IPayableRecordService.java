package com.itheima.pinda.payable.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.payable.entity.PayableRecord;

import java.math.BigDecimal;
import java.util.List;

/**
 * 应付账款记录服务接口
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
public interface IPayableRecordService {

    /**
     * 根据订单ID获取应付记录
     * 
     * @param orderId 订单ID
     * @return 应付记录列表
     */
    List<PayableRecord> getByOrderId(String orderId);

    /**
     * 根据合作伙伴ID获取应付记录
     * 
     * @param partnerId 合作伙伴ID
     * @return 应付记录列表
     */
    List<PayableRecord> getBySupplierId(String partnerId);

    /**
     * 根据付款状态获取应付记录
     * 
     * @param status 付款状态
     * @return 应付记录列表
     */
    List<PayableRecord> getByStatus(Integer status);

    /**
     * 更新付款状态
     * 
     * @param id 记录ID
     * @param paidAmount 已付金额
     * @return 是否成功
     */
    boolean updatePaymentStatus(String id, BigDecimal paidAmount);

    /**
     * 创建应付记录
     * 
     * @param payableRecord 应付记录对象
     * @return 是否成功
     */
    boolean createPayableRecord(PayableRecord payableRecord);

    PayableRecord getById(String id);

    boolean updateBusinessStatus(String id, Integer businessStatus, Integer auditStatus, String auditUser, String auditComment);

    /**
     * 分页查询应付记录
     * 
     * @param current 当前页
     * @param size 页面大小
     * @param partnerId 合作伙伴ID
     * @param status 付款状态
     * @return 分页结果
     */
    IPage<PayableRecord> pageQuery(long current, long size, String partnerId, Integer status, String startDate, String endDate);
}
