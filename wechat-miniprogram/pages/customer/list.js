// pages/customer/list.js
const app = getApp();

Page({
  data: {
    customers: [],
    filteredCustomers: [],
    searchKeyword: ''
  },

  onLoad() {
    // 检查权限
    const userInfo = app.globalData.userInfo;
    if (!userInfo || userInfo.role !== 'CUSTOMER_MANAGER') {
      wx.showToast({
        title: '权限不足',
        icon: 'none'
      });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
      return;
    }
    
    this.loadCustomers();
  },

  onShow() {
    this.loadCustomers();
  },

  // 加载客户数据
  async loadCustomers() {
    try {
      const customerApiService = require('../../services/customerApiService');

      // 获取客户列表
      const result = await customerApiService.getCustomerList({
        page: 1,
        pageSize: 100
      });

      if (result && result.records) {
        const customers = result.records.map(customer => ({
          id: customer.id,
          name: customer.name || customer.customerName,
          phone: customer.phone || customer.mobile,
          company: customer.company || customer.companyName || '',
          orderCount: customer.orderCount || 0,
          totalAmount: customer.totalAmount || 0,
          createTime: customer.createTime || customer.registrationTime || ''
        }));

        this.setData({
          customers,
          filteredCustomers: customers
        });

        console.log('客户列表加载成功:', customers);
      } else {
        throw new Error('客户数据格式错误');
      }
    } catch (error) {
      console.error('加载客户列表失败:', error);

      // 降级到模拟数据
      this.loadCustomersFallback();
    }
  },

  // 降级加载客户数据（使用模拟数据）
  loadCustomersFallback() {
    const customers = [
      {
        id: 1,
        name: '张三',
        phone: '13800138001',
        company: '阿里巴巴集团',
        orderCount: 15,
        totalAmount: 25600,
        createTime: '2024-01-10'
      },
      {
        id: 2,
        name: '李四',
        phone: '13800138002',
        company: '腾讯科技',
        orderCount: 8,
        totalAmount: 12300,
        createTime: '2024-01-12'
      },
      {
        id: 3,
        name: '王五',
        phone: '13800138003',
        company: '百度公司',
        orderCount: 22,
        totalAmount: 45800,
        createTime: '2024-01-08'
      },
      {
        id: 4,
        name: '赵六',
        phone: '13800138004',
        company: '字节跳动',
        orderCount: 5,
        totalAmount: 8900,
        createTime: '2024-01-15'
      },
      {
        id: 5,
        name: '钱七',
        phone: '13800138005',
        company: '美团',
        orderCount: 12,
        totalAmount: 18700,
        createTime: '2024-01-11'
      }
    ];

    this.setData({
      customers,
      filteredCustomers: customers
    });
  },

  // 搜索输入
  onSearchInput(e) {
    const keyword = e.detail.value;
    this.setData({ searchKeyword: keyword });
    this.filterCustomers(keyword);
  },

  // 过滤客户
  filterCustomers(keyword) {
    if (!keyword) {
      this.setData({ filteredCustomers: this.data.customers });
      return;
    }

    const filtered = this.data.customers.filter(customer => 
      customer.name.includes(keyword) || 
      customer.phone.includes(keyword) ||
      (customer.company && customer.company.includes(keyword))
    );

    this.setData({ filteredCustomers: filtered });
  },

  // 清除搜索
  clearSearch() {
    this.setData({ 
      searchKeyword: '',
      filteredCustomers: this.data.customers
    });
  },

  // 查看客户详情
  viewCustomerDetail(e) {
    const customerId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/customer/detail?id=${customerId}`
    });
  },

  // 拨打电话
  callCustomer(e) {
    const phone = e.currentTarget.dataset.phone;
    wx.makePhoneCall({
      phoneNumber: phone,
      fail: (err) => {
        console.error('拨打电话失败:', err);
        wx.showToast({
          title: '拨打失败',
          icon: 'none'
        });
      }
    });
  },

  // 编辑客户
  editCustomer(e) {
    const customerId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/customer/edit?id=${customerId}`
    });
  },

  // 添加客户
  addCustomer() {
    wx.navigateTo({
      url: '/pages/customer/add'
    });
  }
});
