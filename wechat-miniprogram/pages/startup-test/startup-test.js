// pages/startup-test/startup-test.js
Page({
  data: {
    appStatus: '检查中...',
    authStatus: '检查中...',
    apiStatus: '检查中...',
    pageRegistrationStatus: '检查中...',
    testResults: []
  },

  onLoad() {
    console.log('启动测试页面加载');
    this.runStartupTests();
  },

  async runStartupTests() {
    const results = [];
    
    // 测试1: App实例检查
    try {
      const app = getApp();
      if (app && app.globalData) {
        this.setData({ appStatus: '✅ App实例正常' });
        results.push('App实例: 正常');
      } else {
        this.setData({ appStatus: '❌ App实例异常' });
        results.push('App实例: 异常');
      }
    } catch (error) {
      this.setData({ appStatus: '❌ App实例错误: ' + error.message });
      results.push('App实例: 错误 - ' + error.message);
    }

    // 测试2: Auth模块检查
    try {
      const auth = require('../../utils/auth');
      const authInstance = new auth();
      const baseUrl = authInstance.getBaseUrl();
      
      if (baseUrl) {
        this.setData({ authStatus: '✅ Auth模块正常' });
        results.push('Auth模块: 正常 - ' + baseUrl);
      } else {
        this.setData({ authStatus: '❌ Auth模块异常' });
        results.push('Auth模块: 异常');
      }
    } catch (error) {
      this.setData({ authStatus: '❌ Auth模块错误: ' + error.message });
      results.push('Auth模块: 错误 - ' + error.message);
    }

    // 测试3: 页面注册检查
    try {
      const pages = getCurrentPages();
      if (pages && pages.length > 0) {
        this.setData({ pageRegistrationStatus: '✅ 页面注册正常' });
        results.push('页面注册: 正常 - 当前页面栈: ' + pages.length);
      } else {
        this.setData({ pageRegistrationStatus: '❌ 页面注册异常' });
        results.push('页面注册: 异常');
      }
    } catch (error) {
      this.setData({ pageRegistrationStatus: '❌ 页面注册错误: ' + error.message });
      results.push('页面注册: 错误 - ' + error.message);
    }

    // 测试4: API连接检查
    try {
      const response = await new Promise((resolve, reject) => {
        wx.request({
          url: 'http://127.0.0.1:8193/tms-api/api-doc/health',
          method: 'GET',
          timeout: 5000,
          success: resolve,
          fail: reject
        });
      });

      if (response.statusCode === 200) {
        this.setData({ apiStatus: '✅ API连接正常' });
        results.push('API连接: 正常');
      } else {
        this.setData({ apiStatus: '❌ API连接异常: ' + response.statusCode });
        results.push('API连接: 异常 - ' + response.statusCode);
      }
    } catch (error) {
      this.setData({ apiStatus: '❌ API连接错误: ' + error.message });
      results.push('API连接: 错误 - ' + error.message);
    }

    this.setData({ testResults: results });
  },

  // 重新运行测试
  onRetestTap() {
    this.setData({
      appStatus: '检查中...',
      authStatus: '检查中...',
      apiStatus: '检查中...',
      pageRegistrationStatus: '检查中...',
      testResults: []
    });
    this.runStartupTests();
  },

  // 跳转到登录页面
  onGoLoginTap() {
    wx.navigateTo({
      url: '/pages/login/login'
    });
  }
});
