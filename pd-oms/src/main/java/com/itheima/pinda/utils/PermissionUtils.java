package com.itheima.pinda.utils;

import com.itheima.pinda.enums.BusinessPermissionEnum;
import com.itheima.pinda.enums.UserRoleEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 权限验证工具类
 * 提供权限验证的工具方法
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Slf4j
@Component
public class PermissionUtils {

    /**
     * 检查角色是否拥有指定权限
     * 
     * @param roleCode 角色代码
     * @param permissionCode 权限代码
     * @return 是否拥有权限
     */
    public static boolean hasPermission(String roleCode, String permissionCode) {
        if (roleCode == null || permissionCode == null) {
            return false;
        }

        UserRoleEnum role = UserRoleEnum.getByCode(roleCode);
        if (role == null) {
            log.warn("未知的角色代码：{}", roleCode);
            return false;
        }

        // 管理员拥有所有权限
        if (role.isSuperAdmin()) {
            return true;
        }

        switch (role) {
            case BUSINESS_USER:
                return hasBusinessUserPermission(permissionCode);
            case BUSINESS_ADMIN:
                return hasBusinessAdminPermission(permissionCode);
            default:
                return false;
        }
    }

    /**
     * 检查普通客户权限
     * 
     * @param permissionCode 权限代码
     * @return 是否拥有权限
     */
    private static boolean hasBusinessUserPermission(String permissionCode) {
        if (permissionCode == null) {
            return false;
        }
        return permissionCode.equals(BusinessPermissionEnum.ORDER_CREATE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_UPDATE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_ASSIGN.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_DISPATCH_CONFIRM.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_RECEIPT_REGISTER.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_FREIGHT_INPUT.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_VIEW.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.CUSTOMER_CREATE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.CUSTOMER_UPDATE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.CUSTOMER_REVIEW_SUBMIT.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.TRANSPORT_DISPATCH.getCode());
    }

    /**
     * 检查客户经理权限
     * 
     * @param permissionCode 权限代码
     * @return 是否拥有权限
     */
    private static boolean hasBusinessAdminPermission(String permissionCode) {
        if (permissionCode == null) {
            return false;
        }
        return permissionCode.equals(BusinessPermissionEnum.ORDER_ASSIGN.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_DISPATCH_CONFIRM.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_RECEIPT_REGISTER.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_FREIGHT_INPUT.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.ORDER_VIEW.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.CUSTOMER_REVIEW_APPROVE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.PRICING_RATE_MANAGE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.PRICING_CARGO_TEMPLATE_MANAGE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.TRANSPORT_DISPATCH.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.TRANSPORT_EXCEPTION_HANDLE.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.REPORT_VIEW.getCode()) ||
               permissionCode.equals(BusinessPermissionEnum.REPORT_EXPORT.getCode());
    }

    /**
     * 检查用户是否拥有指定权限列表中的任意一个
     * 
     * @param roleCode 角色代码
     * @param permissionCodes 权限代码列表
     * @return 是否拥有权限
     */
    public static boolean hasAnyPermission(String roleCode, List<String> permissionCodes) {
        if (roleCode == null || permissionCodes == null || permissionCodes.isEmpty()) {
            return false;
        }

        for (String permissionCode : permissionCodes) {
            if (hasPermission(roleCode, permissionCode)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 检查用户是否拥有指定权限列表中的所有权限
     * 
     * @param roleCode 角色代码
     * @param permissionCodes 权限代码列表
     * @return 是否拥有所有权限
     */
    public static boolean hasAllPermissions(String roleCode, List<String> permissionCodes) {
        if (roleCode == null || permissionCodes == null || permissionCodes.isEmpty()) {
            return false;
        }

        for (String permissionCode : permissionCodes) {
            if (!hasPermission(roleCode, permissionCode)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 检查角色是否可以执行订单状态变更
     * 
     * @param roleCode 角色代码
     * @param oldStatus 原状态
     * @param newStatus 新状态
     * @return 是否可以执行状态变更
     */
    public static boolean canChangeOrderStatus(String roleCode, Integer oldStatus, Integer newStatus) {
        if (roleCode == null || oldStatus == null || newStatus == null) {
            return false;
        }

        UserRoleEnum role = UserRoleEnum.getByCode(roleCode);
        if (role == null) {
            return false;
        }

        // 系统管理员可以执行所有状态变更
        if (role.isSuperAdmin()) {
            return true;
        }
        if (role == UserRoleEnum.BUSINESS_ADMIN) {
            return true;
        }
        if (role == UserRoleEnum.BUSINESS_USER) {
            return true;
        }
        return false;
    }

    /**
     * 获取角色的权限描述
     * 
     * @param roleCode 角色代码
     * @return 权限描述
     */
    public static String getRolePermissionDescription(String roleCode) {
        if (roleCode == null) {
            return "未知角色";
        }

        UserRoleEnum role = UserRoleEnum.getByCode(roleCode);
        if (role == null) {
            return "未知角色";
        }

        return role.getDescription();
    }
}
