package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 优先级枚举
 *
 * @author itheima
 * @since 2025-01-14
 */
@Getter
@AllArgsConstructor
public enum PriorityLevel {

    /**
     * 低优先级
     */
    LOW("LOW", "低优先级"),

    /**
     * 中等优先级
     */
    MEDIUM("MEDIUM", "中等优先级"),

    /**
     * 高优先级
     */
    HIGH("HIGH", "高优先级"),

    /**
     * 紧急
     */
    URGENT("URGENT", "紧急");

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
    public static PriorityLevel getByCode(String code) {
        for (PriorityLevel level : values()) {
            if (level.getCode().equals(code)) {
                return level;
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
    public static PriorityLevel getByName(String name) {
        for (PriorityLevel level : values()) {
            if (level.getName().equals(name)) {
                return level;
            }
        }
        return null;
    }

    /**
     * 获取优先级数值（用于排序）
     */
    public int getPriorityValue() {
        switch (this) {
            case URGENT:
                return 4;
            case HIGH:
                return 3;
            case MEDIUM:
                return 2;
            case LOW:
                return 1;
            default:
                return 0;
        }
    }
}
