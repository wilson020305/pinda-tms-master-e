// pages/test/api-test.js
const api = require('../../utils/api');

Page({
  data: {
    testResults: [],
    loading: false,
    apiBaseUrl: '',
    connectionStatus: '未知'
  },

  onLoad() {
    const app = getApp();
    this.setData({
      apiBaseUrl: app.globalData.baseUrl,
      connectionStatus: '检测中...'
    });
    this.runApiTests();
  },

  async runApiTests() {
    this.setData({ loading: true, testResults: [] });

    const tests = [
      {
        name: '健康检查',
        test: () => api.healthCheck()
      },
      {
        name: '用户登录测试',
        test: () => api.login({ account: 'admin', password: '123456' })
      },
      {
        name: '获取订单列表',
        test: () => api.getOrderPage({ page: 1, size: 5 })
      },
      {
        name: '价格计算',
        test: () => api.calculatePrice({ weight: 2.5, volume: 0.1, distance: 100 })
      },
      {
        name: '创建订单',
        test: () => api.createOrder({
          senderName: '测试发货人',
          senderPhone: '13800138001',
          receiverName: '测试收货人',
          receiverPhone: '13900139001',
          totalAmount: 156.50
        })
      }
    ];

    const results = [];
    
    for (const test of tests) {
      try {
        console.log(`开始测试: ${test.name}`);
        const startTime = Date.now();
        const result = await test.test();
        const endTime = Date.now();
        
        results.push({
          name: test.name,
          status: 'success',
          duration: endTime - startTime,
          data: result,
          message: '测试成功'
        });
        
        console.log(`${test.name} 测试成功:`, result);
      } catch (error) {
        results.push({
          name: test.name,
          status: 'error',
          duration: 0,
          data: null,
          message: error.message
        });
        
        console.error(`${test.name} 测试失败:`, error);
      }
    }
    
    this.setData({
      testResults: results,
      loading: false,
      connectionStatus: `${results.filter(r => r.status === 'success').length}/${results.length} 测试通过`
    });
  },

  // 重新运行测试
  retryTests() {
    this.setData({ connectionStatus: '重新检测中...' });
    this.runApiTests();
  },

  // 清除结果
  clearResults() {
    this.setData({ testResults: [] });
  },

  // 手动登录测试
  testLogin() {
    this.runSingleTest('手动登录测试', () =>
      api.login({ account: 'admin', password: '123456' })
    );
  },

  // 手动创建订单测试
  testCreateOrder() {
    this.runSingleTest('手动创建订单', () =>
      api.createOrder({
        senderName: '手动测试发货人',
        senderPhone: '13800138888',
        receiverName: '手动测试收货人',
        receiverPhone: '13900139999',
        totalAmount: 299.00
      })
    );
  },

  // 运行单个测试
  async runSingleTest(name, testFn) {
    try {
      const startTime = Date.now();
      const result = await testFn();
      const endTime = Date.now();

      const newResult = {
        name: name,
        status: 'success',
        duration: endTime - startTime,
        data: result,
        message: '测试成功'
      };

      const currentResults = this.data.testResults;
      currentResults.push(newResult);
      this.setData({ testResults: currentResults });

      console.log(`${name} 测试成功:`, result);
    } catch (error) {
      console.error(`${name} 测试失败:`, error);

      const newResult = {
        name: name,
        status: 'error',
        duration: 0,
        data: null,
        message: error.message || '测试失败'
      };

      const currentResults = this.data.testResults;
      currentResults.push(newResult);
      this.setData({ testResults: currentResults });
    }
  },

  // 查看详细结果
  viewDetails(e) {
    const index = e.currentTarget.dataset.index;
    const result = this.data.testResults[index];

    wx.showModal({
      title: result.name,
      content: JSON.stringify(result.data, null, 2),
      showCancel: false,
      confirmText: '确定'
    });
  }
});
