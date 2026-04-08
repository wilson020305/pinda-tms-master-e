// utils/auth.js

/**
 * 小程序认证工具类
 * 处理微信登录、JWT Token管理等功能
 */
class Auth {
  constructor() {
    // 延迟获取baseUrl，避免在App初始化前访问globalData
    this.baseUrl = null;
  }

  /**
   * 获取baseUrl，支持延迟初始化
   */
  getBaseUrl() {
    if (!this.baseUrl) {
      try {
        const app = getApp();
        this.baseUrl = app && app.globalData ? app.globalData.baseUrl : 'http://127.0.0.1:8193/tms-api';
      } catch (error) {
        console.warn('获取App实例失败，使用默认baseUrl:', error);
        this.baseUrl = 'http://127.0.0.1:8193/tms-api';
      }
    }
    return this.baseUrl;
  }

  /**
   * 用户名密码登录（用于测试）
   * @param {string} username 用户名
   * @param {string} password 密码
   * @returns {Promise<Object>} 登录结果
   */
  async login(username, password) {
    try {
      console.log('开始用户名密码登录流程');

      const loginData = {
        account: username,
        password: password
      };

      console.log('调用后端登录接口，参数:', loginData);

      const response = await new Promise((resolve, reject) => {
        wx.request({
          url: `${this.getBaseUrl()}/authority/anno/login`,
          method: 'POST',
          data: loginData,
          header: {
            'Content-Type': 'application/json'
          },
          success: resolve,
          fail: reject
        });
      });

      console.log('后端登录接口响应:', response);

      if (response.statusCode === 200 && response.data) {
        const result = response.data;
        if (result.isSuccess !== false) {
          // 保存登录状态
          this.setLoginStatus(result.data || result);
          return result.data || result;
        } else {
          throw new Error(result.msg || result.message || '登录失败');
        }
      } else {
        throw new Error(`HTTP ${response.statusCode}: ${response.data?.message || '请求失败'}`);
      }

    } catch (error) {
      console.error('用户名密码登录失败:', error);
      throw error;
    }
  }

  /**
   * 微信登录
   * @returns {Promise<Object>} 登录结果
   */
  async wxLogin() {
    try {
      console.log('开始微信登录流程');

      // 获取微信授权码
      const code = await this.getWxCode();
      if (!code) {
        throw new Error('获取微信授权码失败');
      }

      // 获取用户信息
      const userInfo = await this.getUserInfo();

      // 调用后端登录接口
      const loginResult = await this.callLoginApi(code, userInfo);

      if (loginResult.success && loginResult.data) {
        // 保存登录状态
        this.setLoginStatus(loginResult.data);
        return loginResult.data;
      } else {
        throw new Error(loginResult.message || '登录失败');
      }

    } catch (error) {
      console.error('微信登录失败:', error);
      throw error;
    }
  }

  /**
   * 获取微信授权码
   * @returns {Promise<string>} 授权码
   */
  getWxCode() {
    return new Promise((resolve, reject) => {
      wx.login({
        success: (res) => {
          if (res.code) {
            console.log('获取微信授权码成功:', res.code);
            resolve(res.code);
          } else {
            console.error('获取微信授权码失败:', res.errMsg);
            reject(new Error('获取微信授权码失败'));
          }
        },
        fail: (error) => {
          console.error('微信登录失败:', error);
          reject(new Error('微信登录失败'));
        }
      });
    });
  }

  /**
   * 获取用户信息（兼容新版本微信小程序API）
   * @returns {Promise<Object>} 用户信息
   */
  getUserInfo() {
    return new Promise((resolve, reject) => {
      // 检查是否支持getUserProfile（新版本API）
      if (wx.getUserProfile) {
        wx.getUserProfile({
          desc: '用于完善用户资料',
          success: (res) => {
            console.log('获取用户信息成功:', res.userInfo);
            resolve(res.userInfo);
          },
          fail: (error) => {
            console.error('获取用户信息失败:', error);
            // 如果getUserProfile失败，尝试使用头像昵称填写组件
            this.getUserInfoFallback().then(resolve).catch(reject);
          }
        });
      } else {
        // 兼容旧版本
        this.getUserInfoFallback().then(resolve).catch(reject);
      }
    });
  }

