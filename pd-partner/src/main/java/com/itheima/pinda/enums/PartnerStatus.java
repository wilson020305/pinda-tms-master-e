package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 合作伙伴状态枚举
 *
 * @author itheima
 * @since 2025-01-14
 */
@Getter
@AllArgsConstructor
public enum PartnerStatus {

    /**
     * 待审核
     */
    PENDING("PENDING", "待审核"),

    /**
     * 正常
     */
    ACTIVE("ACTIVE", "正常"),

    /**
     * 暂停
     */
    SUSPENDED("SUSPENDED", "暂停"),

    /**
     * 黑名单
     */
    BLACKLIST("BLACKLIST", "黑名单"),

    /**
     * 已注销
     */
    CANCELLED("CANCELLED", "已注销");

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
    public static PartnerStatus getByCode(String code) {
        for (PartnerStatus status : values()) {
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
    public static PartnerStatus getByName(String name) {
        for (PartnerStatus status : values()) {
            if (status.getName().equals(name)) {
                return status;
            }
        }
        return null;
    }
}
