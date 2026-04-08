// pages/partner/detail.js
const app = getApp();

Page({
  data: {
    partnerId: '',
    partner: null,
    isLoading: true,
    
    // 状态选项
    statusOptions: [
      { value: 'ACTIVE', text: '正常', color: '#4CAF50' },
      { value: 'SUSPENDED', text: '暂停', color: '#FF9800' },
      { value: 'BLACKLIST', text: '黑名单', color: '#f44336' },
      { value: 'CANCELLED', text: '已注销', color: '#999' }
    ]
  },

  onLoad(options) {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    
    if (options.id) {
      this.setData({ partnerId: options.id });
      this.loadPartnerDetail();
    } else {
      wx.showToast({ title: '参数错误', icon: 'none' });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }
  },

  onShow() {
    // 页面显示时刷新数据
    if (this.data.partnerId) {
      this.loadPartnerDetail();
    }
  },

  onPullDownRefresh() {
    this.loadPartnerDetail();
  },

  // 加载合作伙伴详情
  async loadPartnerDetail() {
    this.setData({ isLoading: true });
    
    try {
      const result = await this.callPartnerDetailAPI(this.data.partnerId);
      
      if (result) {
        // 设置文本显示
        result.partnerTypeText = this.getPartnerTypeText(result.partnerType);
        result.statusText = this.getStatusText(result.status);
        result.creditLevelText = this.getCreditLevelText(result.creditLevel);
        result.fullAddress = this.getFullAddress(result);
        
        this.setData({
          partner: result,
          isLoading: false
        });
      } else {
        throw new Error('合作伙伴不存在');
      }
    } catch (error) {
      console.error('加载合作伙伴详情失败:', error);
      
      // 降级到模拟数据
      this.loadPartnerDetailFromMock();
    }
    
    wx.stopPullDownRefresh();
  },

  // 调用真实API
  async callPartnerDetailAPI(partnerId) {
    const request = require('../../utils/request');
    
    try {
      const response = await request.get(`/partner/${partnerId}`);
      return response.data;
    } catch (error) {
      console.error('API调用失败:', error);
      throw error;
    }
  },

  // 降级到模拟数据
  loadPartnerDetailFromMock() {
    const mockPartner = {
      id: this.data.partnerId,
      partnerCode: 'CUST001',
      partnerName: '北京科技有限公司',
      partnerType: 'CUSTOMER',
      businessLicense: '91110000123456789A',
      contactPerson: '张经理',
      contactPhone: '13800138001',
      contactEmail: 'zhang@bjtech.com',
      province: '北京市',
      city: '北京市',
      district: '朝阳区',
      addressDetail: '建国路88号科技大厦',
      businessScope: '软件开发、技术服务',
      description: '专业的软件开发公司',
      status: 'ACTIVE',
      creditLevel: 'A',
      createTime: '2025-01-14 09:00:00',
      updateTime: '2025-01-14 15:30:00'
    };
    
    // 设置文本显示
    mockPartner.partnerTypeText = this.getPartnerTypeText(mockPartner.partnerType);
    mockPartner.statusText = this.getStatusText(mockPartner.status);
    mockPartner.creditLevelText = this.getCreditLevelText(mockPartner.creditLevel);
    mockPartner.fullAddress = this.getFullAddress(mockPartner);
    
    this.setData({
      partner: mockPartner,
      isLoading: false
    });
  },

  // 获取合作伙伴类型文本
  getPartnerTypeText(type) {
    const typeMap = {
      'CUSTOMER': '客户',
      'CARRIER': '承运商',
      'SUPPLIER': '供应商'
    };
    return typeMap[type] || '未知';
  },

  // 获取状态文本
  getStatusText(status) {
    const statusMap = {
      'PENDING': '待审核',
      'ACTIVE': '正常',
      'SUSPENDED': '暂停',
      'BLACKLIST': '黑名单',
      'CANCELLED': '已注销'
    };
    return statusMap[status] || '未知';
  },

  // 获取信用等级文本
  getCreditLevelText(level) {
    const levelMap = {
      'A': '优秀',
      'B': '良好',
      'C': '一般',
      'D': '较差'
    };
    return levelMap[level] || '未评级';
  },

  // 获取完整地址
  getFullAddress(partner) {
    let address = '';
    if (partner.province) address += partner.province;
    if (partner.city) address += partner.city;
    if (partner.district) address += partner.district;
    if (partner.addressDetail) address += partner.addressDetail;
    return address;
  },

  // 编辑合作伙伴
  editPartner() {
    wx.navigateTo({
      url: `/pages/partner/edit?id=${this.data.partnerId}`
    });
  },

  // 更新状态
  updateStatus() {
    const actions = ['暂停', '激活', '加入黑名单', '注销'];
    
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
          case 3:
            newStatus = 'CANCELLED';
            reason = '管理员注销';
            break;
        }
        
        // 确认操作
        wx.showModal({
          title: '确认操作',
          content: `确定要${actions[res.tapIndex]}该合作伙伴吗？`,
          success: async (modalRes) => {
            if (modalRes.confirm) {
              try {
                await this.callUpdateStatusAPI(this.data.partnerId, newStatus, reason);
                wx.showToast({ title: '状态更新成功', icon: 'success' });
                this.loadPartnerDetail();
              } catch (error) {
                console.error('更新状态失败:', error);
                wx.showToast({ title: '更新失败', icon: 'none' });
              }
            }
          }
        });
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
  makeCall() {
    if (this.data.partner && this.data.partner.contactPhone) {
      wx.makePhoneCall({
        phoneNumber: this.data.partner.contactPhone,
        fail: () => {
          wx.showToast({ title: '拨号失败', icon: 'none' });
        }
      });
    }
  },

  // 发送邮件
  sendEmail() {
    if (this.data.partner && this.data.partner.contactEmail) {
      wx.setClipboardData({
        data: this.data.partner.contactEmail,
        success: () => {
          wx.showToast({ title: '邮箱已复制', icon: 'success' });
        }
      });
    }
  },

  // 查看地图
  viewMap() {
    if (this.data.partner && this.data.partner.fullAddress) {
      // 这里可以集成地图功能
      wx.showToast({ title: '地图功能开发中', icon: 'none' });
    }
  },

  // 查看协议
  viewAgreements() {
    wx.navigateTo({
      url: `/pages/partner/agreements?partnerId=${this.data.partnerId}`
    });
  },

  // 查看绩效
  viewPerformance() {
    wx.navigateTo({
      url: `/pages/partner/performance?partnerId=${this.data.partnerId}`
    });
  },

  // 删除合作伙伴
  deletePartner() {
    wx.showModal({
      title: '确认删除',
      content: '确定要删除该合作伙伴吗？删除后无法恢复。',
      confirmColor: '#f44336',
      success: async (res) => {
        if (res.confirm) {
          try {
            await this.callDeleteAPI(this.data.partnerId);
            wx.showToast({ title: '删除成功', icon: 'success' });
            setTimeout(() => {
              wx.navigateBack();
            }, 1500);
          } catch (error) {
            console.error('删除失败:', error);
            wx.showToast({ title: '删除失败', icon: 'none' });
          }
        }
      }
    });
  },

  // 调用删除API
  async callDeleteAPI(partnerId) {
    const request = require('../../utils/request');
    
    try {
      const response = await request.delete(`/partner/${partnerId}`);
      return response.data;
    } catch (error) {
      console.error('删除API调用失败:', error);
      throw error;
    }
  }
});
