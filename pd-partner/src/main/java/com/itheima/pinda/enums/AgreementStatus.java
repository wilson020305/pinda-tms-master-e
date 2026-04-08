package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AgreementStatus {
    DRAFT("DRAFT", "草稿"),
    PENDING_SIGN("PENDING_SIGN", "待签署"),
    SIGNED("SIGNED", "已签署"),
    EXPIRED("EXPIRED", "已到期"),
    TERMINATED("TERMINATED", "已终止");

    @EnumValue
    private final String code;
    @JsonValue
    private final String name;

    @JsonCreator
    public static AgreementStatus of(String value) {
        if (value == null) return null;
        for (AgreementStatus e : values()) {
            if (e.code.equalsIgnoreCase(value) || e.name.equals(value)) {
                return e;
            }
        }
        // 兼容中文简写或意外大小写
        String v = value.trim();
        if ("草稿".equals(v)) return DRAFT;
        if ("待签署".equals(v)) return PENDING_SIGN;
        if ("已签署".equals(v)) return SIGNED;
        if ("已到期".equals(v)) return EXPIRED;
        if ("已终止".equals(v)) return TERMINATED;
        return null;
    }
}