  /**
   * 获取用户信息的备用方案
   * @returns {Promise<Object>} 用户信息
   */
  getUserInfoFallback() {
    return new Promise((resolve, reject) => {
      // 使用默认用户信息
      const defaultUserInfo = {
        nickName: '微信用户',
        avatarUrl: '/images/default-avatar.png',
        gender: 0,
        country: '中国',
        province: '',
        city: '',
        language: 'zh_CN'
      };

      console.log('使用默认用户信息:', defaultUserInfo);
      resolve(defaultUserInfo);
    });
  }

  /**
   * 调用后端登录接口
   * @param {string} code 微信授权码
   * @param {Object} userInfo 用户信息
   * @returns {Promise<Object>} 登录结果
   */
  async callLoginApi(code, userInfo) {
    try {
      const loginData = {
        code: code,
        nickName: userInfo.nickName || '',
        avatarUrl: userInfo.avatarUrl || '',
        gender: userInfo.gender || 0,
        country: userInfo.country || '',
        province: userInfo.province || '',
        city: userInfo.city || '',
        language: userInfo.language || 'zh_CN'
      };

      console.log('调用后端登录接口，参数:', loginData);

      const response = await new Promise((resolve, reject) => {
        wx.request({
          url: `${this.getBaseUrl()}/auth/miniprogram/login`,
          method: 'POST',
          data: loginData,
          header: {
            'Content-Type': 'application/json'
          },
          success: resolve,
          fail: reject
        });
      });

      console.log('后端登录接口响应:', response);

      if (response.statusCode === 200) {
        return response.data;
      } else {
        throw new Error(`HTTP ${response.statusCode}: ${response.data?.message || '请求失败'}`);
      }

    } catch (error) {
      console.error('调用后端登录接口失败:', error);
      throw error;
    }
  }

  /**
   * 设置登录状态
   * @param {Object} loginData 登录数据
   */
  setLoginStatus(loginData) {
    const app = getApp();

    // 处理不同的数据格式
    const token = loginData.token || loginData.access_token;
    const userInfo = loginData.user || loginData.userInfo || loginData;

    // 保存到全局数据
    app.globalData.isLogin = true;
    app.globalData.token = token;
    app.globalData.refreshToken = loginData.refreshToken || loginData.refresh_token;
    app.globalData.userInfo = {
      id: userInfo.id || userInfo.userId,
      username: userInfo.username || userInfo.account,
      name: userInfo.name || userInfo.realName || userInfo.nickName,
      phone: userInfo.phone || userInfo.mobile,
      avatar: userInfo.avatar || userInfo.avatarUrl,
      orgId: userInfo.orgId,
      stationId: userInfo.stationId
    };

    // 处理角色信息
    const roles = loginData.roles || userInfo.roles || [];
    const permissions = loginData.permissions || loginData.permissionsList || [];
    app.globalData.userRole = roles.length > 0 ? roles[0] : 'CUSTOMER';
    app.globalData.permissions = permissions;

    // 计算过期时间
    const expiresIn = loginData.expiresIn || loginData.expires_in || 7200; // 默认2小时
    const expireTime = Date.now() + (expiresIn * 1000);

    // 保存到本地存储
    wx.setStorageSync('token', token);
    wx.setStorageSync('refreshToken', app.globalData.refreshToken);
    wx.setStorageSync('userInfo', app.globalData.userInfo);
    wx.setStorageSync('userRole', app.globalData.userRole);
    wx.setStorageSync('permissions', app.globalData.permissions);
    wx.setStorageSync('expireTime', expireTime);

    console.log('登录状态已保存', {
      token: token ? '***' : null,
      userInfo: app.globalData.userInfo,
      userRole: app.globalData.userRole,
      expireTime: new Date(expireTime).toLocaleString()
    });
  }

  /**
   * 检查是否已登录
   * @returns {boolean} 是否已登录
   */
  isLoggedIn() {
    try {
      const app = getApp();
      return app && app.globalData && app.globalData.isLogin && !!app.globalData.token;
    } catch (error) {
      console.warn('检查登录状态失败:', error);
      return false;
    }
  }

  /**
   * 检查用户权限
   * @param {string} requiredRole 所需角色
   * @returns {boolean} 是否有权限
   */
  hasPermission(requiredRole) {
    const app = getApp();
    if (!app.globalData.isLogin) {
      return false;
    }
    
    const userRole = app.globalData.userRole;
    
    // 管理员拥有所有权限
    if (userRole === 'ADMIN') {
      return true;
    }
    
    // 客户经理拥有客户相关权限
    if (userRole === 'CUSTOMER_MANAGER' && 
        (requiredRole === 'CUSTOMER' || requiredRole === 'CUSTOMER_MANAGER')) {
      return true;
    }
    
    // 普通客户只能访问自己的功能
    if (userRole === 'CUSTOMER' && requiredRole === 'CUSTOMER') {
      return true;
    }
    
    return false;
  }

