package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 合作伙伴类型枚举
 */
@Getter
@AllArgsConstructor
public enum PartnerType {

    /** 客户 */
    CUSTOMER("CUSTOMER", "客户"),
    /** 司机 */
    DRIVER("DRIVER", "司机"),
    /** 运营商 */
    OPERATOR("OPERATOR", "运营商"),
    /** 供应商 */
    SUPPLIER("SUPPLIER", "供应商"),
    /** 承运商（历史别名，输入兼容但不再作为新增类型） */
    CARRIER("CARRIER", "承运商");

    /** 数据库存储值 */
    @EnumValue
    private final String code;
    /** 显示名称（默认序列化输出中文名） */
    @JsonValue
    private final String name;

    /** 根据code获取枚举 */
    public static PartnerType getByCode(String code) {
        if (code == null) return null;
        for (PartnerType type : values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        return null;
    }

    /** 根据name获取枚举 */
    public static PartnerType getByName(String name) {
        if (name == null) return null;
        for (PartnerType type : values()) {
            if (type.name.equals(name)) {
                return type;
            }
        }
        return null;
    }

    /**
     * 兼容中英文与历史别名的反序列化入口
     * - 支持：CUSTOMER/DRIVER/OPERATOR/SUPPLIER
     * - 支持：客户/司机/运营商/供应商
     * - 历史别名：CARRIER/承运商 -> OPERATOR
     */
    @JsonCreator
    public static PartnerType of(Object v) {
        if (v == null) return null;
        String s = String.valueOf(v).trim();
        // 1) 按英文code匹配（不区分大小写）
        PartnerType byCode = getByCode(s);
        if (byCode != null) return aliasToCurrent(byCode);
        // 2) 按中文name匹配
        PartnerType byName = getByName(s);
        if (byName != null) return aliasToCurrent(byName);
        // 3) 再尝试大写code
        byCode = getByCode(s.toUpperCase());
        return aliasToCurrent(byCode); // 可能为null
    }

    /** 将历史别名映射到当前枚举（CARRIER -> OPERATOR） */
    private static PartnerType aliasToCurrent(PartnerType t) {
        if (t == null) return null;
        if (t == CARRIER) return OPERATOR;
        return t;
    }
}
