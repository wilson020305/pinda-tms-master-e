package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.DTO.CreateOrderRequest;
import com.itheima.pinda.DTO.OrderQueryRequest;
import com.itheima.pinda.DTO.UpdateOrderStatusRequest;
import com.itheima.pinda.entity.Order;

import java.util.List;

/**
 * 订单服务接口
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
public interface OrderService {
    
    /**
     * 创建订单
     */
    Order createOrder(CreateOrderRequest request, String memberId);
    
    /**
     * 获取订单详情
     */
    Order getOrderDetail(String orderId);
    
    /**
     * 分页查询订单
     */
    IPage<Order> getOrderPage(OrderQueryRequest request);
    
    /**
     * 更新订单状态
     */
    boolean updateOrderStatus(UpdateOrderStatusRequest request);
    
    /**
     * 根据客户ID查询订单
     */
    List<Order> getOrdersByMemberId(String memberId);
    
    /**
     * 根据订单编号查询
     */
    Order getByOrderNo(String orderNo);
    
    /**
     * 取消订单
     */
    boolean cancelOrder(String orderId, String reason);
    
    /**
     * 删除订单
     */
    boolean deleteOrder(String orderId);

    /**
     * 更新订单
     */
    boolean updateOrder(String orderId, Order order);
    
    /**
     * 生成订单编号
     */
    String generateOrderNo();

    /**
     * 查询订单列表
     */
    IPage<Order> queryOrders(OrderQueryRequest request);

    /**
     * 验证订单
     */
    boolean validateOrder(CreateOrderRequest request);
}
