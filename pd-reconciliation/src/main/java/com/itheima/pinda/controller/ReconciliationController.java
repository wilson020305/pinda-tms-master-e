package com.itheima.pinda.controller;

import com.itheima.pinda.reconciliation.entity.ReconciliationRecord;
import com.itheima.pinda.reconciliation.service.IReconciliationRecordService;
import com.itheima.pinda.common.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 对账管理控制器
 *
 * 提示：本控制器返回统一的Result（pd-common），data字段承载业务数据
 */
@Api(tags = "对账管理")
@RestController
@RequestMapping("/reconciliation")
@lombok.extern.slf4j.Slf4j
public class ReconciliationController {

    @Autowired
    private IReconciliationRecordService reconciliationRecordService;
    
    @ApiOperation("创建对账记录")
    @PostMapping(value = {"/record", "/create"})
    public Result createReconciliationRecord(@RequestBody ReconciliationRecord record) {
        if (record.getRecordCode() == null || record.getRecordCode().trim().isEmpty()) {
            record.setRecordCode("RC-" + System.currentTimeMillis());
        }
        if (record.getStatus() == null || record.getStatus().trim().isEmpty()) {
            record.setStatus("PENDING");
        } else {
            record.setStatus(normalizeStatus(record.getStatus()));
        }
        if (record.getCustomerId() == null || record.getCustomerId().trim().isEmpty()) {
            record.setCustomerId("CUST-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        reconciliationRecordService.save(record);
        return Result.ok().put("data", record);
    }

    @ApiOperation("获取对账记录列表")
    @GetMapping(value = {"/records", "/list"})
    public Result getReconciliationRecords(
            @ApiParam("对账编码") @RequestParam(required = false) String recordCode,
            @ApiParam("客户ID") @RequestParam(required = false) String customerId,
            @ApiParam("客户名称") @RequestParam(required = false) String customerName,
            @ApiParam("对账状态") @RequestParam(required = false) String status,
            @ApiParam("开始日期") @RequestParam(required = false) String startDate,
            @ApiParam("结束日期") @RequestParam(required = false) String endDate) {
        List<ReconciliationRecord> records = reconciliationRecordService.getReconciliationRecords(
                recordCode,
                customerId,
                customerName,
                normalizeStatus(status),
                startDate,
                endDate
        );
        return Result.ok().put("data", records);
    }

    @ApiOperation("获取对账详情")
    @GetMapping("/{id}")
    public Result getReconciliationRecordById(@PathVariable Long id) {
        ReconciliationRecord record = reconciliationRecordService.getById(id);
        if (record == null) {
            return Result.error("对账记录不存在");
        }
        return Result.ok().put("data", record);
    }

    @ApiOperation("更新对账状态")
    @PutMapping("/{id}/status")
    public Result updateReconciliationStatus(@PathVariable Long id, @RequestBody ReconciliationRecord payload) {
        ReconciliationRecord record = reconciliationRecordService.getById(id);
        if (record == null) {
            return Result.error("对账记录不存在");
        }
        if (payload.getStatus() != null && !payload.getStatus().trim().isEmpty()) {
            record.setStatus(normalizeStatus(payload.getStatus()));
        }
        if ("EXECUTED".equals(record.getStatus())) {
            record.setExecuteTime(new Date());
        }
        if ("CONFIRMED".equals(record.getStatus())) {
            record.setConfirmTime(new Date());
        }
        if (payload.getRemark() != null) {
            record.setRemark(payload.getRemark());
        }
        reconciliationRecordService.updateById(record);
        return Result.ok("状态更新成功").put("data", record);
    }

    @ApiOperation("导出对账数据")
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportReconciliation(
            @ApiParam("对账编码") @RequestParam(required = false) String recordCode,
            @ApiParam("客户ID") @RequestParam(required = false) String customerId,
            @ApiParam("客户名称") @RequestParam(required = false) String customerName,
            @ApiParam("对账状态") @RequestParam(required = false) String status,
            @ApiParam("开始日期") @RequestParam(required = false) String startDate,
            @ApiParam("结束日期") @RequestParam(required = false) String endDate) {
        List<ReconciliationRecord> records = reconciliationRecordService.getReconciliationRecords(
                recordCode, customerId, customerName, normalizeStatus(status), startDate, endDate
        );
        StringBuilder csv = new StringBuilder();
        csv.append("ID,对账编码,客户ID,客户名称,状态,创建时间,执行时间,确认时间,备注\n");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        for (ReconciliationRecord item : records) {
            csv.append(item.getId() == null ? "" : item.getId()).append(",");
            csv.append(safeCsv(item.getRecordCode())).append(",");
            csv.append(safeCsv(item.getCustomerId())).append(",");
            csv.append(safeCsv(item.getCustomerName())).append(",");
            csv.append(safeCsv(item.getStatus())).append(",");
            csv.append(item.getCreateTime() == null ? "" : sdf.format(item.getCreateTime())).append(",");
            csv.append(item.getExecuteTime() == null ? "" : sdf.format(item.getExecuteTime())).append(",");
            csv.append(item.getConfirmTime() == null ? "" : sdf.format(item.getConfirmTime())).append(",");
            csv.append(safeCsv(item.getRemark())).append("\n");
        }
        byte[] body = csv.toString().getBytes(StandardCharsets.UTF_8);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reconciliation.csv")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(body);
    }

    @ApiOperation("执行对账")
    @PostMapping("/execute/{recordId}")
    public Result executeReconciliation(@PathVariable String recordId) {
        reconciliationRecordService.executeReconciliation(recordId);
        return Result.ok("对账执行成功");
    }

    @ApiOperation("确认对账结果")
    @PostMapping("/confirm/{recordId}")
    public Result confirmReconciliation(@PathVariable String recordId) {
        reconciliationRecordService.confirmReconciliation(recordId);
        return Result.ok("对账结果确认成功");
    }

    private String normalizeStatus(String rawStatus) {
        if (rawStatus == null || rawStatus.trim().isEmpty()) {
            return rawStatus;
        }
        String value = rawStatus.trim().toUpperCase();
        if ("待对账".equals(rawStatus)) {
            return "PENDING";
        }
        if ("已对账".equals(rawStatus)) {
            return "EXECUTED";
        }
        if ("已确认".equals(rawStatus)) {
            return "CONFIRMED";
        }
        if ("对账异常".equals(rawStatus)) {
            return "DISPUTED";
        }
        return value;
    }

    private String safeCsv(String value) {
        if (value == null) {
            return "";
        }
        String escaped = value.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }
}
