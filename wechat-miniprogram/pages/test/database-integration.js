// pages/test/database-integration.js
const app = getApp();

Page({
  data: {
    testResults: [],
    isRunning: false,
    currentTest: '',
    totalTests: 0,
    passedTests: 0,
    failedTests: 0
  },

  onLoad() {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
  },

  // 运行所有测试
  async runAllTests() {
    if (this.data.isRunning) return;

    this.setData({
      isRunning: true,
      testResults: [],
      currentTest: '',
      totalTests: 0,
      passedTests: 0,
      failedTests: 0
    });

    const tests = [
      { name: '用户登录测试', func: this.testUserLogin },
      { name: '订单创建测试', func: this.testOrderCreation },
      { name: '订单列表查询测试', func: this.testOrderList },
      { name: '订单详情查询测试', func: this.testOrderDetail },
      { name: '订单状态更新测试', func: this.testOrderStatusUpdate },
      { name: '价格计算测试', func: this.testPriceCalculation },
      { name: '客户列表查询测试', func: this.testCustomerList }
    ];

    this.setData({ totalTests: tests.length });

    for (let i = 0; i < tests.length; i++) {
      const test = tests[i];
      this.setData({ currentTest: test.name });

      try {
        await test.func.call(this);
        this.addTestResult(test.name, true, '测试通过');
        this.setData({ passedTests: this.data.passedTests + 1 });
      } catch (error) {
        this.addTestResult(test.name, false, error.message);
        this.setData({ failedTests: this.data.failedTests + 1 });
      }

      // 添加延迟避免请求过于频繁
      await this.sleep(1000);
    }

    this.setData({
      isRunning: false,
      currentTest: '测试完成'
    });

    // 显示测试结果摘要
    const { totalTests, passedTests, failedTests } = this.data;
    wx.showModal({
      title: '测试结果',
      content: `总计: ${totalTests}\n通过: ${passedTests}\n失败: ${failedTests}`,
      showCancel: false
    });
  },

  // 添加测试结果
  addTestResult(testName, passed, message) {
    const result = {
      name: testName,
      passed: passed,
      message: message,
      timestamp: new Date().toLocaleTimeString()
    };

    this.setData({
      testResults: [...this.data.testResults, result]
    });
  },

  // 延迟函数
  sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
  },

  // 测试用户登录
  async testUserLogin() {
    const result = await app.login('customer', '123456');
    if (!result.success) {
      throw new Error('用户登录失败: ' + result.message);
    }
  },

  // 测试订单创建
  async testOrderCreation() {
    const orderData = {
      memberId: app.globalData.userInfo.id,
      senderName: '测试发货人',
      senderPhone: '13800138001',
      senderAddress: '北京市朝阳区测试地址',
      receiverName: '测试收货人',
      receiverPhone: '13900139001',
      receiverAddress: '上海市浦东新区测试地址',
      cargoList: [{ name: '测试货物', weight: 1.0, volume: 0.5, quantity: 1 }],
      totalAmount: 100.00,
      orderType: 2,
      pickupType: 1,
      paymentMethod: 1
    };

    const result = await app.createOrder(orderData);
    if (!result.success) {
      throw new Error('订单创建失败: ' + result.message);
    }
  },

  // 测试订单列表查询
  async testOrderList() {
    const orderApiService = require('../../services/orderApiService');
    const result = await orderApiService.getOrderList({ page: 1, pageSize: 10 });
    
    if (!result || !Array.isArray(result.records)) {
      throw new Error('订单列表查询失败: 返回数据格式错误');
    }
  },

  // 测试订单详情查询
  async testOrderDetail() {
    // 先获取订单列表，然后查询第一个订单的详情
    const orderApiService = require('../../services/orderApiService');
    const listResult = await orderApiService.getOrderList({ page: 1, pageSize: 1 });
    
    if (!listResult.records || listResult.records.length === 0) {
      throw new Error('没有可用的订单进行详情查询测试');
    }

    const orderId = listResult.records[0].id;
    const detailResult = await orderApiService.getOrderDetail(orderId);
    
    if (!detailResult || !detailResult.id) {
      throw new Error('订单详情查询失败: 返回数据格式错误');
    }
  },

  // 测试订单状态更新
  async testOrderStatusUpdate() {
    // 先获取一个待处理的订单
    const orderApiService = require('../../services/orderApiService');
    const listResult = await orderApiService.getOrderList({ page: 1, pageSize: 10 });
    
    if (!listResult.records || listResult.records.length === 0) {
      throw new Error('没有可用的订单进行状态更新测试');
    }

    const order = listResult.records[0];
    const result = await orderApiService.updateOrderStatus(order.id, 'CONFIRMED', '测试确认订单');
    
    if (!result) {
      throw new Error('订单状态更新失败');
    }
  },

  // 测试价格计算
  async testPriceCalculation() {
    const cargoList = [{ name: '测试货物', weight: 2.0, volume: 1.0, quantity: 1 }];
    const result = await app.calculatePrice(cargoList, '北京市', '上海市');
    
    if (!result.success || !result.data || typeof result.data.totalPrice !== 'number') {
      throw new Error('价格计算失败: 返回数据格式错误');
    }
  },

  // 测试客户列表查询
  async testCustomerList() {
    const customerApiService = require('../../services/customerApiService');
    const result = await customerApiService.getCustomerList({ page: 1, pageSize: 10 });
    
    if (!result || !Array.isArray(result.records)) {
      throw new Error('客户列表查询失败: 返回数据格式错误');
    }
  },

  // 清除测试结果
  clearResults() {
    this.setData({
      testResults: [],
      currentTest: '',
      totalTests: 0,
      passedTests: 0,
      failedTests: 0
    });
  },

  // 查看测试详情
  viewTestDetail(e) {
    const index = e.currentTarget.dataset.index;
    const result = this.data.testResults[index];
    
    wx.showModal({
      title: result.name,
      content: `状态: ${result.passed ? '通过' : '失败'}\n时间: ${result.timestamp}\n详情: ${result.message}`,
      showCancel: false
    });
  }
});
