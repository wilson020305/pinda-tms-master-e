package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AgreementType {
    SERVICE("SERVICE", "服务"),
    TRANSPORT("TRANSPORT", "运输"),
    SUPPLY("SUPPLY", "供应");

    @EnumValue
    private final String code;
    @JsonValue
    private final String name;

    @JsonCreator
    public static AgreementType of(String value) {
        if (value == null) return null;
        for (AgreementType e : values()) {
            if (e.code.equalsIgnoreCase(value) || e.name.equals(value)) {
                return e;
            }
        }
        String v = value.trim();
        if ("服务".equals(v)) return SERVICE;
        if ("运输".equals(v)) return TRANSPORT;
        if ("供应".equals(v)) return SUPPLY;
        return null;
    }
}

