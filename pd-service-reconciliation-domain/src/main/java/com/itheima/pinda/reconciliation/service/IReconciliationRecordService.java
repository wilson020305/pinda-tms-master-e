package com.itheima.pinda.reconciliation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.reconciliation.entity.ReconciliationRecord;

import java.util.List;

/**
 * 对账记录服务接口
 */
public interface IReconciliationRecordService extends IService<ReconciliationRecord> {
    /**
     * 条件查询对账记录
     */
    List<ReconciliationRecord> getReconciliationRecords(String recordCode, String customerId, String customerName, String status, String startDate, String endDate);

    /** 执行对账 */
    void executeReconciliation(String recordId);

    /** 确认对账 */
    void confirmReconciliation(String recordId);
}
