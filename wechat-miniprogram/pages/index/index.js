// pages/index/index.js
// 延迟获取app实例，避免在页面注册时出现问题
let app = null;

Page({
  data: {
    userInfo: {},
    // 快捷操作（带图标）
    quickActions: [
      { id: 'create', name: '立即下单', icon: '📝', url: '/pages/order/create' },
      { id: 'list', name: '订单查询', icon: '📋', url: '/pages/order/list' },
      { id: 'tracking', name: '物流跟踪', icon: '🗺️', url: '/pages/order/tracking' }
    ],
    // 仪表盘统计
    orderStats: { total: 0, pending: 0, shipped: 0, delivered: 0 },
    recentOrders: []
  },

  onLoad() {
    console.log('首页加载');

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
    this.loadDashboard();
  },

  onShow() {
    if (app && app.globalData && app.globalData.isLogin) {
      this.loadUserInfo();
      this.loadDashboard();
    }
  },

  // 简化数据加载，只获取用户信息
  loadUserInfo() {
    const userInfo = app.globalData.userInfo || {
      id: 'u001',
      name: '用户',
      role: 'CUSTOMER',
      phone: '13800138001'
    };

    this.setData({ userInfo });
  },

  // 快捷操作点击（统一navigateTo，显示左上角返回）
  onQuickActionTap(e) {
    const { url } = e.currentTarget.dataset;
    if (!url) return;
    wx.navigateTo({ url });
  },

  // 仪表盘统计：优先调用真实接口 /order/statistics，失败则降级到本地
  async loadDashboard() {
    try {
      const userId = (app.globalData.userInfo && app.globalData.userInfo.id) || '';
      const request = require('../../utils/request');
      const resp = await request.get('/order/statistics', userId ? { memberId: userId } : {});

      // 兼容多种返回包装：Result 或 直接Map
      const payload = resp && (resp.data || resp);
      const data = payload && payload.data ? payload.data : payload;
      const stats = data || {};

      const orderStats = {
        total: stats.totalOrders || stats.total || stats.totalOrder || 0,
        pending: stats.pending || stats.PENDING || 0,
        shipped: stats.shipped || stats.SHIPPED || stats.inTransit || 0,
        delivered: stats.delivered || stats.DELIVERED || 0
      };

      // 最近订单：调用真实分页接口，取前3条
      const orderApiService = require('../../services/orderApiService');
      const recentRes = await orderApiService.getOrderList({ page: 1, pageSize: 3, memberId: userId || null });
      const recentOrders = (recentRes && recentRes.records) ? recentRes.records : [];

      this.setData({
        orderStats,
        recentOrders
      });
    } catch (e) {
      console.warn('仪表盘统计接口不可用，使用本地统计:', e?.message || e);
      const orders = app.globalData.orders || [];
      const userId = (app.globalData.userInfo && app.globalData.userInfo.id) || 'u001';
      const mine = orders.filter(o => o.userId === userId);
      this.setData({
        orderStats: {
          total: mine.length,
          pending: mine.filter(o => o.status === 'PENDING').length,
          shipped: mine.filter(o => o.status === 'SHIPPED').length,
          delivered: mine.filter(o => o.status === 'DELIVERED').length
        },
        recentOrders: mine.slice(0, 3)
      });
    }
  },

  // 注释掉复杂的API调用逻辑
  /*
  async loadData() {
    try {
      // 使用真实API获取订单数据
      const orderApiService = require('../../services/orderApiService');

      // 获取订单统计信息
      const statsResult = await orderApiService.getOrderStatistics();

      // 获取最近订单列表
      const ordersResult = await orderApiService.getOrderList({
        page: 1,
        pageSize: 3
      });

      console.log('用户信息:', userInfo);
      console.log('订单统计:', statsResult);
      console.log('最近订单:', ordersResult);

      this.setData({
        userInfo,
        orderStats: {
          total: statsResult.total || 0,
          pending: statsResult.pending || 0,
          shipped: statsResult.inTransit || 0,
          delivered: statsResult.delivered || 0
        },
        recentOrders: ordersResult.records || []
      });

    } catch (error) {
      console.error('加载数据失败:', error);

      // 降级到模拟数据
      const orders = app.globalData.orders || [];
      const userOrders = orders.filter(o => o.userId === userInfo.id);

      this.setData({
        userInfo,
        orderStats: {
          total: userOrders.length,
          pending: userOrders.filter(o => o.status === 'PENDING').length,
          shipped: userOrders.filter(o => o.status === 'SHIPPED').length,
          delivered: userOrders.filter(o => o.status === 'DELIVERED').length
        },
        recentOrders: userOrders.slice(0, 3)
      });
    }

    console.log('页面数据:', this.data);
  },

  // 创建订单
  createOrder() {
    wx.navigateTo({ url: '/pages/order/create' });
  },

  // 查看订单详情
  viewOrderDetail(e) {
    const orderId = e.currentTarget.dataset.id;
    wx.navigateTo({ url: `/pages/order/detail?id=${orderId}` });
  }

  // 以下功能已注释，专注核心物流功能
  /*
  // 客户管理（仅客户经理可见）
  manageCustomers() {
    if (this.data.userInfo.role !== 'CUSTOMER_MANAGER') {
      wx.showToast({
        title: '权限不足',
        icon: 'none'
      });
      return;
    }
    wx.navigateTo({ url: '/pages/customer/list' });
  },

  // 合作伙伴管理（仅客户经理可见）
  managePartners() {
    if (this.data.userInfo.role !== 'CUSTOMER_MANAGER') {
      wx.showToast({
        title: '权限不足',
        icon: 'none'
      });
      return;
    }
    wx.navigateTo({ url: '/pages/partner/list' });
  },

  // 智能调度管理（调度员和客户经理可见）
  manageDispatch() {
    if (this.data.userInfo.role !== 'DISPATCHER' && this.data.userInfo.role !== 'CUSTOMER_MANAGER') {
      wx.showToast({
        title: '权限不足',
        icon: 'none'
      });
      return;
    }
    wx.navigateTo({ url: '/pages/dispatch/dashboard' });
  },

  // 地点管理
  manageLocations() {
    wx.navigateTo({ url: '/pages/location/list' });
  },

  // API测试
  testApi() {
    wx.navigateTo({ url: '/pages/test/api-test' });
  }
  */
});
