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
 * 
 * @author TMS开发团队
 * @since 2025-08-18
 */
public interface OrderService extends IService<Order> {

    /**
     * 创建订单
     * 
     * @param request 创建订单请求
     * @param memberId 客户ID
     * @return 创建的订单
     */
    Order createOrder(CreateOrderRequest request, String memberId);

    /**
     * 更新订单状态
     * 
     * @param request 更新订单状态请求
     * @return 是否更新成功
     */
    boolean updateOrderStatus(UpdateOrderStatusRequest request);

    /**
     * 分页查询订单
     * 
     * @param request 查询请求
     * @return 分页结果
     */
    IPage<Order> queryOrders(OrderQueryRequest request);

    /**
     * 根据ID查询订单详情
     * 
     * @param orderId 订单ID
     * @return 订单详情
     */
    Order getOrderDetail(String orderId);

    /**
     * 根据订单编号查询订单
     * 
     * @param orderNo 订单编号
     * @return 订单信息
     */
    Order getByOrderNo(String orderNo);

    /**
     * 根据客户ID查询订单列表
     * 
     * @param memberId 客户ID
     * @return 订单列表
     */
    List<Order> getOrdersByMemberId(String memberId);

    /**
     * 取消订单
     * 
     * @param orderId 订单ID
     * @param reason 取消原因
     * @return 是否取消成功
     */
    boolean cancelOrder(String orderId, String reason);

    /**
     * 删除订单
     * 
     * @param orderId 订单ID
     * @return 是否删除成功
     */
    boolean deleteOrder(String orderId);

    /**
     * 生成订单编号
     * 
     * @return 订单编号
     */
    String generateOrderNo();

    /**
     * 验证订单信息
     * 
     * @param request 创建订单请求
     * @return 是否验证通过
     */
    boolean validateOrder(CreateOrderRequest request);

    /**
     * 确认订单
     * 
     * @param orderId 订单ID
     * @param operatorId 操作人ID
     * @return 是否确认成功
     */
    boolean confirmOrder(String orderId, String operatorId);

    /**
     * 发货
     * 
     * @param orderId 订单ID
     * @param operatorId 操作人ID
     * @return 是否发货成功
     */
    boolean shipOrder(String orderId, String operatorId);

    /**
     * 签收订单
     * 
     * @param orderId 订单ID
     * @param signedBy 签收人
     * @return 是否签收成功
     */
    boolean signOrder(String orderId, String signedBy);

    /**
     * 获取订单统计信息
     * 
     * @return 统计信息
     */
    java.util.Map<String, Object> getOrderStatistics();

    /**
     * 根据状态查询订单
     * 
     * @param status 订单状态
     * @return 订单列表
     */
    List<Order> getOrdersByStatus(Integer status);
}
