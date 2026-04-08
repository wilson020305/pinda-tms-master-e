package com.itheima.pinda.enums;


/**
 * 订单状态枚举
 * @author pinda
 * @since 2025-08-12
 */
public enum OrderStatusEnum {

    PENDING(0, "待确认", "订单已创建，等待确认"),
    CONFIRMED(1, "已确认", "订单已确认，等待发货"),
    SHIPPING(2, "发货中", "订单已发货，正在运输"),
    DELIVERED(3, "已送达", "订单已送达，等待签收"),
    SIGNED(4, "已签收", "订单已完成签收"),
    CANCELLED(5, "已取消", "订单已取消"),
    REJECTED(6, "已拒绝", "订单被拒绝"),
    RETURNED(7, "已退回", "订单已退回");

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 状态描述
     */
    private final String description;

    OrderStatusEnum(Integer value, String name, String description) {
        this.value = value;
        this.name = name;
        this.description = description;
    }

    public Integer getValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据值获取订单状态枚举
     */
    public static OrderStatusEnum getByValue(Integer value) {
        for (OrderStatusEnum status : values()) {
            if (status.getValue().equals(value)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为终态状态
     */
    public boolean isFinalStatus() {
        return this == SIGNED || this == CANCELLED || this == REJECTED || this == RETURNED;
    }

    /**
     * 判断是否可以发货
     */
    public boolean canShip() {
        return this == CONFIRMED;
    }

    /**
     * 判断是否可以签收
     */
    public boolean canSign() {
        return this == DELIVERED;
    }
}
