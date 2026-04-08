package com.itheima.pinda.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 跟踪类型枚举
 * 定义订单跟踪的各种类型
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Getter
@AllArgsConstructor
public enum TrackingTypeEnum {

    /**
     * 位置更新
     */
    LOCATION_UPDATE(1, "位置更新", "订单当前位置信息更新"),

    /**
     * 状态变更
     */
    STATUS_CHANGE(2, "状态变更", "订单状态发生变更"),

    /**
     * 异常记录
     */
    EXCEPTION_RECORD(3, "异常记录", "订单出现异常情况"),

    /**
     * 操作记录
     */
    OPERATION_RECORD(4, "操作记录", "订单相关操作记录"),

    /**
     * 签收记录
     */
    SIGNATURE_RECORD(5, "签收记录", "订单签收相关信息");

    /**
     * 类型编码
     */
    private final Integer code;

    /**
     * 类型名称
     */
    private final String name;

    /**
     * 类型描述
     */
    private final String description;

    /**
     * 根据编码获取枚举
     *
     * @param code 类型编码
     * @return 跟踪类型枚举
     */
    public static TrackingTypeEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (TrackingTypeEnum type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }

    /**
     * 根据编码获取名称
     *
     * @param code 类型编码
     * @return 类型名称
     */
    public static String getNameByCode(Integer code) {
        TrackingTypeEnum type = getByCode(code);
        return type != null ? type.getName() : "未知类型";
    }
}
