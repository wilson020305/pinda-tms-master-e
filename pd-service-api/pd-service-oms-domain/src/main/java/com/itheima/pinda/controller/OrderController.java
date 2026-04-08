package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.Result;
import com.itheima.pinda.entity.Order;
import com.itheima.pinda.DTO.CreateOrderRequest;
import com.itheima.pinda.DTO.OrderQueryRequest;
import com.itheima.pinda.DTO.UpdateOrderStatusRequest;
import com.itheima.pinda.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 订单控制器
 * @author pinda
 * @since 2025-08-12
 */
@RestController
@RequestMapping("/orders")
@Api(tags = "订单管理")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    @ApiOperation("创建订单")
    public Result<Order> createOrder(@Valid @RequestBody CreateOrderRequest request,
                                   @RequestParam String memberId) {
        try {
            Order order = orderService.createOrder(request, memberId);
            return Result.success("订单创建成功", order);
        } catch (Exception e) {
            return Result.error("订单创建失败：" + e.getMessage());
        }
    }

    @GetMapping("/{orderId}")
    @ApiOperation("查询订单详情")
    public Result<Order> getOrderDetail(@ApiParam("订单ID") @PathVariable String orderId) {
        try {
            Order order = orderService.getOrderDetail(orderId);
            if (order != null) {
                return Result.success(order);
            } else {
                return Result.error("订单不存在");
            }
        } catch (Exception e) {
            return Result.error("查询订单失败：" + e.getMessage());
        }
    }

    @GetMapping("/no/{orderNo}")
    @ApiOperation("根据订单编号查询订单")
    public Result<Order> getByOrderNo(@ApiParam("订单编号") @PathVariable String orderNo) {
        try {
            Order order = orderService.getByOrderNo(orderNo);
            if (order != null) {
                return Result.success(order);
            } else {
                return Result.error("订单不存在");
            }
        } catch (Exception e) {
            return Result.error("查询订单失败：" + e.getMessage());
        }
    }

    @GetMapping("/member/{memberId}")
    @ApiOperation("查询客户订单列表")
    public Result<List<Order>> getOrdersByMemberId(@ApiParam("客户ID") @PathVariable String memberId) {
        try {
            List<Order> orders = orderService.getOrdersByMemberId(memberId);
            return Result.success(orders);
        } catch (Exception e) {
            return Result.error("查询订单列表失败：" + e.getMessage());
        }
    }

    @PostMapping("/query")
    @ApiOperation("分页查询订单")
    public Result<IPage<Order>> queryOrders(@RequestBody OrderQueryRequest request) {
        try {
            IPage<Order> page = orderService.queryOrders(request);
            return Result.success(page);
        } catch (Exception e) {
            return Result.error("查询订单失败：" + e.getMessage());
        }
    }

    @PutMapping("/{orderId}/status")
    @ApiOperation("更新订单状态")
    public Result<Void> updateOrderStatus(@ApiParam("订单ID") @PathVariable String orderId,
                                        @Valid @RequestBody UpdateOrderStatusRequest request) {
        try {
            request.setOrderId(orderId);
            boolean success = orderService.updateOrderStatus(request);
            if (success) {
                return Result.<Void>success(null);
            } else {
                return Result.<Void>error("订单状态更新失败");
            }
        } catch (Exception e) {
            return Result.<Void>error("订单状态更新失败：" + e.getMessage());
        }
    }

    @PostMapping("/{orderId}/cancel")
    @ApiOperation("取消订单")
    public Result<Void> cancelOrder(@ApiParam("订单ID") @PathVariable String orderId,
                                  @RequestParam String reason) {
        try {
            boolean success = orderService.cancelOrder(orderId, reason);
            if (success) {
                return Result.<Void>success(null);
            } else {
                return Result.<Void>error("订单取消失败");
            }
        } catch (Exception e) {
            return Result.<Void>error("订单取消失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{orderId}")
    @ApiOperation("删除订单")
    public Result<Void> deleteOrder(@ApiParam("订单ID") @PathVariable String orderId) {
        try {
            boolean success = orderService.deleteOrder(orderId);
            if (success) {
                return Result.<Void>success(null);
            } else {
                return Result.<Void>error("订单删除失败");
            }
        } catch (Exception e) {
            return Result.error("订单删除失败：" + e.getMessage());
        }
    }

    @GetMapping("/status/{status}")
    @ApiOperation("根据状态查询订单")
    public Result<List<Order>> getOrdersByStatus(@ApiParam("订单状态") @PathVariable Integer status) {
        try {
            List<Order> orders = orderService.lambdaQuery().eq(Order::getStatus, status).list();
            return Result.success(orders);
        } catch (Exception e) {
            return Result.error("查询订单失败：" + e.getMessage());
        }
    }
}
