// pages/location/detail.js
const app = getApp();

Page({
  data: {
    locationId: null,
    location: null,
    usageStats: null,
    nearbyLocations: [],
    loading: true,
    
    // 地图相关
    mapContext: null,
    markers: [],
    
    // 统计信息
    showStats: false
  },

  onLoad(options) {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    
    if (options.id) {
      this.setData({ locationId: options.id });
      this.loadLocationDetail();
    } else {
      wx.showToast({ title: '参数错误', icon: 'none' });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }
  },

  onReady() {
    // 创建地图上下文
    this.mapContext = wx.createMapContext('locationMap');
  },

  // 加载地点详情
  async loadLocationDetail() {
    this.setData({ loading: true });
    
    try {
      const request = require('../../utils/request');
      const response = await request.get(`/location/${this.data.locationId}/detail`);
      
      if (response.success && response.data) {
        const { location, usageStats, nearbyLocations } = response.data;
        
        this.setData({
          location: location,
          usageStats: usageStats,
          nearbyLocations: nearbyLocations || [],
          loading: false
        });
        
        this.setupMap();
      } else {
        this.loadMockData();
      }
    } catch (error) {
      console.error('加载地点详情失败:', error);
      this.loadMockData();
    }
  },

  // 加载模拟数据
  loadMockData() {
    const mockLocation = {
      id: 1,
      name: '北京总仓',
      type: 'WAREHOUSE',
      typeText: '仓库',
      address: '北京市朝阳区建国路88号',
      fullAddress: '北京市北京市朝阳区建国路88号',
      province: '北京市',
      city: '北京市',
      district: '朝阳区',
      postalCode: '100000',
      longitude: 116.4074,
      latitude: 39.9042,
      contactName: '张三',
      contactPhone: '13800138000',
      businessHoursStart: '08:00:00',
      businessHoursEnd: '18:00:00',
      businessHoursText: '08:00-18:00',
      description: '主要仓库，负责华北地区配送',
      status: 'ACTIVE',
      statusText: '正常',
      createTime: '2025-01-14 09:00:00',
      updateTime: '2025-01-14 15:30:00'
    };
    
    const mockUsageStats = {
      orderCount: 150,
      transportCount: 85,
      recentOrderCount: 45
    };
    
    const mockNearbyLocations = [
      {
        id: 2,
        name: '朝阳配送点',
        type: 'DELIVERY_POINT',
        distance: 2.5,
        longitude: 116.4174,
        latitude: 39.9142
      },
      {
        id: 3,
        name: '建国门中转站',
        type: 'TRANSIT_POINT',
        distance: 3.8,
        longitude: 116.3974,
        latitude: 39.8942
      }
    ];
    
    this.setData({
      location: mockLocation,
      usageStats: mockUsageStats,
      nearbyLocations: mockNearbyLocations,
      loading: false
    });
    
    this.setupMap();
  },

  // 设置地图
  setupMap() {
    if (!this.data.location || !this.data.location.longitude || !this.data.location.latitude) {
      return;
    }
    
    const markers = [{
      id: this.data.location.id,
      latitude: this.data.location.latitude,
      longitude: this.data.location.longitude,
      title: this.data.location.name,
      iconPath: '/images/marker-primary.png',
      width: 40,
      height: 40,
      callout: {
        content: this.data.location.name,
        color: '#333',
        fontSize: 14,
        borderRadius: 8,
        bgColor: '#fff',
        padding: 8,
        display: 'ALWAYS'
      }
    }];
    
    // 添加附近地点标记
    this.data.nearbyLocations.forEach((nearby, index) => {
      if (nearby.longitude && nearby.latitude) {
        markers.push({
          id: nearby.id,
          latitude: nearby.latitude,
          longitude: nearby.longitude,
          title: nearby.name,
          iconPath: '/images/marker-secondary.png',
          width: 30,
          height: 30
        });
      }
    });
    
    this.setData({ markers });
  },

  // 在地图中查看
  viewInMap() {
    if (!this.data.location.longitude || !this.data.location.latitude) {
      wx.showToast({ title: '暂无位置信息', icon: 'none' });
      return;
    }
    
    wx.openLocation({
      latitude: this.data.location.latitude,
      longitude: this.data.location.longitude,
      name: this.data.location.name,
      address: this.data.location.fullAddress,
      scale: 18
    });
  },

  // 拨打电话
  makeCall() {
    if (this.data.location.contactPhone) {
      wx.makePhoneCall({ 
        phoneNumber: this.data.location.contactPhone 
      });
    } else {
      wx.showToast({ title: '暂无联系电话', icon: 'none' });
    }
  },

  // 复制地址
  copyAddress() {
    if (this.data.location.fullAddress) {
      wx.setClipboardData({
        data: this.data.location.fullAddress,
        success: () => {
          wx.showToast({ title: '地址已复制', icon: 'success' });
        }
      });
    }
  },

  // 编辑地点
  editLocation() {
    wx.navigateTo({
      url: `/pages/location/edit?id=${this.data.locationId}`
    });
  },

  // 显示/隐藏统计信息
  toggleStats() {
    this.setData({ showStats: !this.data.showStats });
  },

  // 查看附近地点详情
  viewNearbyDetail(e) {
    const locationId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/location/detail?id=${locationId}`
    });
  },

  // 地图标记点击事件
  onMarkerTap(e) {
    const markerId = e.detail.markerId;
    if (markerId !== this.data.location.id) {
      // 点击的是附近地点
      this.viewNearbyDetail({ currentTarget: { dataset: { id: markerId } } });
    }
  },

  // 获取类型文本
  getTypeText(type) {
    const typeMap = {
      'WAREHOUSE': '仓库',
      'DISTRIBUTION_CENTER': '配送中心',
      'PICKUP_POINT': '取货点',
      'DELIVERY_POINT': '送货点',
      'TRANSIT_POINT': '中转点',
      'CUSTOMER_LOCATION': '客户地址'
    };
    return typeMap[type] || '未知';
  },

  // 获取状态文本
  getStatusText(status) {
    const statusMap = {
      'ACTIVE': '正常',
      'INACTIVE': '停用',
      'MAINTENANCE': '维护中',
      'CLOSED': '已关闭'
    };
    return statusMap[status] || '未知';
  },

  // 格式化距离
  formatDistance(distance) {
    if (!distance) return '';
    if (distance < 1) {
      return (distance * 1000).toFixed(0) + 'm';
    } else {
      return distance.toFixed(1) + 'km';
    }
  },

  // 检查是否在营业时间内
  isBusinessHours() {
    if (!this.data.location.businessHoursStart || !this.data.location.businessHoursEnd) {
      return true; // 24小时营业
    }
    
    const now = new Date();
    const currentTime = now.getHours() * 100 + now.getMinutes();
    
    const startTime = parseInt(this.data.location.businessHoursStart.replace(':', ''));
    const endTime = parseInt(this.data.location.businessHoursEnd.replace(':', ''));
    
    return currentTime >= startTime && currentTime <= endTime;
  },

  // 分享地点
  onShareAppMessage() {
    return {
      title: `地点信息 - ${this.data.location.name}`,
      path: `/pages/location/detail?id=${this.data.locationId}`,
      imageUrl: '/images/share-location.png'
    };
  }
});