  /**
   * 退出登录
   */
  async logout() {
    try {
      const app = getApp();
      const userId = app.globalData.userInfo?.id;
      
      if (userId) {
        // 调用后端退出登录接口
        await this.callLogoutApi(userId);
      }
      
      // 清除本地状态
      this.clearLoginStatus();
      
    } catch (error) {
      console.error('退出登录失败:', error);
      // 即使后端调用失败，也要清除本地状态
      this.clearLoginStatus();
    }
  }

  /**
   * 调用后端退出登录接口
   * @param {string} userId 用户ID
   */
  async callLogoutApi(userId) {
    try {
      const response = await wx.request({
        url: `${this.getBaseUrl()}/api/miniprogram/logout`,
        method: 'POST',
        data: { userId: userId },
        header: {
          'Content-Type': 'application/json'
        }
      });

      if (response.statusCode === 200) {
        console.log('后端退出登录成功');
      } else {
        console.warn('后端退出登录失败:', response.data);
      }
    } catch (error) {
      console.error('调用后端退出登录接口失败:', error);
    }
  }

  /**
   * 清除登录状态
   */
  clearLoginStatus() {
    try {
      const app = getApp();

      // 清除全局数据
      if (app && app.globalData) {
        app.globalData.isLogin = false;
        app.globalData.token = '';
        app.globalData.refreshToken = '';
        app.globalData.userInfo = {};
        app.globalData.userRole = '';
        app.globalData.permissions = [];
      }
    } catch (error) {
      console.warn('清除App globalData失败，跳过:', error);
    }

    // 安全地清除本地存储
    try {
      wx.removeStorageSync('token');
      wx.removeStorageSync('refreshToken');
      wx.removeStorageSync('userInfo');
      wx.removeStorageSync('userRole');
      wx.removeStorageSync('permissions');
      wx.removeStorageSync('expireTime');
    } catch (error) {
      console.warn('清除本地存储失败:', error);
    }

    console.log('登录状态已清除');
  }

  /**
   * 刷新Token
   * @returns {Promise<Object>} 新的Token信息
   */
  async refreshToken() {
    try {
      const app = getApp();
      const userId = app.globalData.userInfo?.id;
      
      if (!userId) {
        throw new Error('用户ID不存在');
      }

      const response = await wx.request({
        url: `${this.getBaseUrl()}/api/miniprogram/refresh-token`,
        method: 'POST',
        data: { userId: userId },
        header: {
          'Content-Type': 'application/json'
        }
      });

      if (response.statusCode === 200 && response.data.success) {
        const newTokenData = response.data.data;
        
        // 更新Token
        app.globalData.token = newTokenData.token;
        wx.setStorageSync('token', newTokenData.token);
        wx.setStorageSync('expireTime', newTokenData.expireTime);
        
        console.log('Token刷新成功');
        return newTokenData;
      } else {
        throw new Error('Token刷新失败');
      }
      
    } catch (error) {
      console.error('刷新Token失败:', error);
      throw error;
    }
  }

  /**
   * 检查Token是否过期
   * @returns {boolean} 是否过期
   */
  isTokenExpired() {
    const expireTime = wx.getStorageSync('expireTime');
    if (!expireTime) {
      return true;
    }
    
    // 提前5分钟认为过期，给刷新留出时间
    const currentTime = Date.now();
    const bufferTime = 5 * 60 * 1000; // 5分钟
    
    return currentTime >= (expireTime - bufferTime);
  }

  /**
   * 自动刷新Token
   */
  async autoRefreshToken() {
    if (this.isTokenExpired()) {
      try {
        console.log('Token已过期，自动刷新');
        await this.refreshToken();
      } catch (error) {
        console.error('自动刷新Token失败:', error);
        // Token刷新失败，需要重新登录
        this.clearLoginStatus();
        throw new Error('Token已过期，请重新登录');
      }
    }
  }

