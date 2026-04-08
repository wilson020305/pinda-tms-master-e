package com.itheima.pinda.service;

import java.util.List;
import java.util.Map;

/**
 * 权限服务接口
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
public interface IPermissionService {

    /**
     * 验证用户是否有指定权限
     * 
     * @param userId 用户ID
     * @param permissionCode 权限代码
     * @param userRole 用户角色
     * @return 是否有权限
     */
    boolean hasPermission(String userId, String permissionCode, String userRole);

    /**
     * 获取用户权限列表
     * 
     * @param userId 用户ID
     * @return 权限列表
     */
    List<String> getUserPermissions(String userId);

    /**
     * 获取角色权限列表
     * 
     * @param roleCode 角色代码
     * @return 权限列表
     */
    List<String> getRolePermissions(String roleCode);

    /**
     * 检查下单权限
     * 
     * @param userId 用户ID
     * @param userRole 用户角色
     * @return 权限信息
     */
    Map<String, Object> checkOrderPermissions(String userId, String userRole);

    /**
     * 检查订单管理权限
     * 
     * @param userId 用户ID
     * @param userRole 用户角色
     * @return 权限信息
     */
    Map<String, Object> checkOrderManagementPermissions(String userId, String userRole);

    /**
     * 检查用户管理权限
     * 
     * @param userId 用户ID
     * @param userRole 用户角色
     * @return 权限信息
     */
    Map<String, Object> checkUserManagementPermissions(String userId, String userRole);

    /**
     * 获取用户菜单
     * 
     * @param userId 用户ID
     * @param userRole 用户角色
     * @return 菜单列表
     */
    List<Map<String, Object>> getUserMenus(String userId, String userRole);

    /**
     * 获取用户按钮权限
     * 
     * @param userId 用户ID
     * @param pagePath 页面路径
     * @param userRole 用户角色
     * @return 按钮权限列表
     */
    List<String> getUserButtons(String userId, String pagePath, String userRole);

    /**
     * 获取数据权限
     * 
     * @param userId 用户ID
     * @param dataType 数据类型
     * @param userRole 用户角色
     * @return 数据权限
     */
    Map<String, Object> getDataPermissions(String userId, String dataType, String userRole);

    /**
     * 检查是否为管理员
     * 
     * @param userId 用户ID
     * @return 是否为管理员
     */
    boolean isAdmin(String userId);

    /**
     * 检查是否为客户经理
     * 
     * @param userId 用户ID
     * @return 是否为客户经理
     */
    boolean isCustomerManager(String userId);

    /**
     * 检查是否为调度员
     * 
     * @param userId 用户ID
     * @return 是否为调度员
     */
    boolean isDispatcher(String userId);

    /**
     * 检查是否为普通客户
     * 
     * @param userId 用户ID
     * @return 是否为普通客户
     */
    boolean isCustomer(String userId);

    /**
     * 获取权限配置
     * 
     * @return 权限配置
     */
    Map<String, Object> getPermissionConfig();

    /**
     * 刷新权限缓存
     * 
     * @param userId 用户ID，为空则刷新所有
     */
    void refreshPermissionCache(String userId);

    /**
     * 分页查询权限列表
     * 
     * @param current 页码
     * @param size 页大小
     * @param name 权限名称
     * @param code 权限编码
     * @return 分页结果
     */
    Map<String, Object> getPermissionPage(Integer current, Integer size, String name, String code);

    /**
     * 根据用户角色获取默认权限
     * 
     * @param userRole 用户角色
     * @return 默认权限列表
     */
    List<String> getDefaultPermissionsByRole(String userRole);

    /**
     * 验证角色权限
     * 
     * @param roleCode 角色代码
     * @param permissionCode 权限代码
     * @return 是否有权限
     */
    boolean hasRolePermission(String roleCode, String permissionCode);

    /**
     * 获取权限树
     * 
     * @return 权限树结构
     */
    Map<String, Object> getPermissionTree();

    /**
     * 检查资源访问权限
     * 
     * @param userId 用户ID
     * @param resourcePath 资源路径
     * @param method 请求方法
     * @return 是否有权限
     */
    boolean checkResourceAccess(String userId, String resourcePath, String method);

    /**
     * 获取用户可访问的订单范围
     * 
     * @param userId 用户ID
     * @param userRole 用户角色
     * @return 订单范围配置
     */
    Map<String, Object> getOrderAccessScope(String userId, String userRole);

    /**
     * 检查订单操作权限
     * 
     * @param userId 用户ID
     * @param orderId 订单ID
     * @param operation 操作类型
     * @return 是否有权限
     */
    boolean checkOrderOperationPermission(String userId, String orderId, String operation);

    /**
     * 获取功能权限映射
     * 
     * @param userRole 用户角色
     * @return 功能权限映射
     */
    Map<String, Boolean> getFunctionPermissionMap(String userRole);
}
