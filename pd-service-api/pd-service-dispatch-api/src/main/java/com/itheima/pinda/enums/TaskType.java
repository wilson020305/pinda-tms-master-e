package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 调度任务类型枚举
 *
 * @author itheima
 * @since 2025-01-14
 */
@Getter
@AllArgsConstructor
public enum TaskType {

    /**
     * 日常调度
     */
    DAILY("DAILY", "日常调度"),

    /**
     * 紧急调度
     */
    EMERGENCY("EMERGENCY", "紧急调度"),

    /**
     * 重新调度
     */
    RESCHEDULING("RESCHEDULING", "重新调度");

    /**
     * 数据库存储值
     */
    @EnumValue
    private final String code;

    /**
     * 显示名称
     */
    @JsonValue
    private final String name;

    /**
     * 根据code获取枚举
     *
     * @param code 编码
     * @return 枚举值
     */
    public static TaskType getByCode(String code) {
        for (TaskType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }

    /**
     * 根据name获取枚举
     *
     * @param name 名称
     * @return 枚举值
     */
    public static TaskType getByName(String name) {
        for (TaskType type : values()) {
            if (type.getName().equals(name)) {
                return type;
            }
        }
        return null;
    }
}
