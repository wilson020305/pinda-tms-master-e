// pages/order/tracking.js
const app = getApp();

Page({
  data: {
    order: null,
    trackingNo: '',
    trackingData: [],
    mapData: {
      latitude: 39.908823,
      longitude: 116.397470,
      markers: [],
      polyline: []
    }
  },

  onLoad(options) {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }

    if (options.id && options.trackingNo) {
      this.setData({ trackingNo: options.trackingNo });
      this.loadOrderDetail(options.id);
      this.loadTrackingData(options.trackingNo);
    }
  },

  // 加载订单详情
  loadOrderDetail(orderId) {
    const order = app.globalData.orders.find(o => o.id === orderId);
    if (order) {
      this.setData({ order });
    }
  },

  // 加载轨迹数据（模拟数据）
  loadTrackingData(trackingNo) {
    // 模拟物流轨迹数据
    const mockTrackingData = [
      {
        time: '2025-01-18 14:30:00',
        location: '北京市朝阳区',
        status: '已揽收',
        description: '快件已被 [北京朝阳营业部] 揽收'
      },
      {
        time: '2025-01-18 16:45:00',
        location: '北京分拣中心',
        status: '运输中',
        description: '快件已到达 [北京分拣中心]'
      },
      {
        time: '2025-01-18 20:15:00',
        location: '北京分拣中心',
        status: '运输中',
        description: '快件已从 [北京分拣中心] 发出，下一站 [上海分拣中心]'
      },
      {
        time: '2025-01-19 08:30:00',
        location: '上海分拣中心',
        status: '运输中',
        description: '快件已到达 [上海分拣中心]'
      },
      {
        time: '2025-01-19 10:20:00',
        location: '上海浦东营业部',
        status: '派送中',
        description: '快件已到达 [上海浦东营业部]，正在安排派送'
      }
    ];

    // 模拟地图轨迹点
    const mockMapData = {
      latitude: 39.908823,
      longitude: 116.397470,
      markers: [
        {
          id: 1,
          latitude: 39.908823,
          longitude: 116.397470,
          title: '发货地点',
          iconPath: '/images/marker-start.png',
          width: 30,
          height: 30
        },
        {
          id: 2,
          latitude: 39.915,
          longitude: 116.404,
          title: '北京分拣中心',
          iconPath: '/images/marker-transit.png',
          width: 25,
          height: 25
        },
        {
          id: 3,
          latitude: 31.230416,
          longitude: 121.473701,
          title: '上海分拣中心',
          iconPath: '/images/marker-transit.png',
          width: 25,
          height: 25
        },
        {
          id: 4,
          latitude: 31.221,
          longitude: 121.501,
          title: '收货地点',
          iconPath: '/images/marker-end.png',
          width: 30,
          height: 30
        }
      ],
      polyline: [
        {
          points: [
            { latitude: 39.908823, longitude: 116.397470 },
            { latitude: 39.915, longitude: 116.404 },
            { latitude: 31.230416, longitude: 121.473701 },
            { latitude: 31.221, longitude: 121.501 }
          ],
          color: '#1890ff',
          width: 4,
          dottedLine: false
        }
      ]
    };

    this.setData({
      trackingData: mockTrackingData,
      mapData: mockMapData
    });
  },

  // 复制快递单号
  copyTrackingNo() {
    wx.setClipboardData({
      data: this.data.trackingNo,
      success: () => {
        wx.showToast({ title: '已复制', icon: 'success' });
      }
    });
  },

  // 刷新轨迹
  refreshTracking() {
    wx.showLoading({ title: '刷新中...' });
    
    setTimeout(() => {
      wx.hideLoading();
      wx.showToast({ title: '已是最新状态', icon: 'success' });
    }, 1000);
  },

  // 联系客服
  contactService() {
    wx.showModal({
      title: '联系客服',
      content: '客服电话：400-123-4567\n工作时间：9:00-18:00',
      showCancel: true,
      cancelText: '取消',
      confirmText: '拨打电话',
      success: (res) => {
        if (res.confirm) {
          wx.makePhoneCall({
            phoneNumber: '400-123-4567',
            fail: () => {
              wx.showToast({ title: '拨号失败', icon: 'none' });
            }
          });
        }
      }
    });
  },

  // 查看订单详情
  viewOrderDetail() {
    if (this.data.order) {
      wx.navigateTo({
        url: `/pages/order/detail?id=${this.data.order.id}`
      });
    }
  }
});
