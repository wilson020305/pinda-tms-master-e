// pages/order/list.js
// 延迟获取app实例，避免在页面注册时出现问题
let app = null;

Page({
  data: {
    orders: [],
    filterStatus: '', // 筛选状态（与服务保持一致：PENDING/CONFIRMED/IN_TRANSIT/DELIVERED/COMPLETED/CANCELLED）
    userRole: '',
    statusTabs: [
      { key: '', name: '全部', count: 0 },
      { key: 'PENDING', name: '待处理', count: 0 },
      { key: 'CONFIRMED', name: '已确认', count: 0 },
      { key: 'IN_TRANSIT', name: '运输中', count: 0 },
      { key: 'DELIVERED', name: '已送达', count: 0 },
      { key: 'COMPLETED', name: '已完成', count: 0 },
      { key: 'CANCELLED', name: '已取消', count: 0 }
    ],
    currentTab: 0
  },

  onLoad(options) {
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

    const userRole = app.globalData.userInfo ? app.globalData.userInfo.role : '';
    this.setData({ userRole });

    // 获取筛选状态
    if (options.status) {
      const tabIndex = this.data.statusTabs.findIndex(tab => tab.key === options.status);
      if (tabIndex !== -1) {
        this.setData({ 
          filterStatus: options.status,
          currentTab: tabIndex
        });
      }
    }

    this.loadOrders();
  },

  onShow() {
    this.loadOrders();
  },

  // 加载订单列表
  async loadOrders() {
    try {
      const orderApiService = require('../../services/orderApiService');
      const userId = app.globalData.userInfo.id;
      const userRole = app.globalData.userInfo.role;

      // 构建查询参数
      const params = {
        page: 1,
        pageSize: 100, // 获取更多数据用于统计
        status: this.data.filterStatus ? this.convertStatusToBackend(this.data.filterStatus) : null
      };

      // 如果是普通客户，只查询自己的订单
      if (userRole !== 'CUSTOMER_MANAGER') {
        params.memberId = userId;
      }

      console.log('查询订单参数:', params);

      const result = await orderApiService.getOrderList(params);

      if (result && result.records) {
        const allOrders = result.records;

        // 计算各状态订单数量
        const statusTabs = this.data.statusTabs.map(tab => ({
          ...tab,
          count: tab.key ? allOrders.filter(o => o.status === tab.key).length : allOrders.length
        }));

        // 根据状态筛选
        let orders = allOrders;
        if (this.data.filterStatus) {
          orders = allOrders.filter(order => order.status === this.data.filterStatus);
        }

        this.setData({
          orders,
          statusTabs
        });

        console.log('订单列表加载成功:', orders);
      } else {
        throw new Error('订单数据格式错误');
      }
    } catch (error) {
      console.error('加载订单列表失败:', error);

      // 降级到模拟数据
      this.loadOrdersFallback();
    }
  },

  // 降级加载订单列表（使用模拟数据）
  loadOrdersFallback() {
    const userId = app.globalData.userInfo.id;
    const userRole = app.globalData.userInfo.role;
    let allOrders = [];

    if (userRole === 'CUSTOMER_MANAGER') {
      // 客户经理可以看到所有订单
      allOrders = app.globalData.orders;
    } else {
      // 普通客户只能看到自己的订单
      allOrders = app.globalData.orders.filter(order => order.userId === userId);
    }

    // 计算各状态订单数量
    const statusTabs = this.data.statusTabs.map(tab => ({
      ...tab,
      count: tab.key ? allOrders.filter(o => o.status === tab.key).length : allOrders.length
    }));

    // 根据状态筛选
    let orders = allOrders;
    if (this.data.filterStatus) {
      orders = allOrders.filter(order => order.status === this.data.filterStatus);
    }

    this.setData({
      orders,
      statusTabs
    });
  },

  // 将前端状态转换为后端状态码（与 services/orderApiService.js 保持一致）
  convertStatusToBackend(frontendStatus) {
    const statusMap = {
      'PENDING': 1,       // 新建/待处理
      'CONFIRMED': 2,     // 已确认
      'PICKED_UP': 3,     // 已取件
      'IN_TRANSIT': 4,    // 运输中
      'DELIVERED': 5,     // 已送达
      'COMPLETED': 6,     // 已完成
      'CANCELLED': 7      // 已取消
    };
    return statusMap[frontendStatus] || 1;
  },

  // 切换状态标签
  switchTab(e) {
    const index = e.currentTarget.dataset.index;
    const status = this.data.statusTabs[index].key;
    
    this.setData({
      currentTab: index,
      filterStatus: status
    });
    
    this.loadOrders();
  },

  // 查看订单详情
  viewDetail(e) {
    const orderId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/order/detail?id=${orderId}`
    });
  },

  // 更新订单状态（客户经理功能）
  updateOrderStatus(e) {
    const orderId = e.currentTarget.dataset.id;
    const currentStatus = e.currentTarget.dataset.status;
    
    if (this.data.userRole !== 'CUSTOMER_MANAGER') {
      wx.showToast({ title: '无权限操作', icon: 'none' });
      return;
    }

    const actions = [];
    
    if (currentStatus === 'PENDING') {
      actions.push('确认订单');
      actions.push('输入快递单号');
    } else if (currentStatus === 'CONFIRMED') {
      actions.push('输入快递单号');
    }
    
    actions.push('取消');

    wx.showActionSheet({
      itemList: actions,
      success: (res) => {
        if (res.tapIndex === actions.length - 1) return; // 取消
        
        if (actions[res.tapIndex] === '确认订单') {
          this.confirmOrder(orderId);
        } else if (actions[res.tapIndex] === '输入快递单号') {
          this.inputTrackingNumber(orderId);
        }
      }
    });
  },

  // 确认订单
  async confirmOrder(orderId) {
    try {
      const orderApiService = require('../../services/orderApiService');
      const result = await orderApiService.updateOrderStatus(orderId, 'CONFIRMED', '订单已确认');

      if (result) {
        wx.showToast({ title: '订单已确认', icon: 'success' });
        this.loadOrders();
      } else {
        throw new Error('确认订单失败');
      }
    } catch (error) {
      console.error('确认订单失败:', error);

      // 降级到模拟操作
      const result = app.updateOrderStatus(orderId, 'CONFIRMED');
      if (result.success) {
        wx.showToast({ title: '订单已确认', icon: 'success' });
        this.loadOrders();
      } else {
        wx.showToast({ title: '确认失败', icon: 'none' });
      }
    }
  },

  // 输入快递单号
  inputTrackingNumber(orderId) {
    wx.showModal({
      title: '输入快递单号',
      editable: true,
      placeholderText: '请输入快递单号',
      success: async (res) => {
        if (res.confirm && res.content) {
          try {
            const orderApiService = require('../../services/orderApiService');
            const result = await orderApiService.updateOrderStatus(orderId, 'SHIPPED', `快递单号：${res.content}`);

            if (result) {
              wx.showToast({ title: '状态已更新', icon: 'success' });
              this.loadOrders();
            } else {
              throw new Error('更新状态失败');
            }
          } catch (error) {
            console.error('更新订单状态失败:', error);

            // 降级到模拟操作
            const result = app.updateOrderStatus(orderId, 'SHIPPED', res.content);
            if (result.success) {
              wx.showToast({ title: '状态已更新', icon: 'success' });
              this.loadOrders();
            } else {
              wx.showToast({ title: '更新失败', icon: 'none' });
            }
          }
        }
      }
    });
  },

  // 查看轨迹
  viewTracking(e) {
    const orderId = e.currentTarget.dataset.id;
    const trackingNo = e.currentTarget.dataset.tracking;
    
    if (!trackingNo) {
      wx.showToast({ title: '暂无快递单号', icon: 'none' });
      return;
    }
    
    wx.navigateTo({
      url: `/pages/order/tracking?id=${orderId}&trackingNo=${trackingNo}`
    });
  },

  // 下拉刷新
  onPullDownRefresh() {
    this.loadOrders();
    wx.stopPullDownRefresh();
  },

  // 创建订单
  createOrder() {
    wx.navigateTo({ url: '/pages/order/create' });
  }
});
