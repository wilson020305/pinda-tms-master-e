package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 信用等级枚举
 *
 * @author itheima
 * @since 2025-01-14
 */
@Getter
@AllArgsConstructor
public enum CreditLevel {

    /**
     * A级 - 优秀
     */
    A("A", "优秀"),

    /**
     * B级 - 良好
     */
    B("B", "良好"),

    /**
     * C级 - 一般
     */
    C("C", "一般"),

    /**
     * D级 - 较差
     */
    D("D", "较差");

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
    public static CreditLevel getByCode(String code) {
        for (CreditLevel level : values()) {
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
    public static CreditLevel getByName(String name) {
        for (CreditLevel level : values()) {
            if (level.getName().equals(name)) {
                return level;
            }
        }
        return null;
    }
}
