package com.itheima.pinda.controller;

import com.itheima.pinda.common.Result;
import com.itheima.pinda.enums.OrderStatus;
import com.itheima.pinda.enums.OrderStatusEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单状态管理控制器
 * 提供订单状态相关的查询和管理功能
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/order-status")
@Api(tags = "订单状态管理")
@CrossOrigin
public class OrderStatusController {

    /**
     * 获取所有订单状态列表
     */
    @ApiOperation("获取所有订单状态列表")
    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getAllOrderStatus() {
        try {
            List<Map<String, Object>> statusList = new ArrayList<>();
            
            // 添加OrderStatus枚举的状态
            for (OrderStatus status : OrderStatus.values()) {
                Map<String, Object> statusInfo = new HashMap<>();
                statusInfo.put("code", status.getCode());
                statusInfo.put("name", status.getValue());
                statusInfo.put("description", status.getValue());
                statusInfo.put("type", "OrderStatus");
                statusList.add(statusInfo);
            }
            
            // 添加OrderStatusEnum枚举的状态
            for (OrderStatusEnum status : OrderStatusEnum.values()) {
                Map<String, Object> statusInfo = new HashMap<>();
                statusInfo.put("code", status.getCode());
                statusInfo.put("name", status.getName());
                statusInfo.put("description", status.getDescription());
                statusInfo.put("type", "OrderStatusEnum");
                statusList.add(statusInfo);
            }
            
            return Result.success("获取订单状态列表成功", statusList);
        } catch (Exception e) {
            log.error("获取订单状态列表失败", e);
            return Result.error("获取状态列表失败：" + e.getMessage());
        }
    }

    /**
     * 根据状态码获取状态信息
     */
    @ApiOperation("根据状态码获取状态信息")
    @GetMapping("/{statusCode}")
    public Result<Map<String, Object>> getStatusByCode(@ApiParam("状态码") @PathVariable Integer statusCode) {
        try {
            Map<String, Object> statusInfo = new HashMap<>();
            
            // 先在OrderStatus中查找
            for (OrderStatus status : OrderStatus.values()) {
                if (status.getCode().equals(statusCode)) {
                    statusInfo.put("code", status.getCode());
                    statusInfo.put("name", status.getValue());
                    statusInfo.put("description", status.getValue());
                    statusInfo.put("type", "OrderStatus");
                    return Result.success("获取状态信息成功", statusInfo);
                }
            }
            
            // 再在OrderStatusEnum中查找
            for (OrderStatusEnum status : OrderStatusEnum.values()) {
                if (status.getCode().equals(statusCode)) {
                    statusInfo.put("code", status.getCode());
                    statusInfo.put("name", status.getName());
                    statusInfo.put("description", status.getDescription());
                    statusInfo.put("type", "OrderStatusEnum");
                    return Result.success("获取状态信息成功", statusInfo);
                }
            }
            
            return Result.error("未找到对应的状态信息");
        } catch (Exception e) {
            log.error("获取状态信息失败", e);
            return Result.error("获取状态信息失败：" + e.getMessage());
        }
    }

    /**
     * 获取状态流转规则
     */
    @ApiOperation("获取状态流转规则")
    @GetMapping("/flow-rules")
    public Result<Map<String, Object>> getStatusFlowRules() {
        try {
            Map<String, Object> flowRules = new HashMap<>();
            
            // 定义状态流转规则
            Map<String, List<Integer>> rules = new HashMap<>();
            
            // 待支付 -> 已支付、已取消
            rules.put("10", Arrays.asList(20, 90));

            // 已支付 -> 已确认、已取消
            rules.put("20", Arrays.asList(30, 90));

            // 已确认 -> 运输中、已取消
            rules.put("30", Arrays.asList(40, 90));

            // 运输中 -> 已送达、运输异常
            rules.put("40", Arrays.asList(50, 80));

            // 已送达 -> 已完成
            rules.put("50", Arrays.asList(60));

            // 运输异常 -> 运输中、已取消
            rules.put("80", Arrays.asList(40, 90));
            
            flowRules.put("rules", rules);
            flowRules.put("description", "订单状态流转规则");
            
            return Result.success("获取状态流转规则成功", flowRules);
        } catch (Exception e) {
            log.error("获取状态流转规则失败", e);
            return Result.error("获取状态流转规则失败：" + e.getMessage());
        }
    }

