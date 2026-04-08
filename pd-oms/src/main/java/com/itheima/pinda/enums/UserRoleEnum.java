package com.itheima.pinda.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TMS系统用户角色枚举
 * 定义系统中的业务角色类型
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Getter
@AllArgsConstructor
public enum UserRoleEnum {
    BUSINESS_USER("business_user", "普通业务用户", "订单录入、基础修编、任务指派与费用录入"),
    BUSINESS_ADMIN("business_admin", "业务管理员", "客户终审、运价维护、异常仲裁与报表分析"),
    SYSTEM_ADMIN("system_admin", "系统管理员", "账号与权限配置、系统运维与审计"),
    CUSTOMER_USER("customer_user", "普通用户", "在线下单、状态查询、货物轨迹跟踪");
    
    /**
     * 角色代码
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
     * 根据角色代码获取角色枚举
     * 
     * @param code 角色代码
     * @return 角色枚举，如果不存在返回null
     */
    public static UserRoleEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (UserRoleEnum role : values()) {
            if (role.getCode().equalsIgnoreCase(code)) {
                return role;
            }
        }
        return null;
    }
    
    /**
     * 判断是否为客户角色（普通客户或客户经理）
     * 
     * @return 是否为客户角色
     */
    public boolean isManagementRole() {
        return this == BUSINESS_ADMIN || this == SYSTEM_ADMIN;
    }

    public boolean isSuperAdmin() {
        return this == SYSTEM_ADMIN;
    }
}
