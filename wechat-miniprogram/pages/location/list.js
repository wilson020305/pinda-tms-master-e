// pages/location/list.js
const app = getApp();

Page({
  data: {
    locations: [],
    loading: true,
    refreshing: false,
    hasMore: true,
    
    // 查询条件
    queryParams: {
      current: 1,
      size: 10,
      keyword: '',
      type: '',
      province: '',
      city: '',
      status: 'ACTIVE'
    },
    
    // 筛选选项
    typeOptions: [
      { value: '', text: '全部类型' },
      { value: 'WAREHOUSE', text: '仓库' },
      { value: 'DISTRIBUTION_CENTER', text: '配送中心' },
      { value: 'PICKUP_POINT', text: '取货点' },
      { value: 'DELIVERY_POINT', text: '送货点' },
      { value: 'TRANSIT_POINT', text: '中转点' },
      { value: 'CUSTOMER_LOCATION', text: '客户地址' }
    ],
    
    statusOptions: [
      { value: '', text: '全部状态' },
      { value: 'ACTIVE', text: '正常' },
      { value: 'INACTIVE', text: '停用' },
      { value: 'MAINTENANCE', text: '维护中' },
      { value: 'CLOSED', text: '已关闭' }
    ],
    
    // 搜索和筛选
    showFilter: false,
    searchKeyword: '',
    selectedType: '',
    selectedStatus: 'ACTIVE',
    
    // 地理位置
    userLocation: null,
    showNearby: false
  },

  onLoad(options) {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    
    // 处理页面参数
    if (options.type) {
      this.setData({
        'queryParams.type': options.type,
        selectedType: options.type
      });
    }
    
    this.loadLocationList();
    this.getUserLocation();
  },

  onShow() {
    // 页面显示时刷新数据
    this.refreshLocationList();
  },

  onPullDownRefresh() {
    this.refreshLocationList();
  },

  onReachBottom() {
    if (this.data.hasMore && !this.data.loading) {
      this.loadMoreLocations();
    }
  },

  // 获取用户位置
  getUserLocation() {
    wx.getLocation({
      type: 'gcj02',
      success: (res) => {
        this.setData({
          userLocation: {
            longitude: res.longitude,
            latitude: res.latitude
          }
        });
      },
      fail: (err) => {
        console.log('获取位置失败:', err);
      }
    });
  },

  // 加载地点列表
  async loadLocationList() {
    this.setData({ loading: true });
    
    try {
      const request = require('../../utils/request');
      const response = await request.post('/location/page/advanced', this.data.queryParams);
      
      if (response.success) {
        this.setData({
          locations: response.data.records || [],
          hasMore: response.data.current < response.data.pages,
          loading: false
        });
      } else {
        this.loadMockData();
      }
    } catch (error) {
      console.error('加载地点列表失败:', error);
      this.loadMockData();
    }
    
    wx.stopPullDownRefresh();
  },

  // 加载更多地点
  async loadMoreLocations() {
    if (!this.data.hasMore || this.data.loading) return;
    
    this.setData({ loading: true });
    
    try {
      const queryParams = {
        ...this.data.queryParams,
        current: this.data.queryParams.current + 1
      };
      
      const request = require('../../utils/request');
      const response = await request.post('/location/page/advanced', queryParams);
      
      if (response.success) {
        this.setData({
          locations: [...this.data.locations, ...response.data.records],
          'queryParams.current': queryParams.current,
          hasMore: response.data.current < response.data.pages,
          loading: false
        });
      }
    } catch (error) {
      console.error('加载更多地点失败:', error);
      this.setData({ loading: false });
    }
  },

  // 刷新地点列表
  async refreshLocationList() {
    this.setData({
      'queryParams.current': 1,
      refreshing: true
    });
    
    await this.loadLocationList();
    this.setData({ refreshing: false });
  },

  // 加载模拟数据
  loadMockData() {
    const mockLocations = [
      {
        id: 1,
        name: '北京总仓',
        type: 'WAREHOUSE',
        typeText: '仓库',
        address: '北京市朝阳区建国路88号',
        fullAddress: '北京市北京市朝阳区建国路88号',
        province: '北京市',
        city: '北京市',
        district: '朝阳区',
        longitude: 116.4074,
        latitude: 39.9042,
        contactName: '张三',
        contactPhone: '13800138000',
        status: 'ACTIVE',
        statusText: '正常',
        businessHoursText: '08:00-18:00',
        distance: 2.5
      },
      {
        id: 2,
        name: '上海配送中心',
        type: 'DISTRIBUTION_CENTER',
        typeText: '配送中心',
        address: '上海市浦东新区陆家嘴环路1000号',
        fullAddress: '上海市上海市浦东新区陆家嘴环路1000号',
        province: '上海市',
        city: '上海市',
        district: '浦东新区',
        longitude: 121.4737,
        latitude: 31.2304,
        contactName: '李四',
        contactPhone: '13900139000',
        status: 'ACTIVE',
        statusText: '正常',
        businessHoursText: '24小时',
        distance: 8.3
      }
    ];
    
    this.setData({
      locations: mockLocations,
      loading: false,
      hasMore: false
    });
  },

  // 搜索地点
  onSearchInput(e) {
    this.setData({ searchKeyword: e.detail.value });
  },

  onSearchConfirm() {
    this.setData({
      'queryParams.keyword': this.data.searchKeyword,
      'queryParams.current': 1
    });
    this.loadLocationList();
  },

  onSearchClear() {
    this.setData({
      searchKeyword: '',
      'queryParams.keyword': '',
      'queryParams.current': 1
    });
    this.loadLocationList();
  },

  // 显示/隐藏筛选
  toggleFilter() {
    this.setData({ showFilter: !this.data.showFilter });
  },

  // 类型筛选
  onTypeChange(e) {
    const index = e.detail.value;
    const selectedType = this.data.typeOptions[index].value;
    this.setData({
      selectedType: selectedType,
      'queryParams.type': selectedType
    });
  },

  // 状态筛选
  onStatusChange(e) {
    const index = e.detail.value;
    const selectedStatus = this.data.statusOptions[index].value;
    this.setData({
      selectedStatus: selectedStatus,
      'queryParams.status': selectedStatus
    });
  },

  // 应用筛选
  applyFilter() {
    this.setData({
      'queryParams.current': 1,
      showFilter: false
    });
    this.loadLocationList();
  },

  // 重置筛选
  resetFilter() {
    this.setData({
      selectedType: '',
      selectedStatus: 'ACTIVE',
      'queryParams.type': '',
      'queryParams.status': 'ACTIVE',
      'queryParams.current': 1,
      showFilter: false
    });
    this.loadLocationList();
  },

  // 查看地点详情
  viewLocationDetail(e) {
    const locationId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/location/detail?id=${locationId}`
    });
  },

  // 在地图中查看
  viewInMap(e) {
    const { longitude, latitude, name } = e.currentTarget.dataset;
    wx.openLocation({
      latitude: parseFloat(latitude),
      longitude: parseFloat(longitude),
      name: name,
      scale: 18
    });
  },

  // 拨打电话
  makeCall(e) {
    const phone = e.currentTarget.dataset.phone;
    if (phone) {
      wx.makePhoneCall({ phoneNumber: phone });
    } else {
      wx.showToast({ title: '暂无联系电话', icon: 'none' });
    }
  },

  // 查看附近地点
  async viewNearbyLocations() {
    if (!this.data.userLocation) {
      wx.showToast({ title: '请先获取位置信息', icon: 'none' });
      return;
    }
    
    try {
      const request = require('../../utils/request');
      const response = await request.get('/location/nearby', {
        longitude: this.data.userLocation.longitude,
        latitude: this.data.userLocation.latitude,
        radius: 10,
        status: 'ACTIVE',
        limit: 20
      });
      
      if (response.success) {
        this.setData({
          locations: response.data,
          showNearby: true
        });
      }
    } catch (error) {
      console.error('查看附近地点失败:', error);
      wx.showToast({ title: '查询失败', icon: 'none' });
    }
  },

  // 创建新地点
  createLocation() {
    wx.navigateTo({
      url: '/pages/location/create'
    });
  },

  // 编辑地点
  editLocation(e) {
    const locationId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/location/edit?id=${locationId}`
    });
  },

  // 获取类型文本
  getTypeText(type) {
    const option = this.data.typeOptions.find(item => item.value === type);
    return option ? option.text : '未知';
  },

  // 获取状态文本
  getStatusText(status) {
    const option = this.data.statusOptions.find(item => item.value === status);
    return option ? option.text : '未知';
  },

  // 格式化距离
  formatDistance(distance) {
    if (!distance) return '';
    if (distance < 1) {
      return (distance * 1000).toFixed(0) + 'm';
    } else {
      return distance.toFixed(1) + 'km';
    }
  }
});
