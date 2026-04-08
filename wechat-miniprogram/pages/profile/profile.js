// pages/profile/profile.js
// 延迟获取app实例，避免在页面注册时出现问题
let app = null;

Page({
  data: {
    userInfo: {},
    // 简化功能菜单
    menuItems: [
      { id: 'orders', name: '我的订单', icon: '📋', url: '/pages/order/list' },
      { id: 'tracking', name: '物流跟踪', icon: '🚚', url: '/pages/order/tracking' },

    ]
  },

  onLoad() {
    // 获取app实例
    if (!app) {
      try {
        app = getApp();
      } catch (error) {
        console.error('获取App实例失败:', error);
        wx.reLaunch({ url: '/pages/login/login' });
        return;
      }
    }

    // 检查登录状态
    if (!app.globalData || !app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    this.loadUserInfo();
  },

  onShow() {
    if (app && app.globalData && app.globalData.isLogin) {
      this.loadUserInfo();
    }
  },

  // 简化数据加载
  loadUserInfo() {
    const userInfo = app.globalData.userInfo || {
      id: 'u001',
      name: '用户',
      role: 'CUSTOMER',
      phone: '13800138001'
    };

    this.setData({ userInfo });
  },

  // 菜单项点击
  onMenuTap(e) {
    const { url, action } = e.currentTarget.dataset;

    if (action === 'logout') {
      this.logout();
    } else if (url) {
      wx.navigateTo({ url });
    }
  },

  // 退出登录
  logout() {
    wx.showModal({
      title: '确认退出',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          app.logout();
          wx.reLaunch({ url: '/pages/login/login' });
        }
      }
    });
  }

  // 以下功能已注释，专注核心物流功能
  /*
  // 联系客服
  contactService() {
    wx.makePhoneCall({
      phoneNumber: '400-888-8888',
      fail: () => {
        wx.showToast({ title: '拨号失败', icon: 'none' });
      }
    });
  },

  // API测试
  goToApiTest() {
    wx.navigateTo({ url: '/pages/test-api/test-api' });
  },

  // 数据库集成测试
  goToDatabaseTest() {
    wx.navigateTo({ url: '/pages/test/database-integration' });
  }
  */
});
