// pages/address/address-list.js

const app = getApp();
const request = require('../../utils/request');
const permission = require('../../utils/permission');

Page({
  data: {
    // 地址列表
    addressList: [],
    // 页面状态
    isLoading: true,
    isRefreshing: false,
    // 搜索和筛选
    searchKeyword: '',
    addressType: 'all', // all, sender, receiver
    // 地址类型选项
    typeOptions: [
      { value: 'all', text: '全部地址' },
      { value: 'sender', text: '发货地址' },
      { value: 'receiver', text: '收货地址' }
    ],
    // 选中的类型索引和文本
    selectedTypeIndex: 0,
    selectedTypeText: '全部地址',
    // 是否显示空状态
    showEmpty: false,
    // 用户角色
    userRole: ''
  },

  onLoad(options) {
    console.log('地址列表页面加载');
    this.initPage();
  },

  onShow() {
    // 检查权限
    this.checkPermission();
    // 重新加载地址列表
    this.loadAddressList();
  },

  /**
   * 初始化页面
   */
  initPage() {
    // 设置导航栏标题
    wx.setNavigationBarTitle({
      title: '地址管理'
    });
    
    // 获取用户角色
    this.getUserRole();
    
    // 加载地址列表
    this.loadAddressList();
  },

  /**
   * 检查页面访问权限
   */
  checkPermission() {
    permission.validateFeatureAccess('manage_address', 
      () => {
        console.log('有权限访问地址管理功能');
      },
      () => {
        wx.showToast({
          title: '权限不足',
          icon: 'none'
        });
        wx.navigateBack();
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
   * 加载地址列表
   */
  async loadAddressList() {
    try {
      this.setData({ isLoading: true });
      
      // 尝试从后端获取地址列表
      const response = await request.get('/api/address/list', {
        userId: app.globalData.userInfo?.userId,
        type: this.data.addressType === 'all' ? '' : this.data.addressType
      });
      
      if (response.success && response.body) {
        this.setData({
          addressList: response.body
        });
      } else {
        // 如果后端没有数据，从本地存储获取
        this.loadAddressFromLocal();
      }
      
    } catch (error) {
      console.error('加载地址列表失败:', error);
      // 从本地存储获取
      this.loadAddressFromLocal();
    } finally {
      this.setData({ 
        isLoading: false,
        showEmpty: this.data.addressList.length === 0
      });
    }
  },

  /**
   * 从本地存储加载地址
   */
  loadAddressFromLocal() {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      let filteredAddresses = localAddresses;
      
      // 根据类型筛选
      if (this.data.addressType !== 'all') {
        filteredAddresses = localAddresses.filter(addr => 
          addr.type === this.data.addressType
        );
      }
      
      // 根据关键词搜索
      if (this.data.searchKeyword.trim()) {
        const keyword = this.data.searchKeyword.toLowerCase();
        filteredAddresses = filteredAddresses.filter(addr => 
          addr.contactName.toLowerCase().includes(keyword) ||
          addr.contactPhone.includes(keyword) ||
          addr.fullAddress.toLowerCase().includes(keyword) ||
          addr.detailAddress.toLowerCase().includes(keyword)
        );
      }
      
      this.setData({
        addressList: filteredAddresses
      });
      
      console.log('从本地存储加载地址成功');
      
    } catch (error) {
      console.error('从本地加载地址失败:', error);
      this.setData({
        addressList: []
      });
    }
  },

  /**
   * 搜索地址
   */
  onSearchInput(e) {
    const searchKeyword = e.detail.value;
    this.setData({ searchKeyword });
    
    // 延迟搜索，避免频繁请求
    if (this.searchTimer) {
      clearTimeout(this.searchTimer);
    }
    
    this.searchTimer = setTimeout(() => {
      this.loadAddressList();
    }, 500);
  },

  /**
   * 清空搜索
   */
  clearSearch() {
    this.setData({ searchKeyword: '' });
    this.loadAddressList();
  },

  /**
   * 地址类型筛选
   */
  onTypeChange(e) {
    const index = e.detail.value;
    const typeOption = this.data.typeOptions[index];

    this.setData({
      selectedTypeIndex: index,
      selectedTypeText: typeOption.text,
      addressType: typeOption.value
    });
    this.loadAddressList();
  },

  /**
   * 下拉刷新
   */
  async onPullDownRefresh() {
    this.setData({ isRefreshing: true });
    
    try {
      await this.loadAddressList();
      wx.showToast({
        title: '刷新成功',
        icon: 'success'
      });
    } catch (error) {
      wx.showToast({
        title: '刷新失败',
        icon: 'none'
      });
    } finally {
      this.setData({ isRefreshing: false });
      wx.stopPullDownRefresh();
    }
  },

  /**
   * 添加新地址
   */
  addAddress() {
    wx.navigateTo({
      url: '/pages/address/address-edit'
    });
  },

  /**
   * 编辑地址
   */
  editAddress(e) {
    const { id } = e.currentTarget.dataset;
    const address = this.data.addressList.find(addr => addr.id === id);
    
    if (address) {
      wx.navigateTo({
        url: `/pages/address/address-edit?id=${id}`
      });
    }
  },

  /**
   * 删除地址
   */
  deleteAddress(e) {
    const { id } = e.currentTarget.dataset;
    const address = this.data.addressList.find(addr => addr.id === id);
    
    if (!address) return;
    
    wx.showModal({
      title: '确认删除',
      content: `确定要删除"${address.contactName}"的地址吗？`,
      success: async (res) => {
        if (res.confirm) {
          await this.performDeleteAddress(id);
        }
      }
    });
  },

  /**
   * 执行删除地址
   */
  async performDeleteAddress(addressId) {
    try {
      // 尝试从后端删除
      const response = await request.delete(`/api/address/${addressId}`);
      
      if (response.success) {
        console.log('地址删除成功');
      }
      
    } catch (error) {
      console.error('后端删除地址失败:', error);
    }
    
    // 从本地存储删除
    this.deleteAddressFromLocal(addressId);
    
    // 重新加载列表
    this.loadAddressList();
    
    wx.showToast({
      title: '删除成功',
      icon: 'success'
    });
  },

  /**
   * 从本地存储删除地址
   */
  deleteAddressFromLocal(addressId) {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      const updatedAddresses = localAddresses.filter(addr => addr.id !== addressId);
      wx.setStorageSync('localAddresses', updatedAddresses);
      
      console.log('从本地存储删除地址成功');
      
    } catch (error) {
      console.error('从本地存储删除地址失败:', error);
    }
  },

  /**
   * 设置默认地址
   */
  async setDefaultAddress(e) {
    const { id, type } = e.currentTarget.dataset;
    
    try {
      // 尝试更新后端
      const response = await request.put(`/api/address/${id}/default`, {
        type: type
      });
      
      if (response.success) {
        console.log('设置默认地址成功');
      }
      
    } catch (error) {
      console.error('后端设置默认地址失败:', error);
    }
    
    // 更新本地存储
    this.updateDefaultAddressInLocal(id, type);
    
    // 重新加载列表
    this.loadAddressList();
    
    wx.showToast({
      title: '设置成功',
      icon: 'success'
    });
  },

  /**
   * 在本地存储中更新默认地址
   */
  updateDefaultAddressInLocal(addressId, type) {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      
      // 先取消同类型的所有默认地址
      localAddresses.forEach(addr => {
        if (addr.type === type) {
          addr.isDefault = false;
        }
      });
      
      // 设置新的默认地址
      const targetAddress = localAddresses.find(addr => addr.id === addressId);
      if (targetAddress) {
        targetAddress.isDefault = true;
      }
      
      wx.setStorageSync('localAddresses', localAddresses);
      
      console.log('本地存储更新默认地址成功');
      
    } catch (error) {
      console.error('本地存储更新默认地址失败:', error);
    }
  },

  /**
   * 选择地址（用于订单创建）
   */
  selectAddress(e) {
    const { id } = e.currentTarget.dataset;
    const address = this.data.addressList.find(addr => addr.id === id);
    
    if (address) {
      // 返回上一页并传递选中的地址
      const pages = getCurrentPages();
      if (pages.length > 1) {
        const prevPage = pages[pages.length - 2];
        
        // 调用上一页的方法
        if (prevPage.onAddressSelected) {
          prevPage.onAddressSelected(address);
        }
      }
      
      wx.navigateBack();
    }
  },

  /**
   * 拨打电话
   */
  makePhoneCall(e) {
    const { phone } = e.currentTarget.dataset;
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
  viewMap(e) {
    const { address } = e.currentTarget.dataset;
    
    // 这里可以跳转到地图页面或打开微信内置地图
    wx.showToast({
      title: '地图功能开发中',
      icon: 'none'
    });
  },

  /**
   * 返回上一页
   */
  goBack() {
    wx.navigateBack();
  }
});
