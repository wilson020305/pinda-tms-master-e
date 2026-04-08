package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.controller.dto.ApprovalActionDTO;
import com.itheima.pinda.controller.dto.ConfirmPaymentDTO;
import com.itheima.pinda.controller.dto.CreatePaymentApprovalDTO;
import com.itheima.pinda.payable.entity.PayableRecord;
import com.itheima.pinda.payable.entity.PaymentApproval;
import com.itheima.pinda.payable.service.IPayableRecordService;
import com.itheima.pinda.payable.service.IPaymentApprovalService;
import com.itheima.pinda.common.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

/**
 * 应付账款管理控制器
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Api(tags = "应付账款管理")
@RestController
@RequestMapping("/payable")
public class PayableController {
    
    @Autowired
    private IPayableRecordService payableRecordService;
    
    @Autowired
    private IPaymentApprovalService paymentApprovalService;
    
    @ApiOperation("创建应付账款记录")
    @PostMapping("/record")
    public Result createPayableRecord(@RequestBody PayableRecord payableRecord) {
        boolean success = payableRecordService.createPayableRecord(payableRecord);
        if (success) {
            return Result.ok().put("data", payableRecord);
        } else {
            return Result.error("创建应付账款记录失败");
        }
    }
    
    @ApiOperation("获取应付账款记录列表")
    @GetMapping("/records")
    public Result getPayableRecords(
            @ApiParam("页码") @RequestParam(required = false, defaultValue = "1") Long current,
            @ApiParam("每页条数") @RequestParam(required = false, defaultValue = "10") Long size,
            @ApiParam("合作伙伴ID") @RequestParam(required = false) String partnerId,
            @ApiParam("付款状态") @RequestParam(required = false) String status,
            @ApiParam("开始日期") @RequestParam(required = false) String startDate,
            @ApiParam("结束日期") @RequestParam(required = false) String endDate) {
        Integer parsedStatus = parseInteger(status);
        IPage<PayableRecord> page = payableRecordService.pageQuery(current, size, partnerId, parsedStatus, startDate, endDate);
        Map<String, Object> data = new HashMap<>();
        data.put("records", page.getRecords());
        data.put("total", page.getTotal());
        data.put("current", page.getCurrent());
        data.put("size", page.getSize());
        return Result.ok().put("data", data);
    }
    
    @ApiOperation("创建付款审批")
    @PostMapping("/approval")
    public Result createPaymentApproval(@Valid @RequestBody CreatePaymentApprovalDTO dto) {
        if (dto.getRecordIds() == null || dto.getRecordIds().isEmpty()) {
            return Result.error("recordIds不能为空");
        }
        if (dto.getExpectedPayDate() != null && !dto.getExpectedPayDate().trim().isEmpty()) {
            try {
                LocalDate.parse(dto.getExpectedPayDate().trim());
            } catch (DateTimeParseException e) {
                return Result.error("expectedPayDate格式错误，需为yyyy-MM-dd");
            }
        }
        int created = 0;
        for (String recordId : dto.getRecordIds()) {
            PayableRecord payableRecord = payableRecordService.getById(recordId);
            if (payableRecord == null) {
                continue;
            }
            PaymentApproval paymentApproval = new PaymentApproval();
            paymentApproval.setPayableRecordId(recordId);
            paymentApproval.setRequestAmount(payableRecord.getUnpaidAmount() == null ? BigDecimal.ZERO : payableRecord.getUnpaidAmount());
            paymentApproval.setApprovalStatus(1);
            paymentApproval.setApplicant("finance");
            paymentApproval.setApprover("finance_leader");
            paymentApproval.setRemark(dto.getTitle() == null ? dto.getRemark() : dto.getTitle() + " | " + (dto.getRemark() == null ? "" : dto.getRemark()));
            boolean success = paymentApprovalService.submitPaymentApplication(paymentApproval);
            if (success) {
                payableRecordService.updateBusinessStatus(recordId, 2, 0, null, null);
                created++;
            }
        }
        if (created == 0) {
            return Result.error("创建付款审批失败");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("createdCount", created);
        data.put("recordIds", dto.getRecordIds());
        return Result.ok().put("data", data);
    }
    
    @ApiOperation("获取付款审批列表")
    @GetMapping("/approvals")
    public Result getPaymentApprovals(
            @ApiParam("页码") @RequestParam(required = false, defaultValue = "1") Long current,
            @ApiParam("每页条数") @RequestParam(required = false, defaultValue = "10") Long size,
            @ApiParam("审批状态") @RequestParam(required = false) String status,
            @ApiParam("审批人") @RequestParam(required = false) String approver) {
        Integer parsedStatus = parseInteger(status);
        IPage<PaymentApproval> page = paymentApprovalService.pageQuery(current, size, parsedStatus, approver);
        Map<String, Object> data = new HashMap<>();
        data.put("records", page.getRecords());
        data.put("total", page.getTotal());
        data.put("current", page.getCurrent());
        data.put("size", page.getSize());
        return Result.ok().put("data", data);
    }
    
    @ApiOperation("审批付款")
    @PostMapping("/approval/{approvalId}/approve")
    public Result approvePayment(@PathVariable String approvalId, @Valid @RequestBody ApprovalActionDTO dto) {
        boolean success = paymentApprovalService.approvePaymentApplication(approvalId, 2, dto.getApprover(), dto.getComment());
        if (!success) {
            return Result.error("审批失败，审批人不匹配或记录不存在");
        }
        return Result.ok("付款审批成功");
    }
    
    @ApiOperation("拒绝付款")
    @PostMapping("/approval/{approvalId}/reject")
    public Result rejectPayment(@PathVariable String approvalId, @Valid @RequestBody ApprovalActionDTO dto) {
        boolean success = paymentApprovalService.approvePaymentApplication(approvalId, 3, dto.getApprover(), dto.getReason());
        if (!success) {
            return Result.error("拒绝失败，审批人不匹配或记录不存在");
        }
        return Result.ok("付款已拒绝");
    }

    @ApiOperation("确认付款")
    @PostMapping("/approval/{approvalId}/confirm")
    public Result confirmPayment(@PathVariable String approvalId, @Valid @RequestBody ConfirmPaymentDTO dto) {
        boolean success = paymentApprovalService.confirmPayment(approvalId, dto.getActualAmount(), dto.getPaymentVoucher());
        if (!success) {
            return Result.error("确认付款失败");
        }
        return Result.ok("确认付款成功");
    }

    private Integer parseInteger(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return null;
        }
    }
}
