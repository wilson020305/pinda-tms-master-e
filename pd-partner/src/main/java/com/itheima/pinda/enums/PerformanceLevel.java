package com.itheima.pinda.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PerformanceLevel {
    EXCELLENT("EXCELLENT", "优秀"),
    GOOD("GOOD", "良好"),
    AVERAGE("AVERAGE", "一般"),
    POOR("POOR", "较差");

    @EnumValue
    private final String code;
    @JsonValue
    private final String name;

    @JsonCreator
    public static PerformanceLevel of(String value) {
        if (value == null) return null;
        for (PerformanceLevel e : values()) {
            if (e.code.equalsIgnoreCase(value) || e.name.equals(value)) return e;
        }
        switch (value.trim()) {
            case "优秀": return EXCELLENT;
            case "良好": return GOOD;
            case "一般": return AVERAGE;
            case "较差": return POOR;
        }
        return null;
    }
}

