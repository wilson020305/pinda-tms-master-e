package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 调度任务状态枚举
 *
 * @author itheima
 * @since 2025-01-14
 */
@Getter
@AllArgsConstructor
public enum TaskStatus {

    /**
     * 待处理
     */
    PENDING("PENDING", "待处理"),

    /**
     * 处理中
     */
    PROCESSING("PROCESSING", "处理中"),

    /**
     * 已完成
     */
    COMPLETED("COMPLETED", "已完成"),

    /**
     * 失败
     */
    FAILED("FAILED", "失败"),

    /**
     * 已取消
     */
    CANCELLED("CANCELLED", "已取消");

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
    public static TaskStatus getByCode(String code) {
        for (TaskStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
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
    public static TaskStatus getByName(String name) {
        for (TaskStatus status : values()) {
            if (status.getName().equals(name)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 检查是否为终态
     */
    public boolean isFinalState() {
        return this == COMPLETED || this == FAILED || this == CANCELLED;
    }

    /**
     * 检查是否可以取消
     */
    public boolean canCancel() {
        return this == PENDING || this == PROCESSING;
    }

    /**
     * 检查是否可以重新执行
     */
    public boolean canRetry() {
        return this == FAILED || this == CANCELLED;
    }
}
