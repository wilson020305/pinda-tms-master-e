package com.itheima.pinda.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户角色枚举
 * @author pinda
 * @since 2025-08-12
 */
@Getter
@AllArgsConstructor
public enum UserRoleEnum {

    CUSTOMER("CUSTOMER", "客户", "普通客户，可以下单和查看自己的订单"),
    CUSTOMER_MANAGER("CUSTOMER_MANAGER", "客户经理", "客户经理，可以下单、查看订单、修改订单状态"),
    DISPATCHER("DISPATCHER", "调度员", "调度员，可以管理订单、分配资源"),
    ADMIN("ADMIN", "管理员", "系统管理员，拥有所有权限");

    /**
     * 角色编码
     */
    private final String code;

    /**
     * 角色名称
     */
    private final String name;

    /**
     * 角色描述
     */
    private final String description;

    /**
     * 根据编码获取角色枚举
     */
    public static UserRoleEnum getByCode(String code) {
        for (UserRoleEnum role : values()) {
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        return null;
    }
}
