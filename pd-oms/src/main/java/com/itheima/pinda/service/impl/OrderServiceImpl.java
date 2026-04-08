package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.DTO.CreateOrderRequest;
import com.itheima.pinda.DTO.OrderQueryRequest;
import com.itheima.pinda.DTO.UpdateOrderStatusRequest;
import com.itheima.pinda.entity.Order;
import com.itheima.pinda.service.OrderService;
import com.itheima.pinda.enums.UserRoleEnum;
import com.itheima.pinda.utils.RoleContext;
import com.itheima.pinda.utils.RoleContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 订单服务实现类
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @org.springframework.beans.factory.annotation.Autowired
    private com.itheima.pinda.mapper.OrderMapper orderMapper;

    @org.springframework.beans.factory.annotation.Autowired
    private com.itheima.pinda.service.OrderStateManager orderStateManager;

    @Override
    public Order createOrder(CreateOrderRequest request, String memberId) {
        log.info("创建订单: {}, 客户ID: {}", request, memberId);
        RoleContext context = RoleContextHolder.get();

        // 构建实体并显式赋值（最小必填）
        Order order = new Order();
        order.setId(UUID.randomUUID().toString().replace("-", ""));
        order.setOrderNo(generateOrderNo());
        order.setMemberId(memberId);
        order.setOrderType(request.getOrderType());
        order.setPickupType(request.getPickupType());
        order.setPaymentMethod(request.getPaymentMethod());
        order.setSenderName(request.getSenderName());
        order.setSenderPhone(request.getSenderPhone());
        order.setSenderAddress(request.getSenderAddress());
        order.setSenderProvinceId(request.getSenderProvinceId());
        order.setSenderCityId(request.getSenderCityId());
        order.setSenderCountyId(request.getSenderCountyId());
        order.setReceiverName(request.getReceiverName());
        order.setReceiverPhone(request.getReceiverPhone());
        order.setReceiverAddress(request.getReceiverAddress());
        order.setReceiverProvinceId(request.getReceiverProvinceId());
        order.setReceiverCityId(request.getReceiverCityId());
        order.setReceiverCountyId(request.getReceiverCountyId());
        order.setWeight(request.getWeight());
        order.setVolume(request.getVolume());
        order.setQuantity(request.getQuantity());
        order.setCargoType(request.getCargoType());
        order.setCargoDescription(request.getCargoDescription());
        order.setRemark(request.getRemark());
        order.setStatus(1);
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        order.setIsDeleted(0);
        if (context != null) {
            order.setCreateUser(context.getUserId());
            order.setUpdateUser(context.getUserId());
            order.setCurrentAgencyId(context.getOrgId());
        }

        // 持久化
        int rows = orderMapper.insert(order);
        if (rows <= 0) {
            throw new RuntimeException("订单保存失败");
        }
        log.info("订单创建成功: {}", order.getId());
        return order;
    }
    
    @Override
    public Order getOrderDetail(String orderId) {
        log.info("查询订单详情: {}", orderId);
        if (!StringUtils.hasText(orderId)) {
            return null;
        }
        return orderMapper.selectById(orderId);
    }
    
    @Override
    public IPage<Order> getOrderPage(OrderQueryRequest request) {
        log.info("分页查询订单: {}", request);

        long current = request.getPage() == null ? 1L : request.getPage();
        long size = request.getSize() == null ? 10L : request.getSize();
        Page<Order> page = new Page<>(current, size);

        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("orderNo", request.getOrderNo());
        params.put("customerName", request.getSenderName());
        params.put("status", request.getStatus());
        params.put("startTime", request.getStartTime());
        params.put("endTime", request.getEndTime());
        params.put("memberId", request.getMemberId());
        applyRoleScope(params);

        // 改为调用 selectPage，避免由于本地依赖旧版接口缺少 selectOrderPage 导致的 NoSuchMethodError
        return orderMapper.selectPage(page, params);
    }
    
    @Override
    public boolean updateOrderStatus(UpdateOrderStatusRequest request) {
        log.info("更新订单状态: {}", request);
        if (request == null || !StringUtils.hasText(request.getOrderId()) || request.getNewStatus() == null) {
            return false;
        }
        Order existing = getActiveOrder(request.getOrderId());
        if (existing == null) {
            log.warn("订单不存在或已删除: {}", request.getOrderId());
            return false;
        }

        // 校验状态流转是否合法
        if (!orderStateManager.isValidTransition(existing.getStatus(), request.getNewStatus())) {
            log.warn("订单状态流转非法: {} -> {}", existing.getStatus(), request.getNewStatus());
            // 如果是强制更新或者管理员操作，可能需要旁路逻辑，这里暂严格校验
            return false;
        }

        Order update = new Order();
        update.setStatus(request.getNewStatus());
        update.setExpressNo(request.getExpressNo());
        update.setUpdateTime(LocalDateTime.now());
        RoleContext context = RoleContextHolder.get();
        if (context != null) {
            update.setUpdateUser(context.getUserId());
        }
        UpdateWrapper<Order> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", request.getOrderId());
        wrapper.eq("is_deleted", 0);
        return orderMapper.update(update, wrapper) > 0;
    }
    
    @Override
    public List<Order> getOrdersByMemberId(String memberId) {
        log.info("根据客户ID查询订单: {}", memberId);
        if (!StringUtils.hasText(memberId)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getMemberId, memberId).eq(Order::getIsDeleted, 0);
        return orderMapper.selectList(wrapper);
    }
    
    @Override
    public Order getByOrderNo(String orderNo) {
        log.info("根据订单编号查询: {}", orderNo);
        if (!StringUtils.hasText(orderNo)) {
            return null;
        }
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getOrderNo, orderNo).eq(Order::getIsDeleted, 0);
        return orderMapper.selectOne(wrapper);
    }
    
    @Override
    public boolean cancelOrder(String orderId, String reason) {
        log.info("取消订单: {}, 原因: {}", orderId, reason);
        if (!StringUtils.hasText(orderId)) {
            return false;
        }
        Order existing = getActiveOrder(orderId);
        if (existing == null) {
            return false;
        }
        if (existing.getStatus() != null && existing.getStatus() == 9) {
            return false;
        }
        Order update = new Order();
        update.setStatus(9);
        update.setRemark(reason);
        update.setUpdateTime(LocalDateTime.now());
        RoleContext context = RoleContextHolder.get();
        if (context != null) {
            update.setUpdateUser(context.getUserId());
        }
        UpdateWrapper<Order> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", orderId);
        wrapper.eq("is_deleted", 0);
        return orderMapper.update(update, wrapper) > 0;
    }
    
    @Override
    public boolean deleteOrder(String orderId) {
        log.info("删除订单: {}", orderId);
        if (!StringUtils.hasText(orderId)) {
            return false;
        }
        Order existing = getActiveOrder(orderId);
        if (existing == null) {
            return false;
        }
        Order update = new Order();
        update.setIsDeleted(1);
        update.setUpdateTime(LocalDateTime.now());
        RoleContext context = RoleContextHolder.get();
        if (context != null) {
            update.setUpdateUser(context.getUserId());
        }
        UpdateWrapper<Order> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", orderId);
        wrapper.eq("is_deleted", 0);
        return orderMapper.update(update, wrapper) > 0;
    }
    
    @Override
    public String generateOrderNo() {
        return "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
               String.format("%03d", (int)(Math.random() * 1000));
    }

    @Override
    public IPage<Order> queryOrders(OrderQueryRequest request) {
        log.info("查询订单列表: {}", request);
        applyRoleScope(request);
        return getOrderPage(request);
    }

    @Override
    public boolean validateOrder(CreateOrderRequest request) {
        log.info("验证订单: {}", request);
        return request != null && StringUtils.hasText(request.getSenderName())
            && StringUtils.hasText(request.getSenderPhone())
            && StringUtils.hasText(request.getReceiverName())
            && StringUtils.hasText(request.getReceiverPhone());
    }

    @Override
    public boolean updateOrder(String orderId, Order order) {
        if (!StringUtils.hasText(orderId) || order == null) {
            return false;
        }
        Order existing = getActiveOrder(orderId);
        if (existing == null) {
            return false;
        }
        order.setId(orderId);
        order.setUpdateTime(LocalDateTime.now());
        RoleContext context = RoleContextHolder.get();
        if (context != null) {
            order.setUpdateUser(context.getUserId());
        }
        return orderMapper.updateById(order) > 0;
    }

    private Order getActiveOrder(String orderId) {
        Order order = orderMapper.selectOrderById(orderId);
        if (order == null) {
            return null;
        }
        if (order.getIsDeleted() != null && order.getIsDeleted() == 1) {
            return null;
        }
        return order;
    }

    private void applyRoleScope(OrderQueryRequest request) {
        RoleContext context = RoleContextHolder.get();
        if (context == null) {
            return;
        }
        UserRoleEnum role = UserRoleEnum.getByCode(context.getRoleCode());
        if (role == null) {
            return;
        }
        if (role == UserRoleEnum.BUSINESS_USER) {
            request.setCreateUser(context.getUserId());
        } else if (role == UserRoleEnum.BUSINESS_ADMIN) {
            request.setCurrentAgencyId(context.getOrgId());
        }
    }

    private void applyRoleScope(java.util.Map<String, Object> params) {
        RoleContext context = RoleContextHolder.get();
        if (context == null) {
            return;
        }
        UserRoleEnum role = UserRoleEnum.getByCode(context.getRoleCode());
        if (role == null) {
            return;
        }
        if (role == UserRoleEnum.BUSINESS_USER) {
            params.put("createUser", context.getUserId());
        } else if (role == UserRoleEnum.BUSINESS_ADMIN) {
            params.put("currentAgencyId", context.getOrgId());
        }
    }
}
