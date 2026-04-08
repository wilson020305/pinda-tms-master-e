package com.itheima.pinda.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 订单状态枚举类
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Getter
@AllArgsConstructor
public enum OrderStatusEnum {

    /**
     * 待确认
     */
    PENDING_CONFIRMATION(0, "待确认", "订单已创建，等待客户确认"),

    /**
     * 已确认
     */
    CONFIRMED(1, "已确认", "客户已确认订单，等待发货"),

    /**
     * 发货中
     */
    IN_TRANSIT(2, "发货中", "订单已发货，正在运输途中"),

    /**
     * 已送达
     */
    DELIVERED(3, "已送达", "货物已送达目的地，等待签收"),

    /**
     * 已签收
     */
    SIGNED(4, "已签收", "客户已签收，订单完成"),

    /**
     * 已取消
     */
    CANCELLED(5, "已取消", "订单已被取消"),

    /**
     * 已拒绝
     */
    REJECTED(6, "已拒绝", "订单被客户拒绝"),

    /**
     * 已退回
     */
    RETURNED(7, "已退回", "货物已退回发货地"),

    /**
     * 异常处理中
     */
    EXCEPTION_PROCESSING(8, "异常处理中", "订单出现异常，正在处理"),

    /**
     * 已完成
     */
    COMPLETED(9, "已完成", "订单已完成所有流程");

    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 状态描述
     */
    private final String description;

    /**
     * 根据状态码获取状态枚举
     *
     * @param code 状态码
     * @return 状态枚举
     */
    public static OrderStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (OrderStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 根据状态码获取状态名称
     *
     * @param code 状态码
     * @return 状态名称
     */
    public static String getNameByCode(Integer code) {
        OrderStatusEnum status = getByCode(code);
        return status != null ? status.getName() : "未知状态";
    }

    /**
     * 根据状态码获取状态描述
     *
     * @param code 状态码
     * @return 状态描述
     */
    public static String getDescriptionByCode(Integer code) {
        OrderStatusEnum status = getByCode(code);
        return status != null ? status.getDescription() : "未知状态描述";
    }

    /**
     * 判断是否为终态状态
     *
     * @param code 状态码
     * @return 是否为终态
     */
    public static boolean isFinalStatus(Integer code) {
        return COMPLETED.getCode().equals(code) || 
               CANCELLED.getCode().equals(code) || 
               REJECTED.getCode().equals(code) || 
               RETURNED.getCode().equals(code);
    }

    /**
     * 判断是否可以取消
     *
     * @param code 状态码
     * @return 是否可以取消
     */
    public static boolean canCancel(Integer code) {
        return PENDING_CONFIRMATION.getCode().equals(code) || 
               CONFIRMED.getCode().equals(code);
    }

    /**
     * 判断是否可以修改
     *
     * @param code 状态码
     * @return 是否可以修改
     */
    public static boolean canModify(Integer code) {
        return PENDING_CONFIRMATION.getCode().equals(code) || 
               CONFIRMED.getCode().equals(code);
    }
}
