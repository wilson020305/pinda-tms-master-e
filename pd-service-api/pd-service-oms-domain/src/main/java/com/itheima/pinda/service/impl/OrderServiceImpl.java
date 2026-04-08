package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.Order;
import com.itheima.pinda.DTO.CreateOrderRequest;
import com.itheima.pinda.DTO.OrderQueryRequest;
import com.itheima.pinda.DTO.UpdateOrderStatusRequest;
import com.itheima.pinda.enums.OrderStatusEnum;
import com.itheima.pinda.mapper.OrderMapper;
import com.itheima.pinda.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * 订单服务实现类
 * @author pinda
 * @since 2025-08-12
 */
@Slf4j
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Order createOrder(CreateOrderRequest request, String memberId) {
        try {
            // 验证订单信息
            if (!validateOrder(request)) {
                throw new RuntimeException("订单信息验证失败");
            }
            
            // 创建订单实体
            Order order = new Order();
            order.setId(UUID.randomUUID().toString());
            order.setOrderNo(generateOrderNo());
            order.setOrderType(request.getOrderType());
            order.setPickupType(request.getPickupType());
            order.setPaymentMethod(request.getPaymentMethod());
            order.setMemberId(memberId);
            order.setStatus(OrderStatusEnum.PENDING.getValue()); // 待确认状态
            
            // 设置发货人信息
            order.setSenderName(request.getSenderName());
            order.setSenderPhone(request.getSenderPhone());
            order.setSenderProvinceId(request.getSenderProvinceId());
            order.setSenderCityId(request.getSenderCityId());
            order.setSenderCountyId(request.getSenderCountyId());
            order.setSenderAddress(request.getSenderAddress());
            
            // 设置收货人信息
            order.setReceiverName(request.getReceiverName());
            order.setReceiverPhone(request.getReceiverPhone());
            order.setReceiverProvinceId(request.getReceiverProvinceId());
            order.setReceiverCityId(request.getReceiverCityId());
            order.setReceiverCountyId(request.getReceiverCountyId());
            order.setReceiverAddress(request.getReceiverAddress());
            
            // 设置货物信息
            order.setWeight(request.getWeight());
            order.setVolume(request.getVolume());
            order.setQuantity(request.getQuantity());
            order.setCargoType(request.getCargoType());
            order.setCargoDescription(request.getCargoDescription());
            order.setSpecialRequirements(request.getSpecialRequirements());
            order.setExpectedDeliveryTime(request.getExpectedDeliveryTime());
            order.setRemark(request.getRemark());
            
            // 计算订单金额
            order.setAmount(calculateOrderAmount(request));
            
            // 设置时间信息
            order.setCreateTime(LocalDateTime.now());
            order.setUpdateTime(LocalDateTime.now());
            order.setCreateUser(memberId);
            order.setUpdateUser(memberId);
            order.setIsDeleted(0);
            
            // 保存订单
            if (save(order)) {
                log.info("订单创建成功: " + order.getOrderNo());
                return order;
            } else {
                throw new RuntimeException("订单保存失败");
            }
        } catch (Exception e) {
            log.error("创建订单失败", e);
            throw new RuntimeException("创建订单失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateOrderStatus(UpdateOrderStatusRequest request) {
        try {
            Order order = getById(request.getOrderId());
            if (order == null) {
                log.warn("订单不存在: " + request.getOrderId());
                return false;
            }
            
            // 检查状态转换是否合法
            if (!isValidStatusTransition(order.getStatus(), request.getNewStatus())) {
                log.warn("订单状态转换不合法: " + order.getStatus() + " -> " + request.getNewStatus());
                return false;
            }
            
            // 更新订单状态
            order.setStatus(request.getNewStatus());
            order.setUpdateTime(LocalDateTime.now());
            order.setUpdateUser(request.getOperatorId());
            
            // 根据新状态设置相应字段
            if (OrderStatusEnum.SHIPPING.getValue().equals(request.getNewStatus())) {
                order.setShipTime(LocalDateTime.now());
                order.setExpressNo(request.getExpressNo());
            } else if (OrderStatusEnum.DELIVERED.getValue().equals(request.getNewStatus())) {
                // 可以设置送达时间
            } else if (OrderStatusEnum.SIGNED.getValue().equals(request.getNewStatus())) {
                order.setActualDeliveryTime(LocalDateTime.now());
            }
            
            // 保存更新
            boolean success = updateById(order);
            if (success) {
                log.info("订单状态更新成功: " + order.getOrderNo() + " -> " + request.getNewStatus());
            }
            return success;
        } catch (Exception e) {
            log.error("更新订单状态失败", e);
            return false;
        }
    }

    @Override
    public IPage<Order> queryOrders(OrderQueryRequest request) {
        try {
            // 构建查询条件
            LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
            
            if (StringUtils.hasText(request.getOrderNo())) {
                wrapper.like(Order::getOrderNo, request.getOrderNo());
            }
            
            if (StringUtils.hasText(request.getMemberId())) {
                wrapper.eq(Order::getMemberId, request.getMemberId());
            }
            
            if (request.getOrderType() != null) {
                wrapper.eq(Order::getOrderType, request.getOrderType());
            }
            
            if (request.getStatus() != null) {
                wrapper.eq(Order::getStatus, request.getStatus());
            }
            
            if (StringUtils.hasText(request.getSenderName())) {
                wrapper.like(Order::getSenderName, request.getSenderName());
            }
            
            if (StringUtils.hasText(request.getSenderPhone())) {
                wrapper.like(Order::getSenderPhone, request.getSenderPhone());
            }
            
            if (StringUtils.hasText(request.getReceiverName())) {
                wrapper.like(Order::getReceiverName, request.getReceiverName());
            }
            
            if (StringUtils.hasText(request.getReceiverPhone())) {
                wrapper.like(Order::getReceiverPhone, request.getReceiverPhone());
            }
            
            if (request.getStartTime() != null) {
                wrapper.ge(Order::getCreateTime, request.getStartTime());
            }
            
            if (request.getEndTime() != null) {
                wrapper.le(Order::getCreateTime, request.getEndTime());
            }
            
            if (request.getMinAmount() != null) {
                wrapper.ge(Order::getAmount, request.getMinAmount());
            }
            
            if (request.getMaxAmount() != null) {
                wrapper.le(Order::getAmount, request.getMaxAmount());
            }
            
            // 排序
            if ("asc".equalsIgnoreCase(request.getSortOrder())) {
                wrapper.orderByAsc(Order::getCreateTime);
            } else {
                wrapper.orderByDesc(Order::getCreateTime);
            }
            
            // 分页查询
            Page<Order> pageParam = new Page<>(request.getPage(), request.getSize());
            return page(pageParam, wrapper);
        } catch (Exception e) {
            log.error("查询订单失败", e);
            throw new RuntimeException("查询订单失败");
        }
    }

    @Override
    public Order getOrderDetail(String orderId) {
        if (StringUtils.isEmpty(orderId)) {
            return null;
        }
        return getById(orderId);
    }

    @Override
    public Order getByOrderNo(String orderNo) {
        if (StringUtils.isEmpty(orderNo)) {
            return null;
        }
        return orderMapper.selectByOrderNo(orderNo);
    }

    @Override
    public List<Order> getOrdersByMemberId(String memberId) {
        if (StringUtils.isEmpty(memberId)) {
            return Collections.emptyList();
        }
        return orderMapper.selectByMemberId(memberId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean cancelOrder(String orderId, String reason) {
        try {
            Order order = getById(orderId);
            if (order == null) {
                log.warn("订单不存在: " + orderId);
                return false;
            }
            
            // 检查是否可以取消
            if (!canCancelOrder(order.getStatus())) {
                log.warn("订单状态不允许取消: " + order.getStatus());
                return false;
            }
            
            // 更新订单状态为已取消
            order.setStatus(OrderStatusEnum.CANCELLED.getValue());
            order.setUpdateTime(LocalDateTime.now());
            order.setRemark("订单已取消: " + reason);
            
            return updateById(order);
        } catch (Exception e) {
            log.error("取消订单失败", e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteOrder(String orderId) {
        try {
            Order order = getById(orderId);
            if (order == null) {
                log.warn("订单不存在: " + orderId);
                return false;
            }
            
            // 检查是否可以删除
            if (!canDeleteOrder(order.getStatus())) {
                log.warn("订单状态不允许删除: " + order.getStatus());
                return false;
            }
            
            // 逻辑删除
            order.setIsDeleted(1);
            order.setUpdateTime(LocalDateTime.now());
            
            return updateById(order);
        } catch (Exception e) {
            log.error("删除订单失败", e);
            return false;
        }
    }

    @Override
    public String generateOrderNo() {
        // 生成订单编号：年月日时分秒+4位随机数
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String random = String.format("%04d", (int)(Math.random() * 10000));
        return "PD" + timestamp + random;
    }

    @Override
    public boolean validateOrder(CreateOrderRequest request) {
        // 基本验证
        if (request == null) {
            return false;
        }
        
        // 验证必填字段
        if (request.getOrderType() == null || request.getPickupType() == null || 
            request.getPaymentMethod() == null) {
            return false;
        }
        
        // 验证发货人信息
        if (StringUtils.isEmpty(request.getSenderName()) || 
            StringUtils.isEmpty(request.getSenderPhone()) ||
            StringUtils.isEmpty(request.getSenderAddress())) {
            return false;
        }
        
        // 验证收货人信息
        if (StringUtils.isEmpty(request.getReceiverName()) || 
            StringUtils.isEmpty(request.getReceiverPhone()) ||
            StringUtils.isEmpty(request.getReceiverAddress())) {
            return false;
        }
        
        // 验证货物信息
        if (request.getWeight() == null || request.getWeight().compareTo(BigDecimal.ZERO) <= 0 ||
            request.getQuantity() == null || request.getQuantity() <= 0 ||
            StringUtils.isEmpty(request.getCargoType())) {
            return false;
        }
        
        return true;
    }

    @Override
    public BigDecimal calculateOrderAmount(CreateOrderRequest request) {
        // 这里应该实现真实的运费计算逻辑
        // 包括基础运费、重量费用、体积费用、特殊要求费用等
        
        BigDecimal baseAmount = BigDecimal.valueOf(20); // 基础运费
        
        // 重量费用：每公斤2元
        BigDecimal weightAmount = request.getWeight().multiply(BigDecimal.valueOf(2));
        
        // 体积费用：每立方米50元
        BigDecimal volumeAmount = BigDecimal.ZERO;
        if (request.getVolume() != null) {
            volumeAmount = request.getVolume().multiply(BigDecimal.valueOf(50));
        }
        
        // 特殊要求费用
        BigDecimal specialAmount = BigDecimal.ZERO;
        if (StringUtils.hasText(request.getSpecialRequirements())) {
            specialAmount = BigDecimal.valueOf(10);
        }
        
        // 计算总金额
        return baseAmount.add(weightAmount).add(volumeAmount).add(specialAmount);
    }

    @Override
    public boolean checkOrderPermission(String orderId, String memberId) {
        if (StringUtils.isEmpty(orderId) || StringUtils.isEmpty(memberId)) {
            return false;
        }
        
        try {
            Order order = getById(orderId);
            if (order == null) {
                return false;
            }
            
            // 检查是否是订单的创建者
            return memberId.equals(order.getMemberId());
        } catch (Exception e) {
            log.error("检查订单权限失败", e);
            return false;
        }
    }

    /**
     * 检查状态转换是否合法
     */
    private boolean isValidStatusTransition(Integer currentStatus, Integer newStatus) {
        // 这里应该实现状态转换的验证逻辑
        // 目前简单实现，可以根据业务需求完善
        return true;
    }

    /**
     * 检查订单是否可以取消
     */
    private boolean canCancelOrder(Integer status) {
        return OrderStatusEnum.PENDING.getValue().equals(status) ||
               OrderStatusEnum.CONFIRMED.getValue().equals(status);
    }

    /**
     * 检查订单是否可以删除
     */
    private boolean canDeleteOrder(Integer status) {
        return OrderStatusEnum.CANCELLED.getValue().equals(status) ||
               OrderStatusEnum.REJECTED.getValue().equals(status);
    }
}
