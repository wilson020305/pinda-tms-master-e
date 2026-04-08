package com.itheima.pinda.reconciliation.api;

import com.itheima.pinda.reconciliation.entity.ReconciliationRecord;
import com.itheima.pinda.common.utils.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 对账管理Feign客户端
 * 
 * @author itheima
 * @since 2024-01-01
 */
@FeignClient(name = "pd-reconciliation", path = "/reconciliation")
public interface ReconciliationApi {
    
    @PostMapping("/record")
    Result<ReconciliationRecord> createReconciliationRecord(@RequestBody ReconciliationRecord record);
    
    @GetMapping("/records")
    Result<List<ReconciliationRecord>> getReconciliationRecords(
            @RequestParam(value = "customerId", required = false) String customerId,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate);
    
    @PostMapping("/execute/{recordId}")
    Result<String> executeReconciliation(@PathVariable("recordId") String recordId);
    
    @PostMapping("/confirm/{recordId}")
    Result<String> confirmReconciliation(@PathVariable("recordId") String recordId);
}
