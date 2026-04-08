// utils/permission.js

/**
 * 小程序权限验证工具类
 * 处理页面级别的权限控制和功能权限验证
 */

// 角色定义
const ROLES = {
  CUSTOMER: 'CUSTOMER',                    // 客户
  CUSTOMER_MANAGER: 'CUSTOMER_MANAGER',    // 客户经理
  ADMIN: 'ADMIN',                          // 管理员
  DISPATCHER: 'DISPATCHER'                 // 调度员
};

// 功能权限定义
const PERMISSIONS = {
  // 订单相关权限
  CREATE_ORDER: 'create_order',
  VIEW_ORDER: 'view_order',
  VIEW_OWN_ORDER: 'view_own_order',
  EDIT_ORDER: 'edit_order',
  EDIT_OWN_ORDER: 'edit_own_order',
  CANCEL_ORDER: 'cancel_order',
  CANCEL_OWN_ORDER: 'cancel_own_order',
  UPDATE_ORDER_STATUS: 'update_order_status',
  VIEW_ALL_ORDERS: 'view_all_orders',
  ASSIGN_ORDER: 'assign_order',
  CONFIRM_ORDER: 'confirm_order',

  // 物流相关权限
  VIEW_TRACKING: 'view_tracking',
  UPDATE_TRACKING: 'update_tracking',
  MANAGE_LOGISTICS: 'manage_logistics',
  INPUT_EXPRESS_INFO: 'input_express_info',
  UPDATE_DELIVERY_STATUS: 'update_delivery_status',

  // 客户相关权限
  VIEW_CUSTOMER: 'view_customer',
  VIEW_OWN_CUSTOMER: 'view_own_customer',
  MANAGE_CUSTOMER: 'manage_customer',
  CREATE_CUSTOMER: 'create_customer',
  EDIT_CUSTOMER: 'edit_customer',

  // 地址管理权限
  MANAGE_ADDRESS: 'manage_address',
  VIEW_ADDRESS: 'view_address',

  // 价格计算权限
  CALCULATE_PRICE: 'calculate_price',
  VIEW_PRICE_DETAIL: 'view_price_detail',

  // 统计报表权限
  VIEW_STATISTICS: 'view_statistics',
  VIEW_OWN_STATISTICS: 'view_own_statistics',
  VIEW_REPORTS: 'view_reports',
  EXPORT_DATA: 'export_data',

  // 系统管理权限
  MANAGE_USERS: 'manage_users',
  MANAGE_SETTINGS: 'manage_settings',
  VIEW_LOGS: 'view_logs',
  MANAGE_ROLES: 'manage_roles',

  // 小程序特有权限
  USE_MINIPROGRAM: 'use_miniprogram',
  ACCESS_API_TEST: 'access_api_test',
  VIEW_DEBUG_INFO: 'view_debug_info'
};

// 角色权限映射
const ROLE_PERMISSIONS = {};

// 客户权限
ROLE_PERMISSIONS[ROLES.CUSTOMER] = [
  // 基础小程序使用权限
  PERMISSIONS.USE_MINIPROGRAM,

  // 订单相关权限（仅限自己的订单）
  PERMISSIONS.CREATE_ORDER,
  PERMISSIONS.VIEW_OWN_ORDER,
  PERMISSIONS.EDIT_OWN_ORDER,
  PERMISSIONS.CANCEL_OWN_ORDER,
  PERMISSIONS.CONFIRM_ORDER,

  // 物流跟踪权限
  PERMISSIONS.VIEW_TRACKING,

  // 地址管理权限
  PERMISSIONS.MANAGE_ADDRESS,
  PERMISSIONS.VIEW_ADDRESS,

  // 价格计算权限
  PERMISSIONS.CALCULATE_PRICE,
  PERMISSIONS.VIEW_PRICE_DETAIL,

  // 个人统计权限
  PERMISSIONS.VIEW_OWN_STATISTICS
];

