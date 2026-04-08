// pages/customer/customer-list.js

const app = getApp();
const customerApiService = require('../../services/customerApiService');
const permission = require('../../utils/permission');

Page({
  data: {
    // 客户列表
    customers: [],
    // 页面状态
    isLoading: true,
    isRefreshing: false,
    // 搜索和筛选
    searchKeyword: '',
    customerType: 'all',
    customerStatus: 'all',
    // 筛选选项
    typeOptions: [
      { value: 'all', text: '全部类型' },
      { value: 'enterprise', text: '企业客户' },
      { value: 'individual', text: '个人客户' },
      { value: 'vip', text: 'VIP客户' }
    ],
    statusOptions: [
      { value: 'all', text: '全部状态' },
      { value: 'inactive', text: '非活跃' },
      { value: 'suspended', text: '暂停' }
    ],
    // 是否显示空状态
    showEmpty: false,
    // 用户角色
    userRole: '',
    // 权限控制
    canCreateCustomer: false,
    canEditCustomer: false,
    canDeleteCustomer: false,
    canViewStatistics: false
  },

  onLoad(options) {
    console.log('客户列表页面加载');
    this.initPage();
  },

  onShow() {
    // 检查权限
    this.checkPermissions();
    // 重新加载客户列表
    this.loadCustomerList();
  },

  onPullDownRefresh() {
    this.loadCustomerList(true);
  },

  /**
   * 初始化页面
   */
  initPage() {
    // 设置导航栏标题
    wx.setNavigationBarTitle({
      title: '客户管理'
    });
    
    // 获取用户角色
    this.getUserRole();
    
    // 加载客户列表
    this.loadCustomerList();
  },

  /**
   * 检查页面权限
   */
  checkPermissions() {
    // 检查创建客户权限
    permission.validateFeatureAccess('create_customer', 
      () => {
        this.setData({ canCreateCustomer: true });
      },
      () => {
        this.setData({ canCreateCustomer: false });
      }
    );

    // 检查编辑客户权限
    permission.validateFeatureAccess('edit_customer', 
      () => {
        this.setData({ canEditCustomer: true });
      },
      () => {
        this.setData({ canEditCustomer: false });
      }
    );

    // 检查删除客户权限
    permission.validateFeatureAccess('delete_customer', 
      () => {
        this.setData({ canDeleteCustomer: true });
      },
      () => {
        this.setData({ canDeleteCustomer: false });
      }
    );

    // 检查查看统计权限
    permission.validateFeatureAccess('view_customer_statistics', 
      () => {
        this.setData({ canViewStatistics: true });
      },
      () => {
        this.setData({ canViewStatistics: false });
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
   * 加载客户列表
   */
  async loadCustomerList(refresh = false) {
    try {
      if (refresh) {
        this.setData({ isRefreshing: true });
      } else {
        this.setData({ isLoading: true });
      }
      
      // 构建查询参数
      const params = {};
      if (this.data.customerType !== 'all') {
        params.type = this.data.customerType;
      }
      if (this.data.customerStatus !== 'all') {
        params.status = this.data.customerStatus;
      }
      
      // 调用客户API服务
      const response = await customerApiService.getCustomerList(params);
      
      if (response && response.records) {
        // 如果有搜索关键词，进行本地搜索
        let filteredCustomers = response.records;
        if (this.data.searchKeyword.trim()) {
          filteredCustomers = this.filterCustomersByKeyword(response.records, this.data.searchKeyword);
        }
        
        this.setData({
          customers: filteredCustomers,
          showEmpty: filteredCustomers.length === 0
        });
      } else {
        this.setData({
          customers: [],
          showEmpty: true
        });
      }
      
    } catch (error) {
      console.error('加载客户列表失败:', error);
      wx.showToast({
        title: '加载客户列表失败',
        icon: 'none'
      });
      
      // 如果API调用失败，尝试从本地存储加载
      this.loadCustomersFromLocal();
    } finally {
      this.setData({ 
        isLoading: false,
        isRefreshing: false 
      });
      wx.stopPullDownRefresh();
    }
  },

  /**
   * 根据关键词筛选客户
   */
  filterCustomersByKeyword(customers, keyword) {
    if (!keyword || !keyword.trim()) return customers;
    
    const searchKeyword = keyword.toLowerCase();
    return customers.filter(customer => 
      customer.name?.toLowerCase().includes(searchKeyword) ||
      customer.phone?.includes(searchKeyword) ||
      customer.email?.toLowerCase().includes(searchKeyword) ||
      customer.company?.toLowerCase().includes(searchKeyword) ||
      customer.address?.fullAddress?.toLowerCase().includes(searchKeyword)
    );
  },

  /**
   * 从本地存储加载客户数据（备用方案）
   */
  loadCustomersFromLocal() {
    try {
      const localCustomers = wx.getStorageSync('localCustomers') || [];
      this.setData({
        customers: localCustomers,
        showEmpty: localCustomers.length === 0
      });
      console.log('从本地存储加载客户数据');
    } catch (error) {
      console.error('从本地加载客户失败:', error);
      this.setData({
        customers: [],
        showEmpty: true
      });
    }
  },

  /**
   * 搜索客户
   */
  onSearchInput(e) {
    const searchKeyword = e.detail.value;
    this.setData({ searchKeyword });
    
    // 延迟搜索，避免频繁请求
    if (this.searchTimer) {
      clearTimeout(this.searchTimer);
    }
    
    this.searchTimer = setTimeout(() => {
      this.loadCustomerList();
    }, 500);
  },

  /**
   * 清空搜索
   */
  clearSearch() {
    this.setData({ searchKeyword: '' });
    this.loadCustomerList();
  },

  /**
   * 客户类型筛选
   */
  onTypeChange(e) {
    const index = e.detail.value;
    const customerType = this.data.typeOptions[index].value;
    
    this.setData({ customerType });
    this.loadCustomerList();
  },

  /**
   * 客户状态筛选
   */
  onStatusChange(e) {
    const index = e.detail.value;
    const customerStatus = this.data.statusOptions[index].value;
    
    this.setData({ customerStatus });
    this.loadCustomerList();
  },

  /**
   * 跳转到创建客户页面
   */
  navigateToCreateCustomer() {
    permission.validateFeatureAccess('create_customer', 
      () => {
        wx.navigateTo({
          url: '/pages/customer/customer-edit'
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
   * 跳转到客户详情页面
   */
  navigateToCustomerDetail(e) {
    const customerId = e.currentTarget.dataset.customerId;
    wx.navigateTo({
      url: `/pages/customer/customer-detail?id=${customerId}`
    });
  },

  /**
   * 跳转到客户编辑页面
   */
  navigateToCustomerEdit(e) {
    const customerId = e.currentTarget.dataset.customerId;
    
    permission.validateFeatureAccess('edit_customer', 
      () => {
        wx.navigateTo({
          url: `/pages/customer/customer-edit?id=${customerId}`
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
   * 删除客户
   */
  deleteCustomer(e) {
    const customerId = e.currentTarget.dataset.customerId;
    const customerName = e.currentTarget.dataset.customerName;
    
    permission.validateFeatureAccess('delete_customer', 
      () => {
        wx.showModal({
          title: '确认删除',
          content: `确定要删除客户"${customerName}"吗？此操作不可恢复。`,
          success: async (res) => {
            if (res.confirm) {
              await this.performDeleteCustomer(customerId);
            }
          }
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
   * 执行删除客户
   */
  async performDeleteCustomer(customerId) {
    try {
      wx.showLoading({ title: '删除中...' });
      
      // 调用客户API服务删除客户
      await customerApiService.deleteCustomer(customerId);
      
      wx.hideLoading();
      wx.showToast({
        title: '客户删除成功',
        icon: 'success'
      });
      
      // 重新加载客户列表
      this.loadCustomerList();
      
    } catch (error) {
      wx.hideLoading();
      console.error('删除客户失败:', error);
      wx.showToast({
        title: '删除客户失败',
        icon: 'none'
      });
    }
  },

  /**
   * 跳转到客户统计页面
   */
  navigateToCustomerStatistics() {
    permission.validateFeatureAccess('view_customer_statistics', 
      () => {
        wx.navigateTo({
          url: '/pages/customer/customer-statistics'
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
   * 拨打电话
   */
  makePhoneCall(e) {
    const phone = e.currentTarget.dataset.phone;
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
   * 复制客户信息
   */
  copyCustomerInfo(e) {
    const { field, value } = e.currentTarget.dataset;
    if (value) {
      wx.setClipboardData({
        data: value,
        success: () => {
          wx.showToast({
            title: `${field}已复制`,
            icon: 'success'
          });
        }
      });
    }
  }
});
