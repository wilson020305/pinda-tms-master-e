// pages/debug/debug.js
const app = getApp();

Page({
  data: {
    globalData: {},
    userInfo: {},
    orders: [],
    orderStats: {}
  },

  onLoad() {
    this.loadDebugData();
  },

  loadDebugData() {
    const globalData = app.globalData;
    const userInfo = globalData.userInfo || { id: 'u001', name: '张三', role: 'CUSTOMER' };
    const orders = globalData.orders || [];
    const userOrders = orders.filter(o => o.userId === userInfo.id);

    this.setData({
      globalData: JSON.stringify(globalData, null, 2),
      userInfo: JSON.stringify(userInfo, null, 2),
      orders: JSON.stringify(orders, null, 2),
      orderStats: {
        total: userOrders.length,
        pending: userOrders.filter(o => o.status === 'PENDING').length,
        shipped: userOrders.filter(o => o.status === 'SHIPPED').length,
        delivered: userOrders.filter(o => o.status === 'DELIVERED').length
      }
    });

    console.log('调试数据:', {
      globalData,
      userInfo,
      orders,
      userOrders,
      orderStats: this.data.orderStats
    });
  },

  // 模拟登录
  mockLogin() {
    const result = app.login('customer', '123456');
    if (result.success) {
      wx.showToast({
        title: '登录成功',
        icon: 'success'
      });
      this.loadDebugData();
    } else {
      wx.showToast({
        title: result.message,
        icon: 'none'
      });
    }
  },

  // 重新初始化数据
  reinitData() {
    app.initData();
    this.loadDebugData();
    wx.showToast({
      title: '数据已重新初始化',
      icon: 'success'
    });
  },

  // 跳转到首页
  goToIndex() {
    wx.switchTab({
      url: '/pages/index/index'
    });
  }
});
