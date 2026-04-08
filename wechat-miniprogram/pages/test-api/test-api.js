// pages/test-api/test-api.js
const auth = require('../../utils/auth');
const realApi = require('../../utils/realApi');
const orderApiService = require('../../services/orderApiService');

Page({
  data: {
    testResults: [],
    isLoading: false,
    apiMode: 'real' // real 或 mock
  },

  onLoad() {
    console.log('API测试页面加载');
  },

  // 切换API模式
  toggleApiMode() {
    const newMode = this.data.apiMode === 'real' ? 'mock' : 'real';
    this.setData({ apiMode: newMode });
    orderApiService.setApiMode(newMode === 'real');
    
    wx.showToast({
      title: `已切换到${newMode === 'real' ? '真实' : '模拟'}API`,
      icon: 'none'
    });
  },

  // 添加测试结果
  addTestResult(testName, success, data, error) {
    const result = {
      testName,
      success,
      data: success ? data : null,
      error: success ? null : error,
      timestamp: new Date().toLocaleTimeString()
    };
    
    const results = [...this.data.testResults, result];
    this.setData({ testResults: results });
  },

  // 清空测试结果
  clearResults() {
    this.setData({ testResults: [] });
  },

  // 测试健康检查
  async testHealthCheck() {
    this.setData({ isLoading: true });
    
    try {
      const result = await realApi.healthCheck();
      this.addTestResult('健康检查', true, result);
      wx.showToast({ title: '健康检查成功', icon: 'success' });
    } catch (error) {
      this.addTestResult('健康检查', false, null, error.message);
      wx.showToast({ title: '健康检查失败', icon: 'error' });
    }
    
    this.setData({ isLoading: false });
  },

  // 测试用户登录
  async testLogin() {
    this.setData({ isLoading: true });
    
    try {
      const result = await auth.login('customer', '123456');
      this.addTestResult('用户登录', true, result);
      wx.showToast({ title: '登录测试成功', icon: 'success' });
    } catch (error) {
      this.addTestResult('用户登录', false, null, error.message);
      wx.showToast({ title: '登录测试失败', icon: 'error' });
    }
    
    this.setData({ isLoading: false });
  },

  // 测试获取订单列表
  async testGetOrderList() {
    this.setData({ isLoading: true });
    
    try {
      const result = await orderApiService.getOrderList({ page: 1, pageSize: 10 });
      this.addTestResult('获取订单列表', true, result);
      wx.showToast({ title: '获取订单列表成功', icon: 'success' });
    } catch (error) {
      this.addTestResult('获取订单列表', false, null, error.message);
      wx.showToast({ title: '获取订单列表失败', icon: 'error' });
    }
    
    this.setData({ isLoading: false });
  },

  // 测试创建订单
  async testCreateOrder() {
    this.setData({ isLoading: true });

    const orderData = {
      // 发件人信息
      senderName: '张三',
      senderPhone: '13800138001',
      senderAddress: '北京市朝阳区建国路88号',
      senderProvinceId: '110000',
      senderCityId: '110100',
      senderCountyId: '110105',

      // 收件人信息
      receiverName: '李四',
      receiverPhone: '13900139001',
      receiverAddress: '上海市浦东新区陆家嘴金融中心',
      receiverProvinceId: '310000',
      receiverCityId: '310100',
      receiverCountyId: '310115',

      // 货物信息
      cargoType: '普通货物',
      weight: 2.5,
      volume: 0.8,
      quantity: 1,

      // 订单信息
      orderType: 2, // 城际订单
      pickupType: 2, // 上门取件
      paymentMethod: 1, // 预结
      memberId: 'test_user_001',
      remarks: 'API测试订单'
    };
    
    try {
      const result = await orderApiService.createOrder(orderData);
      this.addTestResult('创建订单', true, result);
      wx.showToast({ title: '创建订单成功', icon: 'success' });
    } catch (error) {
      this.addTestResult('创建订单', false, null, error.message);
      wx.showToast({ title: '创建订单失败', icon: 'error' });
    }
    
    this.setData({ isLoading: false });
  },

  // 测试价格计算
  async testCalculatePrice() {
    this.setData({ isLoading: true });
    
    const params = {
      senderAddress: {
        province: '北京市',
        city: '北京市'
      },
      receiverAddress: {
        province: '上海市',
        city: '上海市'
      },
      cargo: {
        weight: 2.5,
        volume: 0.8,
        value: 1000,
        type: 'normal'
      },
      paymentMethod: 1
    };
    
    try {
      const result = await orderApiService.calculatePrice(params);
      this.addTestResult('价格计算', true, result);
      wx.showToast({ title: '价格计算成功', icon: 'success' });
    } catch (error) {
      this.addTestResult('价格计算', false, null, error.message);
      wx.showToast({ title: '价格计算失败', icon: 'error' });
    }
    
    this.setData({ isLoading: false });
  },

  // 测试获取省份列表
  async testGetProvinces() {
    this.setData({ isLoading: true });
    
    try {
      const result = await realApi.getProvinces();
      this.addTestResult('获取省份列表', true, result);
      wx.showToast({ title: '获取省份列表成功', icon: 'success' });
    } catch (error) {
      this.addTestResult('获取省份列表', false, null, error.message);
      wx.showToast({ title: '获取省份列表失败', icon: 'error' });
    }
    
    this.setData({ isLoading: false });
  },

  // 运行所有测试
  async runAllTests() {
    this.clearResults();
    this.setData({ isLoading: true });
    
    const tests = [
      this.testHealthCheck,
      this.testLogin,
      this.testGetOrderList,
      this.testCalculatePrice,
      this.testGetProvinces,
      this.testCreateOrder
    ];
    
    for (const test of tests) {
      try {
        await test.call(this);
        // 每个测试之间间隔500ms
        await new Promise(resolve => setTimeout(resolve, 500));
      } catch (error) {
        console.error('测试执行失败:', error);
      }
    }
    
    this.setData({ isLoading: false });
    wx.showToast({ title: '所有测试完成', icon: 'success' });
  },

  // 查看测试结果详情
  viewResultDetail(e) {
    const index = e.currentTarget.dataset.index;
    const result = this.data.testResults[index];
    
    wx.showModal({
      title: result.testName,
      content: result.success 
        ? `成功: ${JSON.stringify(result.data, null, 2)}`
        : `失败: ${result.error}`,
      showCancel: false
    });
  }
});
