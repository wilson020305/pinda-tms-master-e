package com.itheima.pinda.billing.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.billing.entity.SettlementRecord;

import java.util.List;

/**
 * 结算记录服务接口
 * 
 * @author itheima
 * @since 2024-01-01
 */
public interface ISettlementRecordService extends IService<SettlementRecord> {

    /**
     * 获取结算记录列表
     * 
     * @param customerId 客户ID
     * @param status     状态
     * @return 结算记录列表
     */
    List<SettlementRecord> getSettlementRecords(String customerId, String status);

    /**
     * 执行结算
     * 
     * @param settlementId 结算ID
     */
    void executeSettlement(String settlementId);

    /**
     * 创建结算记录
     * 
     * @param settlementRecord 结算记录
     * @return 是否成功
     */
    boolean createSettlementRecord(SettlementRecord settlementRecord);

    /**
     * 根据客户ID获取结算记录
     * 
     * @param customerId 客户ID
     * @return 结算记录列表
     */
    List<SettlementRecord> getByCustomerId(String customerId);

    /**
     * 更新结算状态
     * 
     * @param id     记录ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateStatus(Long id, String status);
}


