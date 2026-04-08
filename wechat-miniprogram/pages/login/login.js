// pages/login/login.js
// 延迟加载auth模块，避免在页面注册时出现问题
let auth = null;

Page({
  data: {
    username: '',
    password: '',
    isLoading: false,
    useRealApi: true // 默认使用真实API
  },

  onLoad() {
    console.log('登录页面加载');

    // 延迟加载auth模块
    if (!auth) {
      try {
        auth = require('../../utils/auth');
      } catch (error) {
        console.error('加载auth模块失败:', error);
      }
    }

    // 延迟检查登录状态，确保app完全初始化
    setTimeout(() => {
      try {
        const app = getApp();
        if (app && app.globalData && app.globalData.isLogin) {
          wx.reLaunch({ url: '/pages/index/index' });
        }
      } catch (error) {
        console.warn('获取App实例失败:', error);
      }
    }, 200);
  },

  // 输入用户名
  onUsernameInput(e) {
    this.setData({ username: e.detail.value });
  },

  // 输入密码
  onPasswordInput(e) {
    this.setData({ password: e.detail.value });
  },

  // 使用演示账号
  useDemoAccount(e) {
    const type = e.currentTarget.dataset.type;
    if (type === 'customer') {
      this.setData({ username: 'customer', password: '123456' });
    } else {
      this.setData({ username: 'manager', password: '123456' });
    }
  },

  // 切换API模式
  toggleApiMode() {
    this.setData({ useRealApi: !this.data.useRealApi });
    wx.showToast({
      title: this.data.useRealApi ? '已切换到真实API' : '已切换到模拟API',
      icon: 'none'
    });
  },

  // 登录
  async handleLogin() {
    const { username, password, useRealApi } = this.data;

    if (!username || !password) {
      wx.showToast({ title: '请输入用户名和密码', icon: 'none' });
      return;
    }

    this.setData({ isLoading: true });

    try {
      const app = getApp();

      if (useRealApi) {
        // 使用真实API登录
        const result = await app.login(username, password);
        console.log('真实API登录结果:', result);

        if (result.success) {
          wx.showToast({ title: '登录成功', icon: 'success' });
          setTimeout(() => {
            wx.reLaunch({ url: '/pages/index/index' });
          }, 1500);
        } else {
          wx.showToast({ title: result.message || '登录失败', icon: 'none' });
        }
      } else {
        // 使用模拟API登录（保留作为备用）
        try {
          // 模拟登录逻辑
          const users = app.globalData.users || [];
          const user = users.find(u => u.username === username && u.password === password);

          if (user) {
            app.globalData.userInfo = user;
            app.globalData.isLogin = true;
            wx.setStorageSync('userInfo', user);

            wx.showToast({ title: '登录成功', icon: 'success' });
            setTimeout(() => {
              wx.reLaunch({ url: '/pages/index/index' });
            }, 1500);
          } else {
            wx.showToast({ title: '用户名或密码错误', icon: 'none' });
          }
        } catch (error) {
          console.error('模拟登录失败:', error);
          wx.showToast({ title: '登录失败', icon: 'none' });
        }
      }
    } catch (error) {
      console.error('登录失败:', error);
      wx.showToast({
        title: error.message || '登录失败，请检查网络连接',
        icon: 'none',
        duration: 3000
      });
    }

    this.setData({ isLoading: false });
  }
});
