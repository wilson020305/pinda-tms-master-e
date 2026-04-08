package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.billing.entity.BillingRecord;
import com.itheima.pinda.billing.service.IBillingRecordService;
import com.itheima.pinda.billing.service.PriceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 计费与结算控制器
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Api(tags = "计费与结算管理")
@RestController
@RequestMapping("/billing")
public class BillingController {
    
    @Autowired
    private IBillingRecordService billingRecordService;

    @Autowired
    private PriceService priceService;

    @ApiOperation("健康检查")
    @GetMapping("/health")
    public String health() {
        return "计费与结算服务运行正常";
    }

    @ApiOperation("根据ID查询计费记录")
    @GetMapping("/{id}")
    public BillingRecord getBillingRecordById(@PathVariable Long id) {
        return billingRecordService.getById(id);
    }

    @ApiOperation("查询所有计费记录")
    @GetMapping("/list")
    public List<BillingRecord> getAllBillingRecords() {
        return billingRecordService.list();
    }

    @ApiOperation("计算订单价格")
    @PostMapping("/calculate")
    public Map<String, Object> calculateOrderPrice(@RequestBody OrderDTO orderDTO) {
        return priceService.calculateOrderPrice(orderDTO);
    }
}
