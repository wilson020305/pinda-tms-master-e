package com.itheima.pinda.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TMS系统业务权限枚举
 * 定义系统中的业务权限类型
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Getter
@AllArgsConstructor
public enum BusinessPermissionEnum {
    ORDER_CREATE("order:create", "创建订单", "允许创建新订单"),
    ORDER_UPDATE("order:update", "订单修编", "允许修改订单基础信息"),
    ORDER_ASSIGN("order:assign", "任务指派", "允许指派车辆与司机"),
    ORDER_DISPATCH_CONFIRM("order:dispatch:confirm", "发车确认", "允许确认发车"),
    ORDER_RECEIPT_REGISTER("order:receipt:register", "回单登记", "允许登记回单"),
    ORDER_FREIGHT_INPUT("order:freight:input", "运输费用录入", "允许录入与核对费用"),
    ORDER_VIEW("order:view", "查看订单", "允许查看订单信息"),
    CUSTOMER_CREATE("customer:create", "客户创建", "允许创建客户档案"),
    CUSTOMER_UPDATE("customer:update", "客户更新", "允许更新客户档案"),
    CUSTOMER_REVIEW_SUBMIT("customer:review:submit", "客户审核提交", "允许提交客户审核"),
    CUSTOMER_REVIEW_APPROVE("customer:review:approve", "客户审核终审", "允许审核生效客户档案"),
    PRICING_RATE_MANAGE("pricing:rate:manage", "运价费率维护", "允许维护运价费率"),
    PRICING_CARGO_TEMPLATE_MANAGE("pricing:cargo:template:manage", "货物分类模板维护", "允许维护货物模板"),
    TRANSPORT_DISPATCH("transport:dispatch:view", "调度管理", "允许调度与资源配置"),
    TRANSPORT_EXCEPTION_HANDLE("transport:exception:handle", "异常处理", "允许仲裁运输异常"),
    REPORT_VIEW("report:view", "报表查看", "允许查看报表"),
    REPORT_EXPORT("report:export", "报表导出", "允许导出报表"),
    SYSTEM_USER_MANAGE("system:user:manage", "用户管理", "允许管理用户"),
    SYSTEM_ROLE_MANAGE("system:role:manage", "角色管理", "允许管理角色"),
    SYSTEM_PERMISSION_MANAGE("system:permission:manage", "权限管理", "允许管理权限"),
    SYSTEM_DICT_MANAGE("system:dict:manage", "字典维护", "允许维护数据字典"),
    SYSTEM_PARAM_MANAGE("system:param:manage", "参数维护", "允许维护系统参数"),
    SYSTEM_LOG_VIEW("system:log:view", "日志审计", "允许查看操作日志"),
    SYSTEM_DATA_FIX("system:data:fix", "数据维护", "允许订正历史数据");
    
    /**
     * 权限代码
     */
    private final String code;
    
    /**
     * 权限名称
     */
    private final String name;
    
    /**
     * 权限描述
     */
    private final String description;
    
    /**
     * 根据权限代码获取权限枚举
     * 
     * @param code 权限代码
     * @return 权限枚举，如果不存在返回null
     */
    public static BusinessPermissionEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (BusinessPermissionEnum permission : values()) {
            if (permission.getCode().equals(code)) {
                return permission;
            }
        }
        return null;
    }
    
    /**
     * 判断是否为订单管理权限
     * 
     * @return 是否为订单管理权限
     */
    public boolean isOrderPermission() {
        return this.code.startsWith("order:");
    }

    public boolean isSystemPermission() {
        return this.code.startsWith("system:");
    }

    public boolean isReportPermission() {
        return this.code.startsWith("report:");
    }
}