// 客户经理权限
ROLE_PERMISSIONS[ROLES.CUSTOMER_MANAGER] = [
  // 继承客户的所有权限
  ...ROLE_PERMISSIONS[ROLES.CUSTOMER],

    // 额外的订单管理权限
    PERMISSIONS.VIEW_ORDER,
    PERMISSIONS.EDIT_ORDER,
    PERMISSIONS.CANCEL_ORDER,
    PERMISSIONS.UPDATE_ORDER_STATUS,
    PERMISSIONS.VIEW_ALL_ORDERS,
    PERMISSIONS.ASSIGN_ORDER,

    // 物流管理权限
    PERMISSIONS.UPDATE_TRACKING,
    PERMISSIONS.INPUT_EXPRESS_INFO,
    PERMISSIONS.UPDATE_DELIVERY_STATUS,

    // 客户管理权限
    PERMISSIONS.VIEW_CUSTOMER,
    PERMISSIONS.VIEW_OWN_CUSTOMER,
    PERMISSIONS.MANAGE_CUSTOMER,
    PERMISSIONS.CREATE_CUSTOMER,
    PERMISSIONS.EDIT_CUSTOMER,

    // 统计报表权限
    PERMISSIONS.VIEW_STATISTICS,
    PERMISSIONS.VIEW_REPORTS
];

// 管理员权限
ROLE_PERMISSIONS[ROLES.ADMIN] = [
  // 管理员拥有所有权限
  ...Object.values(PERMISSIONS)
];

// 调度员权限
ROLE_PERMISSIONS[ROLES.DISPATCHER] = [
    // 基础权限
    PERMISSIONS.USE_MINIPROGRAM,

    // 订单查看和状态管理权限
    PERMISSIONS.VIEW_ORDER,
    PERMISSIONS.VIEW_ALL_ORDERS,
    PERMISSIONS.UPDATE_ORDER_STATUS,
    PERMISSIONS.ASSIGN_ORDER,

    // 物流管理权限
    PERMISSIONS.VIEW_TRACKING,
    PERMISSIONS.UPDATE_TRACKING,
    PERMISSIONS.MANAGE_LOGISTICS,
    PERMISSIONS.INPUT_EXPRESS_INFO,
    PERMISSIONS.UPDATE_DELIVERY_STATUS,

    // 统计报表权限
    PERMISSIONS.VIEW_STATISTICS,
    PERMISSIONS.VIEW_REPORTS,

    // 调试权限
    PERMISSIONS.VIEW_DEBUG_INFO
];

class Permission {
  constructor() {
    this.app = getApp();
    // 权限缓存，提高性能
    this.permissionCache = new Map();
    this.cacheExpireTime = 5 * 60 * 1000; // 5分钟缓存
  }

  /**
   * 获取当前用户信息
   */
  getCurrentUser() {
    // 优先从全局数据获取，如果没有则从本地存储获取
    let userInfo = this.app.globalData.userInfo;
    if (!userInfo || Object.keys(userInfo).length === 0) {
      try {
        userInfo = wx.getStorageSync('userInfo') || {};
        this.app.globalData.userInfo = userInfo;
      } catch (error) {
        console.error('获取用户信息失败:', error);
        userInfo = {};
      }
    }
    return userInfo;
  }

  /**
   * 获取当前用户角色
   */
  getCurrentUserRole() {
    // 优先从全局数据获取
    let userRole = this.app.globalData.userRole;
    if (!userRole) {
      try {
        userRole = wx.getStorageSync('userRole') || ROLES.CUSTOMER;
        this.app.globalData.userRole = userRole;
      } catch (error) {
        console.error('获取用户角色失败:', error);
        userRole = ROLES.CUSTOMER;
      }
    }
    return userRole;
  }

  /**
   * 清除权限缓存
   */
  clearPermissionCache() {
    this.permissionCache.clear();
  }

  /**
   * 获取缓存的权限结果
   * @param {string} key 缓存键
   * @returns {boolean|null} 缓存的权限结果，null表示无缓存
   */
  getCachedPermission(key) {
    const cached = this.permissionCache.get(key);
    if (cached && Date.now() - cached.timestamp < this.cacheExpireTime) {
      return cached.result;
    }
    return null;
  }

  /**
   * 设置权限缓存
   * @param {string} key 缓存键
   * @param {boolean} result 权限结果
   */
  setCachedPermission(key, result) {
    this.permissionCache.set(key, {
      result: result,
      timestamp: Date.now()
    });
  }

