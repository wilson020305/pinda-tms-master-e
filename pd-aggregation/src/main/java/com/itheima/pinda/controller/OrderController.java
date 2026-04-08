package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.feign.OrderFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 订单管理控制器
 *
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Slf4j
@RestController
@RequestMapping("/order")
@Api(tags = "订单管理")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderFeign orderFeign;

    /**
     * 创建订单
     */
    @PostMapping("/create")
    @ApiOperation("创建订单")
    public Result<OrderDTO> createOrder(@Valid @RequestBody OrderDTO orderDTO) {
        try {
            log.info("开始创建订单，发货人：{}", orderDTO.getSenderName());
            OrderDTO order = orderFeign.save(orderDTO);
            log.info("订单创建成功，订单ID: {}", order.getId());
            return Result.success("订单创建成功", order);
        } catch (Exception e) {
            log.error("订单创建失败", e);
            return Result.error("订单创建失败: " + e.getMessage());
        }
    }

    /**
     * 分页查询订单
     */
    @GetMapping("/page")
    @ApiOperation("分页查询订单")
    public Result<PageResponse<OrderDTO>> getOrderPage(
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("页大小") @RequestParam(defaultValue = "10") Integer pageSize,
            @ApiParam("订单号") @RequestParam(required = false) String orderNo,
            @ApiParam("状态") @RequestParam(required = false) Integer status,
            @ApiParam("客户ID") @RequestParam(required = false) String memberId,
            @ApiParam("发货人姓名") @RequestParam(required = false) String senderName,
            @ApiParam("收货人姓名") @RequestParam(required = false) String receiverName) {
        try {
            OrderDTO queryDTO = new OrderDTO();
            queryDTO.setPage(page);
            queryDTO.setPageSize(pageSize);
            queryDTO.setOrderNo(orderNo);
            queryDTO.setStatus(status);
            queryDTO.setMemberId(memberId);
            queryDTO.setSenderName(senderName);
            queryDTO.setReceiverName(receiverName);

            PageResponse<OrderDTO> result = orderFeign.findByPage(queryDTO);
            return Result.success(result);
        } catch (Exception e) {
            log.error("查询订单失败", e);
            return Result.error("查询订单失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID查询订单详情
     */
    @GetMapping("/{id}")
    @ApiOperation("查询订单详情")
    public Result<OrderDTO> getOrderById(@ApiParam("订单ID") @PathVariable String id) {
        try {
            OrderDTO order = orderFeign.findById(id);
            if (order != null) {
                return Result.success(order);
            } else {
                return Result.error("订单不存在");
            }
        } catch (Exception e) {
            log.error("查询订单详情失败", e);
            return Result.error("查询订单详情失败: " + e.getMessage());
        }
    }

}
