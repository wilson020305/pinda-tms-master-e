package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApplicationStatus {
    PENDING_REVIEW("PENDING_REVIEW", "待审核"),
    APPROVED("APPROVED", "已通过"),
    REJECTED("REJECTED", "已驳回");

    @EnumValue
    private final String code;
    @JsonValue
    private final String name;

    @JsonCreator
    public static ApplicationStatus of(String value) {
        if (value == null) return null;
        for (ApplicationStatus e : values()) {
            if (e.code.equalsIgnoreCase(value) || e.name.equals(value)) return e;
        }
        switch (value.trim()) {
            case "待审核": return PENDING_REVIEW;
            case "已通过": return APPROVED;
            case "已驳回": return REJECTED;
        }
        return null;
    }
}