    /**
     * 验证状态流转是否合法
     */
    @ApiOperation("验证状态流转是否合法")
    @GetMapping("/validate-flow")
    public Result<Map<String, Object>> validateStatusFlow(@ApiParam("当前状态") @RequestParam Integer currentStatus,
                                            @ApiParam("目标状态") @RequestParam Integer targetStatus) {
        try {
            // 获取流转规则
            Map<String, List<Integer>> rules = getFlowRulesMap();
            
            List<Integer> allowedTargets = rules.get(currentStatus.toString());
            if (allowedTargets == null) {
                return Result.error("当前状态不支持流转");
            }
            
            boolean isValid = allowedTargets.contains(targetStatus);
            
            Map<String, Object> result = new HashMap<>();
            result.put("valid", isValid);
            result.put("currentStatus", currentStatus);
            result.put("targetStatus", targetStatus);
            result.put("allowedTargets", allowedTargets);
            
            return Result.<Map<String, Object>>success("状态流转验证完成", result);
        } catch (Exception e) {
            log.error("验证状态流转失败", e);
            return Result.error("验证状态流转失败：" + e.getMessage());
        }
    }

    /**
     * 获取状态统计信息
     */
    @ApiOperation("获取状态统计信息")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatusStatistics() {
        try {
            Map<String, Object> statistics = new HashMap<>();
            
            // 这里应该调用服务层获取真实的统计数据
            // 目前返回模拟数据
            Map<String, Integer> statusCount = new HashMap<>();
            statusCount.put("待支付", 15);
            statusCount.put("已支付", 25);
            statusCount.put("已确认", 30);
            statusCount.put("运输中", 20);
            statusCount.put("已送达", 45);
            statusCount.put("已完成", 100);
            statusCount.put("运输异常", 5);
            statusCount.put("已取消", 10);
            
            statistics.put("statusCount", statusCount);
            statistics.put("totalOrders", 250);
            statistics.put("activeOrders", 90);
            statistics.put("completedOrders", 100);
            statistics.put("cancelledOrders", 10);
            
            return Result.success("获取状态统计信息成功", statistics);
        } catch (Exception e) {
            log.error("获取状态统计信息失败", e);
            return Result.error("获取状态统计信息失败：" + e.getMessage());
        }
    }

    /**
     * 获取可操作的状态列表
     */
    @ApiOperation("获取可操作的状态列表")
    @GetMapping("/operable")
    public Result<List<Map<String, Object>>> getOperableStatus() {
        try {
            List<Map<String, Object>> operableStatus = new ArrayList<>();
            
            // 定义可操作的状态
            int[] operableCodes = {10, 20, 30, 40, 80, 90};
            
            for (int code : operableCodes) {
                for (OrderStatus status : OrderStatus.values()) {
                    if (status.getCode().equals(code)) {
                        Map<String, Object> statusInfo = new HashMap<>();
                        statusInfo.put("code", status.getCode());
                        statusInfo.put("name", status.getValue());
                        statusInfo.put("description", status.getValue());
                        statusInfo.put("operable", true);
                        operableStatus.add(statusInfo);
                        break;
                    }
                }
            }
            
            return Result.success("获取可操作状态列表成功", operableStatus);
        } catch (Exception e) {
            log.error("获取可操作状态列表失败", e);
            return Result.error("获取可操作状态列表失败：" + e.getMessage());
        }
    }

    /**
     * 获取状态流转规则映射
     */
    private Map<String, List<Integer>> getFlowRulesMap() {
        Map<String, List<Integer>> rules = new HashMap<>();
        rules.put("10", Arrays.asList(20, 90)); // 待支付 -> 已支付、已取消
        rules.put("20", Arrays.asList(30, 90)); // 已支付 -> 已确认、已取消
        rules.put("30", Arrays.asList(40, 90)); // 已确认 -> 运输中、已取消
        rules.put("40", Arrays.asList(50, 80)); // 运输中 -> 已送达、运输异常
        rules.put("50", Arrays.asList(60));     // 已送达 -> 已完成
        rules.put("80", Arrays.asList(40, 90)); // 运输异常 -> 运输中、已取消
        return rules;
    }
}
