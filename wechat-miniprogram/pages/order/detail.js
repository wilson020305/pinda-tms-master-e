// pages/order/detail.js
const app = getApp();

Page({
  data: {
    order: null,
    userRole: ''
  },

  onLoad(options) {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }

    const userRole = app.globalData.userInfo.role;
    this.setData({ userRole });

    if (options.id) {
      this.loadOrderDetail(options.id);
    }
  },

  // 加载订单详情
  async loadOrderDetail(orderId) {
    try {
      const orderApiService = require('../../services/orderApiService');
      const result = await orderApiService.getOrderDetail(orderId);

      if (result) {
        // 检查权限
        const userRole = app.globalData.userInfo.role;
        const userId = app.globalData.userInfo.id;

        if (userRole === 'CUSTOMER' && result.memberId !== userId) {
          wx.showToast({ title: '无权限查看', icon: 'none' });
          setTimeout(() => {
            wx.navigateBack();
          }, 1500);
          return;
        }

        this.setData({ order: result });
        console.log('订单详情加载成功:', result);
      } else {
        throw new Error('订单不存在');
      }
    } catch (error) {
      console.error('加载订单详情失败:', error);

      // 降级到模拟数据
      this.loadOrderDetailFallback(orderId);
    }
  },

  // 降级加载订单详情（使用模拟数据）
  loadOrderDetailFallback(orderId) {
    const order = app.globalData.orders.find(o => o.id === orderId);

    if (!order) {
      wx.showToast({ title: '订单不存在', icon: 'none' });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
      return;
    }

    // 检查权限
    const userRole = app.globalData.userInfo.role;
    const userId = app.globalData.userInfo.id;

    if (userRole === 'CUSTOMER' && order.userId !== userId) {
      wx.showToast({ title: '无权限查看', icon: 'none' });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
      return;
    }

    this.setData({ order });
  },

  // 更新订单状态
  updateStatus() {
    if (this.data.userRole !== 'CUSTOMER_MANAGER') {
      wx.showToast({ title: '无权限操作', icon: 'none' });
      return;
    }

    const order = this.data.order;
    const actions = [];
    
    if (order.status === 'PENDING') {
      actions.push('确认订单');
      actions.push('输入快递单号');
    } else if (order.status === 'CONFIRMED') {
      actions.push('输入快递单号');
    }
    
    actions.push('取消');

    wx.showActionSheet({
      itemList: actions,
      success: (res) => {
        if (res.tapIndex === actions.length - 1) return; // 取消
        
        if (actions[res.tapIndex] === '确认订单') {
          this.confirmOrder();
        } else if (actions[res.tapIndex] === '输入快递单号') {
          this.inputTrackingNumber();
        }
      }
    });
  },

  // 确认订单
  async confirmOrder() {
    try {
      const orderApiService = require('../../services/orderApiService');
      const result = await orderApiService.updateOrderStatus(this.data.order.id, 'CONFIRMED', '订单已确认');

      if (result) {
        wx.showToast({ title: '订单已确认', icon: 'success' });
        // 重新加载订单详情
        this.loadOrderDetail(this.data.order.id);
      } else {
        throw new Error('确认订单失败');
      }
    } catch (error) {
      console.error('确认订单失败:', error);

      // 降级到模拟操作
      const result = app.updateOrderStatus(this.data.order.id, 'CONFIRMED');
      if (result.success) {
        wx.showToast({ title: '订单已确认', icon: 'success' });
        this.setData({ order: result.data });
      } else {
        wx.showToast({ title: '确认失败', icon: 'none' });
      }
    }
  },

  // 输入快递单号
  inputTrackingNumber() {
    wx.showModal({
      title: '输入快递单号',
      editable: true,
      placeholderText: '请输入快递单号',
      success: async (res) => {
        if (res.confirm && res.content) {
          try {
            const orderApiService = require('../../services/orderApiService');
            const result = await orderApiService.updateOrderStatus(this.data.order.id, 'SHIPPED', `快递单号：${res.content}`);

            if (result) {
              wx.showToast({ title: '状态已更新', icon: 'success' });
              // 重新加载订单详情
              this.loadOrderDetail(this.data.order.id);
            } else {
              throw new Error('更新状态失败');
            }
          } catch (error) {
            console.error('更新订单状态失败:', error);

            // 降级到模拟操作
            const result = app.updateOrderStatus(this.data.order.id, 'SHIPPED', res.content);
            if (result.success) {
              wx.showToast({ title: '状态已更新', icon: 'success' });
              this.setData({ order: result.data });
            } else {
              wx.showToast({ title: '更新失败', icon: 'none' });
            }
          }
        }
      }
    });
  },

  // 查看轨迹
  viewTracking() {
    const order = this.data.order;
    if (!order.trackingNo) {
      wx.showToast({ title: '暂无快递单号', icon: 'none' });
      return;
    }
    
    wx.navigateTo({
      url: `/pages/order/tracking?id=${order.id}&trackingNo=${order.trackingNo}`
    });
  },

  // 联系发货人
  callSender() {
    wx.makePhoneCall({
      phoneNumber: this.data.order.senderPhone,
      fail: () => {
        wx.showToast({ title: '拨号失败', icon: 'none' });
      }
    });
  },

  // 联系收货人
  callReceiver() {
    wx.makePhoneCall({
      phoneNumber: this.data.order.receiverPhone,
      fail: () => {
        wx.showToast({ title: '拨号失败', icon: 'none' });
      }
    });
  },

  // 复制订单号
  copyOrderNo() {
    wx.setClipboardData({
      data: this.data.order.orderNo,
      success: () => {
        wx.showToast({ title: '已复制', icon: 'success' });
      }
    });
  },

  // 复制快递单号
  copyTrackingNo() {
    if (!this.data.order.trackingNo) {
      wx.showToast({ title: '暂无快递单号', icon: 'none' });
      return;
    }
    
    wx.setClipboardData({
      data: this.data.order.trackingNo,
      success: () => {
        wx.showToast({ title: '已复制', icon: 'success' });
      }
    });
  }
});