  /**
   * 检查用户是否有指定权限
   * @param {string} permission 权限标识
   * @param {string} userRole 用户角色（可选，默认使用当前用户角色）
   * @returns {boolean} 是否有权限
   */
  hasPermission(permission, userRole = null) {
    // 检查登录状态
    if (!this.isUserLoggedIn()) {
      return false;
    }

    const role = userRole || this.getCurrentUserRole();
    const cacheKey = `${role}_${permission}`;

    // 尝试从缓存获取结果
    const cachedResult = this.getCachedPermission(cacheKey);
    if (cachedResult !== null) {
      return cachedResult;
    }

    // 计算权限结果
    let hasPermission = false;

    // 管理员拥有所有权限
    if (role === ROLES.ADMIN) {
      hasPermission = true;
    } else {
      const rolePermissions = ROLE_PERMISSIONS[role] || [];
      hasPermission = rolePermissions.includes(permission);
    }

    // 缓存结果
    this.setCachedPermission(cacheKey, hasPermission);

    return hasPermission;
  }

  /**
   * 检查用户是否已登录
   * @returns {boolean} 是否已登录
   */
  isUserLoggedIn() {
    // 检查全局登录状态
    if (!this.app.globalData.isLogin) {
      // 尝试从本地存储恢复登录状态
      try {
        const token = wx.getStorageSync('token');
        const userInfo = wx.getStorageSync('userInfo');
        if (token && userInfo) {
          this.app.globalData.isLogin = true;
          this.app.globalData.token = token;
          this.app.globalData.userInfo = userInfo;
          return true;
        }
      } catch (error) {
        console.error('恢复登录状态失败:', error);
      }
      return false;
    }
    return true;
  }

  /**
   * 检查用户是否有权限访问特定功能（兼容旧版本）
   * @param {string|Array} requiredRoles 所需角色
   * @returns {boolean} 是否有权限
   */
  hasRolePermission(requiredRoles) {
    if (!this.app.globalData.isLogin) {
      return false;
    }

    const userRole = this.getCurrentUserRole();

    // 管理员拥有所有权限
    if (userRole === 'ADMIN') {
      return true;
    }

    // 如果没有指定角色要求，则所有已登录用户都可以访问
    if (!requiredRoles || (Array.isArray(requiredRoles) && requiredRoles.length === 0)) {
      return true;
    }

    // 将单个角色转换为数组
    const roles = Array.isArray(requiredRoles) ? requiredRoles : [requiredRoles];

    // 客户经理拥有客户相关权限
    if (userRole === 'CUSTOMER_MANAGER') {
      return roles.includes('CUSTOMER') || roles.includes('CUSTOMER_MANAGER');
    }

    // 普通客户只能访问自己的功能
    if (userRole === 'CUSTOMER') {
      return roles.includes('CUSTOMER');
    }

    // 调度员只能访问调度相关功能
    if (userRole === 'DISPATCHER') {
      return roles.includes('DISPATCHER');
    }

    return false;
  }

  /**
   * 检查用户是否有多个权限中的任意一个
   * @param {string[]} permissions 权限列表
   * @param {string} userRole 用户角色（可选）
   * @returns {boolean} 是否有任意一个权限
   */
  hasAnyPermission(permissions, userRole = null) {
    return permissions.some(permission => this.hasPermission(permission, userRole));
  }

  /**
   * 检查用户是否有所有指定权限
   * @param {string[]} permissions 权限列表
   * @param {string} userRole 用户角色（可选）
   * @returns {boolean} 是否有所有权限
   */
  hasAllPermissions(permissions, userRole = null) {
    return permissions.every(permission => this.hasPermission(permission, userRole));
  }

