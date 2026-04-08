package com.itheima.pinda.service;

import com.itheima.pinda.enums.OrderStatusEnum;

/**
 * 订单状态管理器接口
 * 用于管理订单状态流转校验
 */
public interface OrderStateManager {

    /**
     * 检查状态流转是否合法
     *
     * @param currentStatus 当前状态
     * @param nextStatus    目标状态
     * @return true: 合法流转; false: 非法流转
     */
    boolean isValidTransition(Integer currentStatus, Integer nextStatus);

    /**
     * 获取指定状态的可流转目标状态列表
     *
     * @param currentStatus 当前状态
     * @return 可流转的目标状态码数组
     */
    Integer[] getNextStates(Integer currentStatus);
}
