package com.itheima.pinda.service.impl;

import com.itheima.pinda.enums.OrderStatusEnum;
import com.itheima.pinda.service.OrderStateManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 订单状态管理器实现类
 */
@Slf4j
@Service
public class OrderStateManagerImpl implements OrderStateManager {

    // 存储状态流转规则：key=当前状态, value=允许的目标状态集合
    private final Map<Integer, Set<Integer>> transitionMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // 初始化状态流转规则
        
        // 0. 待确认 -> 已确认, 已取消
        addTransition(OrderStatusEnum.PENDING_CONFIRMATION, OrderStatusEnum.CONFIRMED);
        addTransition(OrderStatusEnum.PENDING_CONFIRMATION, OrderStatusEnum.CANCELLED);

        // 1. 已确认 -> 发货中, 已取消
        addTransition(OrderStatusEnum.CONFIRMED, OrderStatusEnum.IN_TRANSIT);
        addTransition(OrderStatusEnum.CONFIRMED, OrderStatusEnum.CANCELLED);

        // 2. 发货中 -> 已送达, 异常处理中
        addTransition(OrderStatusEnum.IN_TRANSIT, OrderStatusEnum.DELIVERED);
        addTransition(OrderStatusEnum.IN_TRANSIT, OrderStatusEnum.EXCEPTION_PROCESSING);

        // 3. 已送达 -> 已签收, 已拒绝, 已退回
        addTransition(OrderStatusEnum.DELIVERED, OrderStatusEnum.SIGNED);
        addTransition(OrderStatusEnum.DELIVERED, OrderStatusEnum.REJECTED);
        addTransition(OrderStatusEnum.DELIVERED, OrderStatusEnum.RETURNED);

        // 4. 已签收 -> 已完成
        addTransition(OrderStatusEnum.SIGNED, OrderStatusEnum.COMPLETED);

        // 5. 已取消 (终态)

        // 6. 已拒绝 -> 已退回
        addTransition(OrderStatusEnum.REJECTED, OrderStatusEnum.RETURNED);

        // 7. 已退回 (终态)

        // 8. 异常处理中 -> 发货中, 已取消, 已退回
        addTransition(OrderStatusEnum.EXCEPTION_PROCESSING, OrderStatusEnum.IN_TRANSIT);
        addTransition(OrderStatusEnum.EXCEPTION_PROCESSING, OrderStatusEnum.CANCELLED);
        addTransition(OrderStatusEnum.EXCEPTION_PROCESSING, OrderStatusEnum.RETURNED);

        // 9. 已完成 (终态)
        
        log.info("订单状态机规则初始化完成");
    }

    private void addTransition(OrderStatusEnum from, OrderStatusEnum to) {
        transitionMap.computeIfAbsent(from.getCode(), k -> new HashSet<>()).add(to.getCode());
    }

    @Override
    public boolean isValidTransition(Integer currentStatus, Integer nextStatus) {
        if (currentStatus == null || nextStatus == null) {
            return false;
        }
        // 如果状态相同，视为无效流转（或视业务需求而定，这里暂定不允许）
        if (currentStatus.equals(nextStatus)) {
            return false;
        }
        
        Set<Integer> validNextStates = transitionMap.get(currentStatus);
        if (validNextStates == null) {
            // 当前状态没有后续状态（可能是终态）
            return false;
        }
        
        return validNextStates.contains(nextStatus);
    }

    @Override
    public Integer[] getNextStates(Integer currentStatus) {
        if (currentStatus == null) {
            return new Integer[0];
        }
        Set<Integer> states = transitionMap.get(currentStatus);
        if (states == null) {
            return new Integer[0];
        }
        return states.toArray(new Integer[0]);
    }
}
