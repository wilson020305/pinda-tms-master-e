// pages/api-test/api-test.js

const api = require('../../utils/api');

Page({
  data: {
    testResults: [],
    isLoading: false,
    currentTest: '',
    backendStatus: 'unknown'
  },

  onLoad() {
    console.log('API测试页面加载');
    this.checkBackendStatus();
  },

  /**
   * 检查后端服务状态
   */
  async checkBackendStatus() {
    try {
      const result = await api.healthCheck();
      console.log('后端健康检查结果:', result);
      
      if (result && result.code === 200) {
        this.setData({
          backendStatus: 'online'
        });
        wx.showToast({
          title: '后端服务正常',
          icon: 'success'
        });
      } else {
        this.setData({
          backendStatus: 'error'
        });
      }
    } catch (error) {
      console.error('后端健康检查失败:', error);
      this.setData({
        backendStatus: 'offline'
      });
      wx.showToast({
        title: '后端服务离线',
        icon: 'error'
      });
    }
  },

  /**
   * 测试用户登录API
   */
  async testUserLogin() {
    this.setData({
      isLoading: true,
      currentTest: '用户登录'
    });

    try {
      const loginData = {
        account: 'admin',
        password: '123456'
      };

      const result = await api.login(loginData);
      console.log('用户登录测试结果:', result);

      this.addTestResult('用户登录', true, result);
      
      wx.showToast({
        title: '登录测试成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('用户登录测试失败:', error);
      this.addTestResult('用户登录', false, error.message);
      
      wx.showToast({
        title: '登录测试失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试订单分页查询API
   */
  async testOrderPage() {
    this.setData({
      isLoading: true,
      currentTest: '订单分页查询'
    });

    try {
      const params = {
        page: 1,
        pageSize: 10
      };

      const result = await api.getOrderPage(params);
      console.log('订单分页查询测试结果:', result);

      this.addTestResult('订单分页查询', true, result);
      
      wx.showToast({
        title: '订单查询成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('订单分页查询测试失败:', error);
      this.addTestResult('订单分页查询', false, error.message);
      
      wx.showToast({
        title: '订单查询失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试价格计算API
   */
  async testCalculatePrice() {
    this.setData({
      isLoading: true,
      currentTest: '价格计算'
    });

    try {
      const priceData = {
        weight: 2.5,
        volume: 0.1,
        cargoType: '普通货物'
      };

      const result = await api.calculatePrice(priceData);
      console.log('价格计算测试结果:', result);

      this.addTestResult('价格计算', true, result);
      
      wx.showToast({
        title: '价格计算成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('价格计算测试失败:', error);
      this.addTestResult('价格计算', false, error.message);
      
      wx.showToast({
        title: '价格计算失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试发货人信息验证API
   */
  async testValidateSender() {
    this.setData({
      isLoading: true,
      currentTest: '发货人信息验证'
    });

    try {
      const senderData = {
        senderName: '张三',
        senderPhone: '13800138000',
        senderAddress: '北京市朝阳区'
      };

      const result = await api.validateSender(senderData);
      console.log('发货人信息验证测试结果:', result);

      this.addTestResult('发货人信息验证', true, result);
      
      wx.showToast({
        title: '发货人验证成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('发货人信息验证测试失败:', error);
      this.addTestResult('发货人信息验证', false, error.message);
      
      wx.showToast({
        title: '发货人验证失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试收货人信息验证API
   */
  async testValidateReceiver() {
    this.setData({
      isLoading: true,
      currentTest: '收货人信息验证'
    });

    try {
      const receiverData = {
        receiverName: '李四',
        receiverPhone: '13800138001',
        receiverAddress: '上海市浦东新区'
      };

      const result = await api.validateReceiver(receiverData);
      console.log('收货人信息验证测试结果:', result);

      this.addTestResult('收货人信息验证', true, result);

      wx.showToast({
        title: '收货人验证成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('收货人信息验证测试失败:', error);
      this.addTestResult('收货人信息验证', false, error.message);

      wx.showToast({
        title: '收货人验证失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试货物信息验证API
   */
  async testValidateCargo() {
    this.setData({
      isLoading: true,
      currentTest: '货物信息验证'
    });

    try {
      const cargoData = {
        cargoType: '电子产品',
        weight: 2.5,
        volume: 0.1,
        quantity: 1,
        description: '笔记本电脑'
      };

      const result = await api.validateCargo(cargoData);
      console.log('货物信息验证测试结果:', result);

      this.addTestResult('货物信息验证', true, result);

      wx.showToast({
        title: '货物验证成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('货物信息验证测试失败:', error);
      this.addTestResult('货物信息验证', false, error.message);

      wx.showToast({
        title: '货物验证失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试订单创建API
   */
  async testCreateOrder() {
    this.setData({
      isLoading: true,
      currentTest: '订单创建'
    });

    try {
      const orderData = {
        senderName: '张三',
        senderPhone: '13800138000',
        senderAddress: '北京市朝阳区',
        receiverName: '李四',
        receiverPhone: '13800138001',
        receiverAddress: '上海市浦东新区',
        cargoType: '电子产品',
        weight: 2.5,
        volume: 0.1,
        quantity: 1,
        description: '测试订单'
      };

      const result = await api.createOrder(orderData);
      console.log('订单创建测试结果:', result);

      this.addTestResult('订单创建', true, result);

      wx.showToast({
        title: '订单创建成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('订单创建测试失败:', error);
      this.addTestResult('订单创建', false, error.message);

      wx.showToast({
        title: '订单创建失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试订单详情查询API
   */
  async testOrderDetail() {
    this.setData({
      isLoading: true,
      currentTest: '订单详情查询'
    });

    try {
      // 使用测试订单ID
      const orderId = 'test-order-001';
      const result = await api.getOrderDetail(orderId);
      console.log('订单详情查询测试结果:', result);

      this.addTestResult('订单详情查询', true, result);

      wx.showToast({
        title: '订单详情查询成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('订单详情查询测试失败:', error);
      this.addTestResult('订单详情查询', false, error.message);

      wx.showToast({
        title: '订单详情查询失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 测试订单状态更新API
   */
  async testUpdateOrderStatus() {
    this.setData({
      isLoading: true,
      currentTest: '订单状态更新'
    });

    try {
      const orderId = 'test-order-001';
      const statusData = {
        status: 'SHIPPED',
        expressCompany: '顺丰速运',
        expressNumber: 'SF1234567890',
        remark: '已发货'
      };

      const result = await api.updateOrderStatus(orderId, statusData);
      console.log('订单状态更新测试结果:', result);

      this.addTestResult('订单状态更新', true, result);

      wx.showToast({
        title: '状态更新成功',
        icon: 'success'
      });

    } catch (error) {
      console.error('订单状态更新测试失败:', error);
      this.addTestResult('订单状态更新', false, error.message);

      wx.showToast({
        title: '状态更新失败',
        icon: 'error'
      });
    } finally {
      this.setData({
        isLoading: false,
        currentTest: ''
      });
    }
  },

  /**
   * 运行所有测试
   */
  async runAllTests() {
    wx.showLoading({
      title: '运行所有测试...'
    });

    // 清空之前的测试结果
    this.setData({
      testResults: []
    });

    try {
      // 基础API测试
      await this.testUserLogin();
      await this.sleep(1000);

      await this.testValidateSender();
      await this.sleep(1000);

      await this.testValidateReceiver();
      await this.sleep(1000);

      await this.testValidateCargo();
      await this.sleep(1000);

      await this.testCalculatePrice();
      await this.sleep(1000);

      // 订单管理API测试
      await this.testOrderPage();
      await this.sleep(1000);

      await this.testCreateOrder();
      await this.sleep(1000);

      await this.testOrderDetail();
      await this.sleep(1000);

      await this.testUpdateOrderStatus();
      await this.sleep(1000);

      // 显示测试总结
      this.showTestSummary();

    } catch (error) {
      console.error('测试过程中发生错误:', error);
      wx.showToast({
        title: '测试过程中发生错误',
        icon: 'error'
      });
    } finally {
      wx.hideLoading();
    }
  },

  /**
   * 显示测试总结
   */
  showTestSummary() {
    const totalTests = this.data.testResults.length;
    const successTests = this.data.testResults.filter(result => result.success).length;
    const failedTests = totalTests - successTests;
    const successRate = totalTests > 0 ? ((successTests / totalTests) * 100).toFixed(1) : 0;

    const summaryMessage = `测试完成！\n总计：${totalTests}个\n成功：${successTests}个\n失败：${failedTests}个\n成功率：${successRate}%`;

    wx.showModal({
      title: 'API测试总结',
      content: summaryMessage,
      showCancel: false,
      confirmText: '确定'
    });

    console.log('API测试总结:', {
      totalTests,
      successTests,
      failedTests,
      successRate: successRate + '%'
    });
  },

  /**
   * 添加测试结果
   */
  addTestResult(testName, success, data) {
    const result = {
      testName,
      success,
      data: typeof data === 'string' ? data : JSON.stringify(data, null, 2),
      timestamp: new Date().toLocaleString()
    };

    this.setData({
      testResults: [...this.data.testResults, result]
    });
  },

  /**
   * 清空测试结果
   */
  clearResults() {
    this.setData({
      testResults: []
    });
  },

  /**
   * 工具方法：延时
   */
  sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
  },

  /**
   * 复制测试结果
   */
  copyResult(e) {
    const index = e.currentTarget.dataset.index;
    const result = this.data.testResults[index];
    
    wx.setClipboardData({
      data: result.data,
      success() {
        wx.showToast({
          title: '已复制到剪贴板',
          icon: 'success'
        });
      }
    });
  }
});