  /**
   * 验证功能访问权限
   * @param {string} feature 功能标识
   * @returns {boolean} 是否可以访问
   */
  validateFeatureAccess(feature) {
    const permissionMap = {
      'create_order': PERMISSIONS.CREATE_ORDER,
      'view_order': PERMISSIONS.VIEW_ORDER,
      'edit_order': PERMISSIONS.EDIT_ORDER,
      'cancel_order': PERMISSIONS.CANCEL_ORDER,
      'update_order_status': PERMISSIONS.UPDATE_ORDER_STATUS,
      'view_all_orders': PERMISSIONS.VIEW_ALL_ORDERS,
      'view_tracking': PERMISSIONS.VIEW_TRACKING,
      'update_tracking': PERMISSIONS.UPDATE_TRACKING,
      'manage_logistics': PERMISSIONS.MANAGE_LOGISTICS,
      'view_customer': PERMISSIONS.VIEW_CUSTOMER,
      'manage_customer': PERMISSIONS.MANAGE_CUSTOMER,
      'view_statistics': PERMISSIONS.VIEW_STATISTICS,
      'view_reports': PERMISSIONS.VIEW_REPORTS,
      'export_data': PERMISSIONS.EXPORT_DATA,
      'manage_users': PERMISSIONS.MANAGE_USERS,
      'manage_settings': PERMISSIONS.MANAGE_SETTINGS,
      'view_logs': PERMISSIONS.VIEW_LOGS
    };

    const permission = permissionMap[feature];
    return permission ? this.hasPermission(permission) : false;
  }

  /**
   * 获取用户角色显示名称
   * @param {string} role 角色标识
   * @returns {string} 角色显示名称
   */
  getRoleDisplayName(role = null) {
    const targetRole = role || this.getCurrentUserRole();
    const roleNames = {
      [ROLES.CUSTOMER]: '客户',
      [ROLES.CUSTOMER_MANAGER]: '客户经理',
      [ROLES.ADMIN]: '管理员',
      [ROLES.DISPATCHER]: '调度员'
    };

    return roleNames[targetRole] || '未知角色';
  }

  /**
   * 检查是否可以操作指定订单
   * @param {Object} order 订单对象
   * @param {string} action 操作类型
   * @returns {boolean} 是否可以操作
   */
  canOperateOrder(order, action) {
    const userRole = this.getCurrentUserRole();
    const user = this.getCurrentUser();

    // 管理员和调度员可以操作所有订单
    if (userRole === ROLES.ADMIN || userRole === ROLES.DISPATCHER) {
      return true;
    }

    // 客户经理可以操作自己负责的客户的订单
    if (userRole === ROLES.CUSTOMER_MANAGER) {
      return true; // 这里可以根据实际业务逻辑判断
    }

    // 客户只能操作自己的订单
    if (userRole === ROLES.CUSTOMER) {
      return order.customerId === user.id;
    }

    return false;
  }

  /**
   * 检查页面访问权限
   * @param {string} pagePath 页面路径
   * @returns {boolean} 是否有权限访问
   */
  canAccessPage(pagePath) {
    const pagePermissions = this.getPagePermissions();
    const requiredRoles = pagePermissions[pagePath];

    if (!requiredRoles) {
      // 如果没有配置权限，默认允许访问
      return true;
    }

    return this.hasRolePermission(requiredRoles);
  }

  /**
   * 获取页面权限配置
   * @returns {Object} 页面权限配置
   */
  getPagePermissions() {
    return {
      // 登录页面 - 无需权限
      '/pages/login/login': [],
      
      // 首页 - 所有已登录用户
      '/pages/index/index': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 订单列表页 - 所有已登录用户
      '/pages/order/order-list': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 个人中心页 - 所有已登录用户
      '/pages/profile/profile': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 创建订单页 - 客户和客户经理
      '/pages/order/create-order': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      
      // 订单详情页 - 所有已登录用户
      '/pages/order/order-detail': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 订单跟踪页 - 所有已登录用户
      '/pages/order/order-tracking': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 地址管理页 - 客户和客户经理
      '/pages/address/address-list': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      
      // 地址编辑页 - 客户和客户经理
      '/pages/address/address-edit': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      
      // 订单编辑页 - 客户和客户经理
      '/pages/order/order-edit': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      
      // 订单统计页 - 客户经理和管理员
      '/pages/order/order-statistics': ['CUSTOMER_MANAGER', 'ADMIN']
    };
  }

  /**
   * 检查功能权限
   * @param {string} feature 功能名称
   * @returns {boolean} 是否有权限
   */
  canUseFeature(feature) {
    const featurePermissions = this.getFeaturePermissions();
    const requiredRoles = featurePermissions[feature];
    
    if (!requiredRoles) {
      // 如果没有配置权限，默认允许使用
      return true;
    }

    return this.hasPermission(requiredRoles);
  }

