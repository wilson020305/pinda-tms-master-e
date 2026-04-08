// pages/order/order-detail.js

const app = getApp();
const orderApiService = require('../../services/orderApiService');
const permission = require('../../utils/permission');

Page({
  data: {
    // 订单ID
    orderId: '',
    // 订单信息
    orderInfo: null,
    // 页面状态
    isLoading: true,
    isUpdating: false,
    // 用户角色
    userRole: '',
    // 权限控制
    canEditOrder: false,
    // 订单状态配置
    statusConfig: {
      'PENDING': { text: '待处理', color: '#ff9500', icon: 'clock' },
      'CONFIRMED': { text: '已确认', color: '#007aff', icon: 'check' },
      'PICKED_UP': { text: '已取件', color: '#34c759', icon: 'truck' },
      'IN_TRANSIT': { text: '运输中', color: '#5856d6', icon: 'car' },
      'DELIVERED': { text: '已送达', color: '#28a745', icon: 'home' },
      'COMPLETED': { text: '已完成', color: '#28a745', icon: 'check-circle' },
      'CANCELLED': { text: '已取消', color: '#ff3b30', icon: 'close-circle' }
    },
    // 操作按钮配置
    actionButtons: [],
    // 物流轨迹
    logisticsTrail: [],
    // 是否显示物流轨迹
    showLogistics: false
  },

  onLoad(options) {
    console.log('订单详情页面加载', options);
    this.setData({
      orderId: options.id || ''
    });
    
    if (this.data.orderId) {
      this.initPage();
    } else {
      wx.showToast({
        title: '订单ID无效',
        icon: 'none'
      });
      wx.navigateBack();
    }
  },

  onShow() {
    // 检查权限
    this.checkPermission();
  },

  /**
   * 初始化页面
   */
  async initPage() {
    try {
      this.setData({ isLoading: true });
      
      // 设置导航栏标题
      wx.setNavigationBarTitle({
        title: '订单详情'
      });
      
      // 获取用户角色
      this.getUserRole();
      
      // 加载订单详情
      await this.loadOrderDetail();
      
      // 加载物流轨迹
      await this.loadLogisticsTrail();
      
      // 配置操作按钮
      this.configureActionButtons();
      
    } catch (error) {
      console.error('页面初始化失败:', error);
      wx.showToast({
        title: '页面加载失败',
        icon: 'none'
      });
    } finally {
      this.setData({ isLoading: false });
    }
  },

  /**
   * 检查页面访问权限
   */
  checkPermission() {
    // 检查查看订单详情权限
    permission.validateFeatureAccess('view_order_detail', 
      () => {
        console.log('有权限访问订单详情功能');
      },
      () => {
        wx.showToast({
          title: '权限不足',
          icon: 'none'
        });
        wx.navigateBack();
      }
    );

    // 检查编辑订单权限
    permission.validateFeatureAccess('edit_order', 
      () => {
        this.setData({ canEditOrder: true });
      },
      () => {
        this.setData({ canEditOrder: false });
      }
    );
  },

  /**
   * 获取用户角色
   */
  getUserRole() {
    const userInfo = app.globalData.userInfo;
    if (userInfo && userInfo.role) {
      this.setData({
        userRole: userInfo.role
      });
    }
  },

  /**
   * 加载订单详情
   */
  async loadOrderDetail() {
    try {
      // 调用新的订单API服务
      const orderInfo = await orderApiService.getOrderDetail(this.data.orderId);
      
      if (orderInfo) {
        this.setData({
          orderInfo: orderInfo
        });
      } else {
        throw new Error('获取订单详情失败');
      }
      
    } catch (error) {
      console.error('加载订单详情失败:', error);
      
      // 尝试从本地存储获取
      this.loadOrderFromLocal();
    }
  },

  /**
   * 从本地存储加载订单信息
   */
  loadOrderFromLocal() {
    try {
      const localOrders = wx.getStorageSync('localOrders') || [];
      const order = localOrders.find(o => o.id === this.data.orderId || o.orderId === this.data.orderId);
      
      if (order) {
        this.setData({
          orderInfo: order
        });
        console.log('从本地存储加载订单信息成功');
      } else {
        throw new Error('本地未找到订单信息');
      }
      
    } catch (error) {
      console.error('从本地加载订单失败:', error);
      wx.showToast({
        title: '订单信息不存在',
        icon: 'none'
      });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }
  },

  /**
   * 加载物流轨迹
   */
  async loadLogisticsTrail() {
    try {
      // 尝试从订单信息中获取物流轨迹
      if (this.data.orderInfo && this.data.orderInfo.logisticsTrail) {
        this.setData({
          logisticsTrail: this.data.orderInfo.logisticsTrail
        });
        return;
      }
      
      // 如果没有物流轨迹信息，生成模拟轨迹
      this.generateMockLogisticsTrail();
      
    } catch (error) {
      console.error('加载物流轨迹失败:', error);
      // 生成模拟物流轨迹
      this.generateMockLogisticsTrail();
    }
  },

  /**
   * 生成模拟物流轨迹
   */
  generateMockLogisticsTrail() {
    const { orderInfo } = this.data;
    if (!orderInfo) return;
    
    const now = new Date();
    const createTime = new Date(orderInfo.createTime);
    
    const mockTrail = [
      {
        time: orderInfo.createTime,
        status: 'PENDING',
        description: '订单已创建，等待确认',
        location: orderInfo.senderAddress?.fullAddress || '发货地址'
      }
    ];
    
    // 根据订单状态添加轨迹
    if (orderInfo.status !== 'PENDING') {
      mockTrail.push({
        time: new Date(createTime.getTime() + 30 * 60 * 1000).toISOString(),
        status: 'CONFIRMED',
        description: '订单已确认，准备取件',
        location: orderInfo.senderAddress?.fullAddress || '发货地址'
      });
    }
    
    if (['PICKED_UP', 'IN_TRANSIT', 'DELIVERED', 'COMPLETED'].includes(orderInfo.status)) {
      mockTrail.push({
        time: new Date(createTime.getTime() + 2 * 60 * 60 * 1000).toISOString(),
        status: 'PICKED_UP',
        description: '货物已取件，开始运输',
        location: orderInfo.senderAddress?.fullAddress || '发货地址'
      });
    }
    
    if (['IN_TRANSIT', 'DELIVERED', 'COMPLETED'].includes(orderInfo.status)) {
      mockTrail.push({
        time: new Date(createTime.getTime() + 4 * 60 * 60 * 1000).toISOString(),
        status: 'IN_TRANSIT',
        description: '货物运输中',
        location: '运输途中'
      });
    }
    
    if (['DELIVERED', 'COMPLETED'].includes(orderInfo.status)) {
      mockTrail.push({
        time: new Date(createTime.getTime() + 6 * 60 * 60 * 1000).toISOString(),
        status: 'DELIVERED',
        description: '货物已送达',
        location: orderInfo.receiverAddress?.fullAddress || '收货地址'
      });
    }
    
    if (orderInfo.status === 'COMPLETED') {
      mockTrail.push({
        time: new Date(createTime.getTime() + 8 * 60 * 60 * 1000).toISOString(),
        status: 'COMPLETED',
        description: '订单已完成',
        location: orderInfo.receiverAddress?.fullAddress || '收货地址'
      });
    }
    
    this.setData({
      logisticsTrail: mockTrail
    });
  },

  /**
   * 配置操作按钮
   */
  configureActionButtons() {
    const { orderInfo, userRole } = this.data;
    if (!orderInfo) return;
    
    const buttons = [];
    
    // 根据用户角色和订单状态配置按钮
    if (userRole === 'CUSTOMER_MANAGER') {
      // 客户经理可以修改订单状态
      if (orderInfo.status === 'PENDING') {
        buttons.push({
          text: '确认订单',
          type: 'primary',
          action: 'confirmOrder'
        });
      }
      
      if (orderInfo.status === 'CONFIRMED') {
        buttons.push({
          text: '开始取件',
          type: 'primary',
          action: 'startPickup'
        });
      }
      
      if (orderInfo.status === 'PICKED_UP') {
        buttons.push({
          text: '开始运输',
          type: 'primary',
          action: 'startTransit'
        });
      }
      
      if (orderInfo.status === 'IN_TRANSIT') {
        buttons.push({
          text: '确认送达',
          type: 'primary',
          action: 'confirmDelivery'
        });
      }
      
      if (orderInfo.status === 'DELIVERED') {
        buttons.push({
          text: '完成订单',
          type: 'primary',
          action: 'completeOrder'
        });
      }
    }
    
    // 所有用户都可以取消订单（在特定状态下）
    if (['PENDING', 'CONFIRMED'].includes(orderInfo.status)) {
      buttons.push({
        text: '取消订单',
        type: 'default',
        action: 'cancelOrder'
      });
    }
    
    // 添加联系按钮
    buttons.push({
      text: '联系客服',
      type: 'default',
      action: 'contactService'
    });
    
    this.setData({
      actionButtons: buttons
    });
  },

  /**
   * 处理操作按钮点击
   */
  handleActionClick(e) {
    const { action } = e.currentTarget.dataset;
    
    switch (action) {
      case 'confirmOrder':
        this.confirmOrder();
        break;
      case 'startPickup':
        this.startPickup();
        break;
      case 'startTransit':
        this.startTransit();
        break;
      case 'confirmDelivery':
        this.confirmDelivery();
        break;
      case 'completeOrder':
        this.completeOrder();
        break;
      case 'cancelOrder':
        this.cancelOrder();
        break;
      case 'contactService':
        this.contactService();
        break;
      default:
        console.log('未知操作:', action);
    }
  },

  /**
   * 确认订单
   */
  async confirmOrder() {
    await this.updateOrderStatus('CONFIRMED', '订单已确认');
  },

  /**
   * 开始取件
   */
  async startPickup() {
    await this.updateOrderStatus('PICKED_UP', '货物已取件');
  },

  /**
   * 开始运输
   */
  async startTransit() {
    await this.updateOrderStatus('IN_TRANSIT', '货物运输中');
  },

  /**
   * 确认送达
   */
  async confirmDelivery() {
    await this.updateOrderStatus('DELIVERED', '货物已送达');
  },

  /**
   * 完成订单
   */
  async completeOrder() {
    await this.updateOrderStatus('COMPLETED', '订单已完成');
  },

  /**
   * 取消订单
   */
  async cancelOrder() {
    wx.showModal({
      title: '确认取消',
      content: '确定要取消这个订单吗？',
      success: async (res) => {
        if (res.confirm) {
          await this.updateOrderStatus('CANCELLED', '订单已取消');
        }
      }
    });
  },

  /**
   * 更新订单状态
   */
  async updateOrderStatus(newStatus, description) {
    try {
      this.setData({ isUpdating: true });
      
      // 调用新的订单API服务
      const updatedOrder = await orderApiService.updateOrderStatus(this.data.orderId, newStatus, description);
      
      if (updatedOrder) {
        // 更新本地订单信息
        this.setData({
          'orderInfo.status': newStatus,
          orderInfo: updatedOrder
        });
        
        // 更新本地存储
        this.updateLocalOrderStatus(newStatus);
        
        // 重新配置操作按钮
        this.configureActionButtons();
        
        // 重新加载物流轨迹
        await this.loadLogisticsTrail();
        
        wx.showToast({
          title: '状态更新成功',
          icon: 'success'
        });
        
      } else {
        throw new Error('状态更新失败');
      }
      
    } catch (error) {
      console.error('更新订单状态失败:', error);
      wx.showToast({
        title: '状态更新失败',
        icon: 'none'
      });
    } finally {
      this.setData({ isUpdating: false });
    }
  },

  /**
   * 更新本地存储的订单状态
   */
  updateLocalOrderStatus(newStatus) {
    try {
      const localOrders = wx.getStorageSync('localOrders') || [];
      const orderIndex = localOrders.findIndex(o => 
        o.id === this.data.orderId || o.orderId === this.data.orderId
      );
      
      if (orderIndex !== -1) {
        localOrders[orderIndex].status = newStatus;
        wx.setStorageSync('localOrders', localOrders);
      }
    } catch (error) {
      console.error('更新本地订单状态失败:', error);
    }
  },

  /**
   * 联系客服
   */
  contactService() {
    wx.showModal({
      title: '联系客服',
      content: '客服电话：400-123-4567\n工作时间：9:00-18:00',
      showCancel: false,
      confirmText: '知道了'
    });
  },

  /**
   * 切换物流轨迹显示
   */
  toggleLogistics() {
    this.setData({
      showLogistics: !this.data.showLogistics
    });
  },

  /**
   * 复制订单号
   */
  copyOrderId() {
    wx.setClipboardData({
      data: this.data.orderId,
      success: () => {
        wx.showToast({
          title: '订单号已复制',
          icon: 'success'
        });
      }
    });
  },

  /**
   * 拨打电话
   */
  makePhoneCall(e) {
    const { phone, type } = e.currentTarget.dataset;
    if (phone) {
      wx.makePhoneCall({
        phoneNumber: phone,
        success: () => {
          console.log('拨打电话成功');
        },
        fail: () => {
          wx.showToast({
            title: '拨打电话失败',
            icon: 'none'
          });
        }
      });
    }
  },

  /**
   * 查看地图
   */
  viewMap() {
    const { orderInfo } = this.data;
    if (!orderInfo) return;
    
    // 这里可以跳转到地图页面或打开微信内置地图
    wx.showToast({
      title: '地图功能开发中',
      icon: 'none'
    });
  },

  /**
   * 编辑订单
   */
  editOrder() {
    permission.validateFeatureAccess('edit_order', 
      () => {
        wx.navigateTo({
          url: `/pages/order/order-edit?id=${this.data.orderId}`
        });
      },
      () => {
        wx.showToast({
          title: '权限不足',
          icon: 'none'
        });
      }
    );
  },

  /**
   * 返回上一页
   */
  goBack() {
    wx.navigateBack();
  }
});