// pages/order/order-tracking.js

const app = getApp();
const orderApiService = require('../../services/orderApiService');

Page({
  data: {
    // 搜索关键词
    searchKeyword: '',
    
    // 订单信息
    orderInfo: null,
    
    // 物流轨迹
    trackingList: [],
    
    // 地图相关
    showMap: false,
    mapViewType: 'route', // route: 路线规划, realtime: 实时位置
    mapCenter: {
      longitude: 116.397428,
      latitude: 39.90923
    },
    mapScale: 13,
    mapMarkers: [],
    mapPolyline: [],
    
    // 页面状态
    isLoading: false
  },

  onLoad(options) {
    console.log('订单跟踪页面加载');
    
    // 如果有传入订单ID，直接查询
    if (options.orderId) {
      this.setData({
        searchKeyword: options.orderId
      });
      this.searchOrder();
    }
  },

  /**
   * 搜索输入变化
   */
  onSearchInput(e) {
    this.setData({
      searchKeyword: e.detail.value
    });
  },

  /**
   * 搜索订单
   */
  async searchOrder() {
    const keyword = this.data.searchKeyword.trim();
    if (!keyword) {
      wx.showToast({
        title: '请输入订单号',
        icon: 'none'
      });
      return;
    }

    this.setData({
      isLoading: true,
      orderInfo: null,
      trackingList: []
    });

    try {
      // 查询订单信息
      const orderResult = await orderApiService.getOrderByNumber(keyword);
      
      if (orderResult.success && orderResult.data) {
        const orderInfo = this.formatOrderInfo(orderResult.data);
        
        // 查询物流轨迹
        const trackingResult = await orderApiService.getOrderTracking(orderResult.data.id);
        const trackingList = trackingResult.success ? trackingResult.data : [];
        
        this.setData({
          orderInfo,
          trackingList: this.formatTrackingList(trackingList),
          showMap: true
        });
        
        // 初始化地图
        this.initMap(orderInfo);
        
      } else {
        wx.showToast({
          title: '未找到相关订单',
          icon: 'none'
        });
      }
    } catch (error) {
      console.error('查询订单失败:', error);
      wx.showToast({
        title: '查询失败，请重试',
        icon: 'none'
      });
    } finally {
      this.setData({
        isLoading: false
      });
    }
  },

  /**
   * 格式化订单信息
   */
  formatOrderInfo(order) {
    return {
      id: order.id,
      orderNumber: order.orderNumber,
      statusClass: this.getStatusClass(order.status),
      statusText: this.getStatusText(order.status),
      senderCity: order.senderCity || '未知',
      senderAddress: order.senderAddress || '未知地址',
      senderName: order.senderName || '未知',
      senderPhone: order.senderPhone || '未知',
      receiverCity: order.receiverCity || '未知',
      receiverAddress: order.receiverAddress || '未知地址',
      receiverName: order.receiverName || '未知',
      receiverPhone: order.receiverPhone || '未知',
      cargoInfo: order.cargoInfo || '普通货物',
      amount: order.amount || '0.00',
      createTime: order.createTime || '未知时间'
    };
  },

  /**
   * 格式化物流轨迹
   */
  formatTrackingList(trackingList) {
    return trackingList.map(item => ({
      id: item.id,
      date: this.formatDate(item.createTime),
      time: this.formatTime(item.createTime),
      status: item.status || '状态更新',
      location: item.location || '未知位置',
      description: item.description || '暂无描述',
      operator: item.operator || null
    }));
  },

  /**
   * 获取状态样式类
   */
  getStatusClass(status) {
    const statusMap = {
      0: 'pending',
      1: 'pending',
      2: 'processing',
      3: 'processing',
      4: 'completed',
      5: 'cancelled'
    };
    return statusMap[status] || 'pending';
  },

  /**
   * 获取状态文本
   */
  getStatusText(status) {
    const statusMap = {
      0: '待确认',
      1: '已确认',
      2: '运输中',
      3: '已送达',
      4: '已签收',
      5: '已取消'
    };
    return statusMap[status] || '未知状态';
  },

  /**
   * 格式化日期
   */
  formatDate(dateString) {
    if (!dateString) return '';
    const date = new Date(dateString);
    const month = (date.getMonth() + 1).toString().padStart(2, '0');
    const day = date.getDate().toString().padStart(2, '0');
    return `${month}-${day}`;
  },

  /**
   * 格式化时间
   */
  formatTime(dateString) {
    if (!dateString) return '';
    const date = new Date(dateString);
    const hours = date.getHours().toString().padStart(2, '0');
    const minutes = date.getMinutes().toString().padStart(2, '0');
    return `${hours}:${minutes}`;
  },

  /**
   * 初始化地图
   */
  initMap(orderInfo) {
    // 这里可以根据订单信息设置地图标记和路线
    const markers = [
      {
        id: 1,
        latitude: 39.90923,
        longitude: 116.397428,
        title: '发货地',
        iconPath: '/images/marker-start.png',
        width: 30,
        height: 30
      },
      {
        id: 2,
        latitude: 39.91923,
        longitude: 116.407428,
        title: '收货地',
        iconPath: '/images/marker-end.png',
        width: 30,
        height: 30
      }
    ];

    this.setData({
      mapMarkers: markers,
      mapCenter: {
        longitude: 116.397428,
        latitude: 39.90923
      }
    });
  },

  /**
   * 刷新物流轨迹
   */
  refreshTracking() {
    if (this.data.orderInfo) {
      this.searchOrder();
    }
  },

  /**
   * 切换地图视图
   */
  toggleMapView() {
    const newViewType = this.data.mapViewType === 'route' ? 'realtime' : 'route';
    this.setData({
      mapViewType: newViewType
    });
    
    // 这里可以根据视图类型更新地图显示
    wx.showToast({
      title: `切换到${newViewType === 'route' ? '路线规划' : '实时位置'}`,
      icon: 'none'
    });
  },

  /**
   * 地图标记点击
   */
  onMarkerTap(e) {
    console.log('点击标记:', e.detail.markerId);
  },

  /**
   * 联系发货人
   */
  callSender() {
    const phone = this.data.orderInfo?.senderPhone;
    if (phone && phone !== '未知') {
      wx.makePhoneCall({
        phoneNumber: phone,
        fail: () => {
          wx.showToast({
            title: '拨号失败',
            icon: 'none'
          });
        }
      });
    } else {
      wx.showToast({
        title: '发货人电话不可用',
        icon: 'none'
      });
    }
  },

  /**
   * 联系收货人
   */
  callReceiver() {
    const phone = this.data.orderInfo?.receiverPhone;
    if (phone && phone !== '未知') {
      wx.makePhoneCall({
        phoneNumber: phone,
        fail: () => {
          wx.showToast({
            title: '拨号失败',
            icon: 'none'
          });
        }
      });
    } else {
      wx.showToast({
        title: '收货人电话不可用',
        icon: 'none'
      });
    }
  },

  /**
   * 查看订单详情
   */
  viewOrderDetail() {
    if (this.data.orderInfo) {
      wx.navigateTo({
        url: `/pages/order/order-detail?id=${this.data.orderInfo.id}`
      });
    }
  },

  /**
   * 页面分享
   */
  onShareAppMessage() {
    const orderInfo = this.data.orderInfo;
    if (orderInfo) {
      return {
        title: `订单${orderInfo.orderNumber}的物流信息`,
        path: `/pages/order/order-tracking?orderId=${orderInfo.orderNumber}`
      };
    }
    return {
      title: '物流跟踪',
      path: '/pages/order/order-tracking'
    };
  },

  // 客户经理专用功能
  /**
   * 快递公司选择
   */
  onExpressCompanyChange(e) {
    this.setData({
      expressCompanyIndex: e.detail.value
    });
  },

  /**
   * 快递单号输入
   */
  onExpressNumberChange(e) {
    this.setData({
      expressNumber: e.detail.value
    });
  },

  /**
   * 订单状态选择
   */
  onOrderStatusChange(e) {
    this.setData({
      orderStatusIndex: e.detail.value
    });
  },

  /**
   * 更新订单状态
   */
  async updateOrderStatus() {
    const { orderInfo, expressCompanies, expressCompanyIndex, expressNumber, orderStatusOptions, orderStatusIndex } = this.data;

    if (!orderInfo) {
      wx.showToast({
        title: '请先查询订单',
        icon: 'none'
      });
      return;
    }

    // 验证必填信息
    if (orderStatusIndex >= 2 && !expressNumber) { // 已发货状态需要快递单号
      wx.showToast({
        title: '请输入快递单号',
        icon: 'none'
      });
      return;
    }

    this.setData({ updating: true });

    try {
      const updateData = {
        orderId: orderInfo.id,
        status: orderStatusOptions[orderStatusIndex],
        expressCompany: expressCompanies[expressCompanyIndex],
        expressNumber: expressNumber,
        updateTime: new Date().toISOString()
      };

      console.log('更新订单状态:', updateData);

      // 模拟API调用
      await new Promise(resolve => setTimeout(resolve, 1500));

      // 更新本地数据
      const updatedOrderInfo = {
        ...orderInfo,
        statusText: updateData.status,
        expressCompany: updateData.expressCompany,
        expressNumber: updateData.expressNumber
      };

      this.setData({
        orderInfo: updatedOrderInfo
      });

      wx.showToast({
        title: '更新成功',
        icon: 'success'
      });

      // 重新查询轨迹信息
      this.loadTrackingInfo(orderInfo.orderNumber);

    } catch (error) {
      console.error('更新订单状态失败:', error);
      wx.showToast({
        title: '更新失败',
        icon: 'none'
      });
    } finally {
      this.setData({ updating: false });
    }
  }
});
