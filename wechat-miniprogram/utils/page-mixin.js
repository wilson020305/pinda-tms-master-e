// utils/page-mixin.js

/**
 * 页面权限验证混入
 * 基于微信小程序开发文档的最佳实践
 * 提供统一的页面权限验证和生命周期管理
 */

const auth = require('./auth');
const permission = require('./permission');

/**
 * 页面权限验证混入
 * 在页面中使用：
 * const pageMixin = require('../../utils/page-mixin');
 * Page(Object.assign({}, pageMixin, { ... }))
 */
const pageMixin = {
  data: {
    // 权限相关数据
    userRole: '',
    userPermissions: {},
    isLoading: false,
    hasPagePermission: true
  },

  /**
   * 页面加载时的权限验证
   */
  onLoad(options) {
    console.log('页面加载，开始权限验证');
    
    // 获取当前页面路径
    const pages = getCurrentPages();
    const currentPage = pages[pages.length - 1];
    const pagePath = '/' + currentPage.route;
    
    // 检查页面访问权限
    if (!auth.checkPageAccess(options, pagePath)) {
      this.setData({
        hasPagePermission: false
      });
      return;
    }

    // 检查特定页面权限
    if (this.requiredPermission && !permission.hasPermission(this.requiredPermission)) {
      permission.handlePermissionDenied();
      return;
    }

    // 初始化权限数据
    this.initPermissionData();

    // 调用页面自定义的onLoad方法
    if (this.pageOnLoad && typeof this.pageOnLoad === 'function') {
      this.pageOnLoad(options);
    }
  },

  /**
   * 页面显示时的权限检查
   */
  onShow() {
    // 检查登录状态
    if (!auth.isLoggedIn()) {
      wx.reLaunch({
        url: '/pages/login/login'
      });
      return;
    }

    // 检查Token是否过期
    if (auth.isTokenExpired()) {
      auth.onAppShow();
      return;
    }

    // 更新权限数据
    this.updatePermissionData();

    // 调用页面自定义的onShow方法
    if (this.pageOnShow && typeof this.pageOnShow === 'function') {
      this.pageOnShow();
    }
  },

  /**
   * 初始化权限数据
   */
  initPermissionData() {
    const userRole = permission.getCurrentUserRole();
    const userPermissions = this.getPagePermissions();

    this.setData({
      userRole: userRole,
      userPermissions: userPermissions
    });

    console.log('页面权限数据初始化完成:', {
      userRole,
      userPermissions
    });
  },

  /**
   * 更新权限数据
   */
  updatePermissionData() {
    const userRole = permission.getCurrentUserRole();
    const userPermissions = this.getPagePermissions();

    this.setData({
      userRole: userRole,
      userPermissions: userPermissions
    });
  },

  /**
   * 获取当前页面的权限配置
   */
  getPagePermissions() {
    // 获取当前页面路径
    const pages = getCurrentPages();
    const currentPage = pages[pages.length - 1];
    const pagePath = '/' + currentPage.route;

    // 获取页面可用操作
    const availableActions = permission.getAvailableActionsForPage(pagePath);
    
    // 转换为权限对象
    const permissions = {};
    availableActions.forEach(action => {
      permissions[action.action] = true;
    });

    return permissions;
  },

  /**
   * 权限验证装饰器
   * @param {string} requiredPermission 所需权限
   * @param {Function} action 要执行的操作
   * @param {string} actionName 操作名称（用于提示）
   */
  withPermission(requiredPermission, action, actionName = '此操作') {
    return () => {
      permission.validateActionPermission(
        actionName,
        requiredPermission,
        action,
        () => {
          wx.showToast({
            title: `无权限执行${actionName}`,
            icon: 'none',
            duration: 2000
          });
        }
      );
    };
  },

  /**
   * 检查是否有权限执行操作
   * @param {string} requiredPermission 所需权限
   * @returns {boolean} 是否有权限
   */
  hasPermission(requiredPermission) {
    return permission.hasPermission(requiredPermission);
  },

  /**
   * 检查是否有任意一个权限
   * @param {Array} permissions 权限列表
   * @returns {boolean} 是否有任意一个权限
   */
  hasAnyPermission(permissions) {
    return permission.hasAnyPermission(permissions);
  },

  /**
   * 检查是否有所有权限
   * @param {Array} permissions 权限列表
   * @returns {boolean} 是否有所有权限
   */
  hasAllPermissions(permissions) {
    return permission.hasAllPermissions(permissions);
  },

  /**
   * 显示加载状态
   * @param {string} title 加载提示文字
   */
  showLoading(title = '加载中...') {
    this.setData({
      isLoading: true
    });
    wx.showLoading({
      title: title,
      mask: true
    });
  },

  /**
   * 隐藏加载状态
   */
  hideLoading() {
    this.setData({
      isLoading: false
    });
    wx.hideLoading();
  },

  /**
   * 显示权限不足提示
   * @param {string} message 提示信息
   */
  showPermissionDenied(message = '权限不足') {
    wx.showToast({
      title: message,
      icon: 'none',
      duration: 2000
    });
  },

  /**
   * 安全的页面跳转（带权限检查）
   * @param {string} url 目标页面URL
   * @param {string} requiredPermission 所需权限
   */
  navigateWithPermission(url, requiredPermission) {
    if (this.hasPermission(requiredPermission)) {
      wx.navigateTo({
        url: url,
        fail: (error) => {
          console.error('页面跳转失败:', error);
          wx.showToast({
            title: '页面跳转失败',
            icon: 'none'
          });
        }
      });
    } else {
      this.showPermissionDenied('无权限访问该页面');
    }
  },

  /**
   * 获取当前用户角色显示名称
   */
  getCurrentRoleDisplayName() {
    return permission.getCurrentRoleDisplayName();
  },

  /**
   * 检查是否是管理员
   */
  isAdmin() {
    return permission.isAdmin();
  },

  /**
   * 检查是否是客户经理
   */
  isCustomerManager() {
    return permission.isCustomerManager();
  },

  /**
   * 检查是否是普通客户
   */
  isCustomer() {
    return permission.isCustomer();
  }
};

module.exports = pageMixin;
