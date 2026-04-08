package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Order;
import com.itheima.pinda.DTO.CreateOrderRequest;
import com.itheima.pinda.DTO.OrderQueryRequest;
import com.itheima.pinda.DTO.UpdateOrderStatusRequest;

import java.util.List;

/**
 * 订单服务接口
 * @author pinda
 * @since 2025-08-12
 */
public interface OrderService extends IService<Order> {

    /**
     * 创建订单
     */
    Order createOrder(CreateOrderRequest request, String memberId);

    /**
     * 更新订单状态
     */
    boolean updateOrderStatus(UpdateOrderStatusRequest request);

    /**
     * 分页查询订单
     */
    IPage<Order> queryOrders(OrderQueryRequest request);

    /**
     * 根据ID查询订单详情
     */
    Order getOrderDetail(String orderId);

    /**
     * 根据订单编号查询订单
     */
    Order getByOrderNo(String orderNo);

    /**
     * 根据客户ID查询订单列表
     */
    List<Order> getOrdersByMemberId(String memberId);

    /**
     * 取消订单
     */
    boolean cancelOrder(String orderId, String reason);

    /**
     * 删除订单
     */
    boolean deleteOrder(String orderId);

    /**
     * 生成订单编号
     */
    String generateOrderNo();

    /**
     * 验证订单信息
     */
    boolean validateOrder(CreateOrderRequest request);

    /**
     * 计算订单金额
     */
    java.math.BigDecimal calculateOrderAmount(CreateOrderRequest request);

    /**
     * 检查订单权限
     */
    boolean checkOrderPermission(String orderId, String memberId);
}
