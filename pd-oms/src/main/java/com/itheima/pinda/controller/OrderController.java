package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.DTO.CreateOrderRequest;
import com.itheima.pinda.DTO.OrderQueryRequest;
import com.itheima.pinda.DTO.UpdateOrderStatusRequest;
import com.itheima.pinda.annotation.RequireRole;
import com.itheima.pinda.common.Result;
import com.itheima.pinda.entity.Order;
import com.itheima.pinda.service.OrderService;
import com.itheima.pinda.utils.RoleContextHolder;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单管理控制器
 * 提供订单的完整CRUD操作和业务功能
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/order")
@Api(tags = "订单管理")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 创建订单
     */
    @ApiOperation("创建订单")
    @PostMapping(value = {"", "/create"})
    @RequireRole({"business_user"})
    public Result<Order> createOrder(@Valid @RequestBody CreateOrderRequest request,
                                   @ApiParam("客户ID") @RequestParam String memberId) {
        try {
            log.info("创建订单请求: {}, 客户ID: {}", request, memberId);
            Order order = orderService.createOrder(request, memberId);
            return Result.success("订单创建成功", order);
        } catch (Exception e) {
            log.error("创建订单失败", e);
            return Result.error("订单创建失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID查询订单详情
     */
    @ApiOperation("根据ID查询订单详情")
    @GetMapping("/{id}")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<Order> getOrderDetail(@ApiParam("订单ID") @PathVariable @NotBlank String id) {
        try {
            Order order = orderService.getOrderDetail(id);
            if (order == null) {
                return Result.error("订单不存在");
            }
            return Result.success("查询成功", order);
        } catch (Exception e) {
            log.error("查询订单详情失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询订单列表
     */
    @ApiOperation("分页查询订单列表")
    @PostMapping("/page")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<IPage<Order>> queryOrders(@Valid @RequestBody OrderQueryRequest request) {
        try {
            log.info("分页查询订单请求: {}", request);
            IPage<Order> result = orderService.queryOrders(request);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("分页查询订单失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据订单编号查询订单
     */
    @ApiOperation("根据订单编号查询订单")
    @GetMapping("/orderNo/{orderNo}")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<Order> getByOrderNo(@ApiParam("订单编号") @PathVariable @NotBlank String orderNo) {
        try {
            Order order = orderService.getByOrderNo(orderNo);
            if (order == null) {
                return Result.error("订单不存在");
            }
            return Result.success("查询成功", order);
        } catch (Exception e) {
            log.error("根据订单编号查询失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据客户ID查询订单列表
     */
    @ApiOperation("根据客户ID查询订单列表")
    @GetMapping("/member/{memberId}")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<List<Order>> getOrdersByMemberId(@ApiParam("客户ID") @PathVariable(required = false) String memberId,
                                                  @ApiParam("用户ID") @RequestParam(required = false) String userId) {
        try {
            List<Order> orders = orderService.getOrdersByMemberId(memberId);
            return Result.success("查询成功", orders);
        } catch (Exception e) {
            log.error("根据客户ID查询订单失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据用户角色获取订单
     */
    @ApiOperation("根据用户角色获取订单")
    @GetMapping("/user")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<List<Order>> getOrdersByUser(@ApiParam("用户ID") @RequestParam(required = false) String userId) {
        try {
            // 如果没有提供userId，可以从当前登录用户获取
            if (userId == null) {
                if (RoleContextHolder.get() != null) {
                    userId = RoleContextHolder.get().getUserId();
                }
            }
            List<Order> orders = orderService.getOrdersByMemberId(userId);
            return Result.success("查询成功", orders);
        } catch (Exception e) {
            log.error("根据用户查询订单失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 更新订单状态
     */
    @ApiOperation("更新订单状态")
    @PutMapping("/{id}/status")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<Boolean> updateOrderStatus(
            @ApiParam("订单ID") @PathVariable @NotBlank String id,
            @ApiParam("状态") @RequestParam Integer status,
            @ApiParam("快递单号") @RequestParam(required = false) String trackingNumber) {
        try {
            log.info("更新订单状态请求: ID={}, Status={}, TrackingNumber={}", id, status, trackingNumber);
            UpdateOrderStatusRequest request = new UpdateOrderStatusRequest();
            request.setOrderId(id);
            // 兼容当前 DTO 字段：newStatus、expressNo
            request.setNewStatus(status);
            request.setExpressNo(trackingNumber);

            boolean success = orderService.updateOrderStatus(request);
            if (success) {
                return Result.success("状态更新成功", true);
            } else {
                return Result.error("状态更新失败");
            }
        } catch (Exception e) {
            log.error("更新订单状态失败", e);
            return Result.error("状态更新失败：" + e.getMessage());
        }
    }

    /**
     * 取消订单
     */
    @ApiOperation("取消订单")
    @PutMapping("/{id}/cancel")
    @RequireRole({"business_user", "system_admin"})
    public Result<Boolean> cancelOrder(@ApiParam("订单ID") @PathVariable @NotBlank String id,
                                     @ApiParam("取消原因") @RequestParam String reason) {
        try {
            log.info("取消订单: {}, 原因: {}", id, reason);
            boolean success = orderService.cancelOrder(id, reason);
            if (success) {
                return Result.success("订单取消成功", true);
            } else {
                return Result.error("订单取消失败");
            }
        } catch (Exception e) {
            log.error("取消订单失败", e);
            return Result.error("取消失败：" + e.getMessage());
        }
    }

    /**
     * 删除订单
     */
    @ApiOperation("删除订单")
    @DeleteMapping("/{id}")
    @RequireRole(value = {"system_admin"}, allowAdmin = false)
    public Result<Boolean> deleteOrder(@ApiParam("订单ID") @PathVariable @NotBlank String id) {
        try {
            log.info("删除订单: {}", id);
            boolean success = orderService.deleteOrder(id);
            if (success) {
                return Result.success("订单删除成功", true);
            } else {
                return Result.error("订单删除失败");
            }
        } catch (Exception e) {
            log.error("删除订单失败", e);
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    @ApiOperation("更新订单")
    @PutMapping("/{id}")
    @RequireRole({"business_user", "business_admin", "system_admin"})
    public Result<Boolean> updateOrder(@ApiParam("订单ID") @PathVariable @NotBlank String id,
                                       @Valid @RequestBody Order order) {
        try {
            boolean success = orderService.updateOrder(id, order);
            if (success) {
                return Result.success("订单更新成功", true);
            }
            return Result.error("订单更新失败");
        } catch (Exception e) {
            log.error("更新订单失败", e);
            return Result.error("订单更新失败：" + e.getMessage());
        }
    }

    /**
     * 生成订单编号
     */
    @ApiOperation("生成订单编号")
    @GetMapping("/generate/orderNo")
    public Result<String> generateOrderNo() {
        try {
            String orderNo = orderService.generateOrderNo();
            return Result.success("生成成功", orderNo);
        } catch (Exception e) {
            log.error("生成订单编号失败", e);
            return Result.error("生成失败：" + e.getMessage());
        }
    }

    /**
     * 验证订单信息
     */
    @ApiOperation("验证订单信息")
    @PostMapping("/validate")
    public Result<Boolean> validateOrder(@Valid @RequestBody CreateOrderRequest request) {
        try {
            boolean valid = orderService.validateOrder(request);
            if (valid) {
                return Result.success("订单信息验证通过", true);
            } else {
                return Result.error("订单信息验证失败");
            }
        } catch (Exception e) {
            log.error("验证订单信息失败", e);
            return Result.error("验证失败：" + e.getMessage());
        }
    }

    /**
     * 获取订单统计信息
     */
    @ApiOperation("获取订单统计信息")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getOrderStatistics(@ApiParam("客户ID") @RequestParam(required = false) String memberId) {
        try {
            Map<String, Object> statistics = new HashMap<>();
            
            if (memberId != null) {
                List<Order> orders = orderService.getOrdersByMemberId(memberId);
                statistics.put("totalOrders", orders.size());
                statistics.put("memberId", memberId);
            } else {
                // 这里可以添加全局统计逻辑
                statistics.put("message", "全局统计功能待实现");
            }
            
            return Result.success("统计信息获取成功", statistics);
        } catch (Exception e) {
            log.error("获取订单统计信息失败", e);
            return Result.error("获取统计信息失败：" + e.getMessage());
        }
    }

    /**
     * 批量更新订单状态
     */
    @ApiOperation("批量更新订单状态")
    @PutMapping("/batch/status")
    public Result<Map<String, Object>> batchUpdateOrderStatus(@RequestBody List<UpdateOrderStatusRequest> requests) {
        try {
            log.info("批量更新订单状态请求: {}", requests);
            int successCount = 0;
            for (UpdateOrderStatusRequest request : requests) {
                if (orderService.updateOrderStatus(request)) {
                    successCount++;
                }
            }
            
            Map<String, Object> result = new HashMap<>();
            result.put("totalCount", requests.size());
            result.put("successCount", successCount);
            result.put("failCount", requests.size() - successCount);
            
            return Result.<Map<String, Object>>success("批量更新完成", result);
        } catch (Exception e) {
            log.error("批量更新订单状态失败", e);
            return Result.error("批量更新失败：" + e.getMessage());
        }
    }
}
