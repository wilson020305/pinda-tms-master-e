package com.itheima.pinda.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 权限类型枚举
 * @author pinda
 * @since 2025-08-12
 */
@Getter
@AllArgsConstructor
public enum PermissionTypeEnum {

    MENU(1, "菜单", "菜单权限"),
    BUTTON(2, "按钮", "按钮权限"),
    API(3, "接口", "API接口权限");

    /**
     * 类型值
     */
    private final Integer value;

    /**
     * 类型名称
     */
    private final String name;

    /**
     * 类型描述
     */
    private final String description;

    /**
     * 根据值获取权限类型枚举
     */
    public static PermissionTypeEnum getByValue(Integer value) {
        for (PermissionTypeEnum type : values()) {
            if (type.getValue().equals(value)) {
                return type;
            }
        }
        return null;
    }
}
