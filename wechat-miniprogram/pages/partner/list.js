// pages/partner/list.js
const app = getApp();

Page({
  data: {
    partners: [],
    filteredPartners: [],
    searchKeyword: '',
    selectedType: '',
    selectedStatus: '',
    isLoading: false,
    hasMore: true,
    currentPage: 1,
    pageSize: 10,
    
    // 筛选选项
    typeOptions: [
      { value: '', text: '全部类型' },
      { value: 'CUSTOMER', text: '客户' },
      { value: 'CARRIER', text: '承运商' },
      { value: 'SUPPLIER', text: '供应商' }
    ],
    
    statusOptions: [
      { value: '', text: '全部状态' },
      { value: 'ACTIVE', text: '正常' },
      { value: 'SUSPENDED', text: '暂停' },
      { value: 'BLACKLIST', text: '黑名单' }
    ],
    
    showFilter: false
  },

  onLoad() {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    
    this.loadPartners();
  },

  onShow() {
    // 页面显示时刷新数据
    this.refreshData();
  },

  onPullDownRefresh() {
    this.refreshData();
  },

  onReachBottom() {
    if (this.data.hasMore && !this.data.isLoading) {
      this.loadMorePartners();
    }
  },

  // 刷新数据
  refreshData() {
    this.setData({
      currentPage: 1,
      hasMore: true,
      partners: []
    });
    this.loadPartners();
  },

  // 加载合作伙伴列表
  async loadPartners() {
    if (this.data.isLoading) return;
    
    this.setData({ isLoading: true });
    
    try {
      const params = {
        current: this.data.currentPage,
        size: this.data.pageSize,
        keyword: this.data.searchKeyword,
        partnerType: this.data.selectedType,
        status: this.data.selectedStatus
      };
      
      // 调用API获取合作伙伴列表
      const result = await this.callPartnerListAPI(params);
      
      if (result && result.records) {
        const newPartners = this.data.currentPage === 1 ? 
          result.records : 
          [...this.data.partners, ...result.records];
        
        this.setData({
          partners: newPartners,
          filteredPartners: newPartners,
          hasMore: result.records.length === this.data.pageSize,
          isLoading: false
        });
      } else {
        throw new Error('数据格式错误');
      }
    } catch (error) {
      console.error('加载合作伙伴列表失败:', error);
      
      // 降级到模拟数据
      this.loadPartnersFromMock();
    }
    
    wx.stopPullDownRefresh();
  },

  // 加载更多数据
  loadMorePartners() {
    this.setData({
      currentPage: this.data.currentPage + 1
    });
    this.loadPartners();
  },

  // 调用真实API
  async callPartnerListAPI(params) {
    const request = require('../../utils/request');
    
    try {
      const response = await request.get('/partner/page', params);
      return response.data;
    } catch (error) {
      console.error('API调用失败:', error);
      throw error;
    }
  },

  // 降级到模拟数据
  loadPartnersFromMock() {
    const mockPartners = [
      {
        id: 1,
        partnerCode: 'CUST001',
        partnerName: '北京科技有限公司',
        partnerType: 'CUSTOMER',
        partnerTypeText: '客户',
        contactPerson: '张经理',
        contactPhone: '13800138001',
        status: 'ACTIVE',
        statusText: '正常',
        fullAddress: '北京市朝阳区建国路88号',
        createTime: '2025-01-14 09:00:00'
      },
      {
        id: 2,
        partnerCode: 'CARR001',
        partnerName: '快运物流有限公司',
        partnerType: 'CARRIER',
        partnerTypeText: '承运商',
        contactPerson: '王队长',
        contactPhone: '13800138003',
        status: 'ACTIVE',
        statusText: '正常',
        fullAddress: '广东省深圳市南山区科技园',
        createTime: '2025-01-12 14:15:00'
      }
    ];
    
    this.setData({
      partners: mockPartners,
      filteredPartners: mockPartners,
      isLoading: false,
      hasMore: false
    });
  },

  // 搜索
  onSearchInput(e) {
    const keyword = e.detail.value;
    this.setData({ searchKeyword: keyword });
    
    // 防抖搜索
    clearTimeout(this.searchTimer);
    this.searchTimer = setTimeout(() => {
      this.refreshData();
    }, 500);
  },

  // 清除搜索
  clearSearch() {
    this.setData({ searchKeyword: '' });
    this.refreshData();
  },

  // 显示/隐藏筛选
  toggleFilter() {
    this.setData({
      showFilter: !this.data.showFilter
    });
  },

  // 选择类型
  onTypeChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedType: this.data.typeOptions[index].value
    });
  },

  // 选择状态
  onStatusChange(e) {
    const index = e.detail.value;
    this.setData({
      selectedStatus: this.data.statusOptions[index].value
    });
  },

  // 应用筛选
  applyFilter() {
    this.setData({ showFilter: false });
    this.refreshData();
  },

  // 重置筛选
  resetFilter() {
    this.setData({
      selectedType: '',
      selectedStatus: '',
      searchKeyword: ''
    });
    this.refreshData();
  },

  // 查看详情
  viewDetail(e) {
    const partnerId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/partner/detail?id=${partnerId}`
    });
  },

  // 编辑合作伙伴
  editPartner(e) {
    const partnerId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/partner/edit?id=${partnerId}`
    });
  },

  // 新增合作伙伴
  addPartner() {
    wx.navigateTo({
      url: '/pages/partner/create'
    });
  },

  // 更新状态
  async updateStatus(e) {
    const { id, status } = e.currentTarget.dataset;
    
    const actions = ['暂停', '激活', '加入黑名单'];
    
    wx.showActionSheet({
      itemList: actions,
      success: async (res) => {
        let newStatus = '';
        let reason = '';
        
        switch (res.tapIndex) {
          case 0:
            newStatus = 'SUSPENDED';
            reason = '管理员暂停';
            break;
          case 1:
            newStatus = 'ACTIVE';
            reason = '管理员激活';
            break;
          case 2:
            newStatus = 'BLACKLIST';
            reason = '加入黑名单';
            break;
        }
        
        try {
          await this.callUpdateStatusAPI(id, newStatus, reason);
          wx.showToast({ title: '状态更新成功', icon: 'success' });
          this.refreshData();
        } catch (error) {
          console.error('更新状态失败:', error);
          wx.showToast({ title: '更新失败', icon: 'none' });
        }
      }
    });
  },

  // 调用状态更新API
  async callUpdateStatusAPI(partnerId, status, reason) {
    const request = require('../../utils/request');
    
    try {
      const response = await request.put(`/partner/${partnerId}/status`, {
        status: status,
        reason: reason
      });
      return response.data;
    } catch (error) {
      console.error('状态更新API调用失败:', error);
      throw error;
    }
  },

  // 拨打电话
  makeCall(e) {
    const phone = e.currentTarget.dataset.phone;
    wx.makePhoneCall({
      phoneNumber: phone,
      fail: () => {
        wx.showToast({ title: '拨号失败', icon: 'none' });
      }
    });
  }
});