  /**
   * 获取功能权限配置
   * @returns {Object} 功能权限配置
   */
  getFeaturePermissions() {
    return {
      // 订单管理功能
      'create_order': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      'view_orders': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      'edit_order': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      'cancel_order': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      'update_order_status': ['CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      'view_order_detail': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      'view_statistics': ['CUSTOMER_MANAGER', 'ADMIN'],
      
      // 地址管理功能
      'manage_addresses': ['CUSTOMER', 'CUSTOMER_MANAGER'],
      'view_addresses': ['CUSTOMER', 'CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 客户管理功能
      'manage_customers': ['CUSTOMER_MANAGER', 'ADMIN'],
      'view_customers': ['CUSTOMER_MANAGER', 'DISPATCHER', 'ADMIN'],
      
      // 系统管理功能
      'system_settings': ['ADMIN'],
      'user_management': ['ADMIN'],
      'role_management': ['ADMIN']
    };
  }

  /**
   * 页面权限验证
   * @param {string} pagePath 页面路径
   * @param {Function} onSuccess 成功回调
   * @param {Function} onFail 失败回调
   */
  validatePageAccess(pagePath, onSuccess, onFail) {
    if (this.canAccessPage(pagePath)) {
      if (typeof onSuccess === 'function') {
        onSuccess();
      }
    } else {
      if (typeof onFail === 'function') {
        onFail();
      } else {
        // 默认处理：显示权限不足提示并返回上一页
        this.handlePermissionDenied();
      }
    }
  }

  /**
   * 功能权限验证
   * @param {string} feature 功能名称
   * @param {Function} onSuccess 成功回调
   * @param {Function} onFail 失败回调
   */
  validateFeatureAccess(feature, onSuccess, onFail) {
    if (this.canUseFeature(feature)) {
      if (typeof onSuccess === 'function') {
        onSuccess();
      }
    } else {
      if (typeof onFail === 'function') {
        onFail();
      } else {
        // 默认处理：显示权限不足提示
        this.handleFeaturePermissionDenied();
      }
    }
  }

  /**
   * 处理页面权限不足
   */
  handlePermissionDenied() {
    wx.showModal({
      title: '权限不足',
      content: '您没有权限访问该页面',
      showCancel: false,
      confirmText: '确定',
      success: () => {
        // 返回上一页
        wx.navigateBack({
          delta: 1,
          fail: () => {
            // 如果无法返回，跳转到首页
            wx.switchTab({
              url: '/pages/index/index'
            });
          }
        });
      }
    });
  }

  /**
   * 处理功能权限不足
   */
  handleFeaturePermissionDenied() {
    wx.showToast({
      title: '权限不足',
      icon: 'none',
      duration: 2000
    });
  }

  /**
   * 获取用户角色显示名称
   * @param {string} role 角色代码
   * @returns {string} 角色显示名称
   */
  getRoleDisplayName(role) {
    const roleMap = {
      'CUSTOMER': '普通客户',
      'CUSTOMER_MANAGER': '客户经理',
      'DISPATCHER': '调度员',
      'ADMIN': '管理员'
    };
    return roleMap[role] || '未知角色';
  }

  /**
   * 获取当前用户角色显示名称
   * @returns {string} 当前用户角色显示名称
   */
  getCurrentRoleDisplayName() {
    const userRole = this.app.globalData.userRole;
    return this.getRoleDisplayName(userRole);
  }

  /**
   * 检查是否是管理员
   * @returns {boolean} 是否是管理员
   */
  isAdmin() {
    return this.app.globalData.userRole === 'ADMIN';
  }

  /**
   * 检查是否是客户经理
   * @returns {boolean} 是否是客户经理
   */
  isCustomerManager() {
    return this.app.globalData.userRole === 'CUSTOMER_MANAGER';
  }

  /**
   * 检查是否是普通客户
   * @returns {boolean} 是否是普通客户
   */
  isCustomer() {
    return this.app.globalData.userRole === 'CUSTOMER';
  }

  /**
   * 检查是否是调度员
   * @returns {boolean} 是否是调度员
   */
  isDispatcher() {
    return this.app.globalData.userRole === 'DISPATCHER';
  }

  /**
   * 基于微信小程序生命周期的权限验证
   * @param {Object} pageInstance 页面实例
   * @param {string} requiredPermission 所需权限
   * @returns {boolean} 是否有权限
   */
  validatePagePermissionOnLoad(pageInstance, requiredPermission) {
    if (!this.hasPermission(requiredPermission)) {
      // 权限不足，显示提示并返回
      wx.showModal({
        title: '权限不足',
        content: '您没有权限访问此页面',
        showCancel: false,
        confirmText: '返回',
        success: () => {
          wx.navigateBack({
            delta: 1,
            fail: () => {
              wx.switchTab({
                url: '/pages/index/index'
              });
            }
          });
        }
      });
      return false;
    }
    return true;
  }

  /**
   * 基于微信小程序事件系统的权限验证
   * @param {string} action 操作名称
   * @param {string} requiredPermission 所需权限
   * @param {Function} callback 有权限时的回调
   * @param {Function} failCallback 无权限时的回调
   */
  validateActionPermission(action, requiredPermission, callback, failCallback) {
    if (this.hasPermission(requiredPermission)) {
      if (typeof callback === 'function') {
        callback();
      }
    } else {
      if (typeof failCallback === 'function') {
        failCallback();
      } else {
        wx.showToast({
          title: `无权限执行${action}`,
          icon: 'none',
          duration: 2000
        });
      }
    }
  }

  /**
   * 检查小程序场景值权限
   * @param {number} scene 场景值
   * @returns {boolean} 是否允许访问
   */
  validateSceneAccess(scene) {
    // 根据微信小程序场景值进行权限控制
    const restrictedScenes = [
      1001, // 发现栏小程序主入口
      1005, // 顶部搜索框的搜索结果页
      1006, // 发现栏小程序主入口搜索框的搜索结果页
    ];

    // 如果是受限场景，需要特殊权限
    if (restrictedScenes.includes(scene)) {
      return this.hasPermission(PERMISSIONS.USE_MINIPROGRAM);
    }

    return true;
  }

  /**
   * 获取用户在当前页面的可用操作
   * @param {string} pagePath 页面路径
   * @returns {Array} 可用操作列表
   */
  getAvailableActionsForPage(pagePath) {
    const pageActionMap = {
      '/pages/order/create': [
        { action: 'create_order', permission: PERMISSIONS.CREATE_ORDER, label: '创建订单' }
      ],
      '/pages/order/list': [
        { action: 'view_orders', permission: PERMISSIONS.VIEW_ORDER, label: '查看订单' },
        { action: 'edit_order', permission: PERMISSIONS.EDIT_ORDER, label: '编辑订单' },
        { action: 'cancel_order', permission: PERMISSIONS.CANCEL_ORDER, label: '取消订单' }
      ],
      '/pages/order/detail': [
        { action: 'view_detail', permission: PERMISSIONS.VIEW_ORDER, label: '查看详情' },
        { action: 'update_status', permission: PERMISSIONS.UPDATE_ORDER_STATUS, label: '更新状态' },
        { action: 'input_express', permission: PERMISSIONS.INPUT_EXPRESS_INFO, label: '录入快递信息' }
      ]
    };

    const actions = pageActionMap[pagePath] || [];
    return actions.filter(action => this.hasPermission(action.permission));
  }

  /**
   * 动态权限检查（用于实时权限变更）
   * @param {string} permission 权限标识
   * @param {Function} callback 权限检查完成回调
   */
  checkPermissionAsync(permission, callback) {
    // 清除相关缓存
    const userRole = this.getCurrentUserRole();
    const cacheKey = `${userRole}_${permission}`;
    this.permissionCache.delete(cacheKey);

    // 重新检查权限
    const hasPermission = this.hasPermission(permission);

    if (typeof callback === 'function') {
      callback(hasPermission);
    }
  }

  /**
   * 批量权限检查
   * @param {Array} permissions 权限列表
   * @returns {Object} 权限检查结果
   */
  batchCheckPermissions(permissions) {
    const results = {};
    permissions.forEach(permission => {
      results[permission] = this.hasPermission(permission);
    });
    return results;
  }
}

// 导出单例实例
module.exports = new Permission();