  /**
   * 初始化认证状态（在app.js的onLaunch中调用）
   */
  initAuthState() {
    try {
      // 从本地存储恢复登录状态
      const token = wx.getStorageSync('token');
      const userInfo = wx.getStorageSync('userInfo');
      const userRole = wx.getStorageSync('userRole');
      const expireTime = wx.getStorageSync('expireTime');

      if (token && userInfo && !this.isTokenExpired()) {
        try {
          const app = getApp();
          if (app && app.globalData) {
            app.globalData.isLogin = true;
            app.globalData.token = token;
            app.globalData.userInfo = userInfo;
            app.globalData.userRole = userRole || 'CUSTOMER';
          }
        } catch (appError) {
          console.warn('获取App实例失败，跳过globalData设置:', appError);
        }

        console.log('认证状态已恢复:', {
          userInfo: userInfo,
          userRole: userRole,
          expireTime: expireTime ? new Date(expireTime).toLocaleString() : '未知'
        });
      } else {
        console.log('无有效的认证状态，需要重新登录');
        // 不立即清除登录状态，避免在页面注册前就触发页面跳转
        try {
          const app = getApp();
          if (app && app.globalData) {
            app.globalData.isLogin = false;
            app.globalData.token = '';
            app.globalData.userInfo = {};
            app.globalData.userRole = '';
          }
        } catch (appError) {
          console.warn('设置App globalData失败，跳过:', appError);
        }
      }
    } catch (error) {
      console.error('初始化认证状态失败:', error);
      // 发生错误时，确保基本状态正确
      try {
        const app = getApp();
        if (app && app.globalData) {
          app.globalData.isLogin = false;
        }
      } catch (appError) {
        console.warn('设置App globalData失败，跳过:', appError);
      }
    }
  }

  /**
   * 检查页面访问权限（在页面onLoad中调用）
   * @param {Object} pageOptions 页面参数
   * @param {string} pagePath 页面路径
   * @returns {boolean} 是否有权限访问
   */
  checkPageAccess(pageOptions, pagePath) {
    // 公开页面，无需登录
    const publicPages = [
      '/pages/login/login',
      '/pages/index/index'
    ];

    if (publicPages.includes(pagePath)) {
      return true;
    }

    // 检查登录状态
    if (!this.isLoggedIn()) {
      console.log('用户未登录，跳转到登录页');
      wx.reLaunch({
        url: '/pages/login/login'
      });
      return false;
    }

    // 检查Token是否过期
    if (this.isTokenExpired()) {
      console.log('Token已过期，跳转到登录页');
      this.clearLoginStatus();
      wx.reLaunch({
        url: '/pages/login/login'
      });
      return false;
    }

    return true;
  }

  /**
   * 获取当前小程序场景值
   * @returns {number} 场景值
   */
  getCurrentScene() {
    const app = getApp();
    return app.globalData.scene || 0;
  }

  /**
   * 基于场景值的认证检查
   * @param {number} scene 场景值
   * @returns {boolean} 是否允许访问
   */
  validateSceneAccess(scene) {
    try {
      // 某些场景值可能需要特殊处理
      const restrictedScenes = [
        1001, // 发现栏小程序主入口
        1005, // 顶部搜索框的搜索结果页
      ];

      if (restrictedScenes.includes(scene)) {
        // 受限场景需要登录，但在初始化阶段暂时允许访问
        try {
          return this.isLoggedIn();
        } catch (error) {
          console.warn('检查登录状态失败，暂时允许访问:', error);
          return true;
        }
      }

      return true;
    } catch (error) {
      console.warn('场景访问验证失败，默认允许访问:', error);
      return true;
    }
  }

  /**
   * 监听小程序显示事件，检查认证状态
   */
  onAppShow() {
    if (this.isLoggedIn() && this.isTokenExpired()) {
      console.log('小程序显示时检测到Token过期');
      wx.showModal({
        title: '登录过期',
        content: '您的登录已过期，请重新登录',
        showCancel: false,
        confirmText: '重新登录',
        success: () => {
          this.clearLoginStatus();
          wx.reLaunch({
            url: '/pages/login/login'
          });
        }
      });
    }
  }

  /**
   * 监听小程序隐藏事件，保存认证状态
   */
  onAppHide() {
    // 保存当前认证状态到本地存储
    if (this.isLoggedIn()) {
      const app = getApp();
      try {
        wx.setStorageSync('lastActiveTime', Date.now());
        console.log('认证状态已保存');
      } catch (error) {
        console.error('保存认证状态失败:', error);
      }
    }
  }
}

// 导出单例实例
module.exports = new Auth();
