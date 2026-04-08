// utils/errorHandlingExample.js

/**
 * 错误处理使用示例
 * 展示如何在微信小程序中使用错误处理系统
 */

const { errorManager } = require('./errorManager');
const { ErrorDisplay } = require('./errorDisplay');
const { logger } = require('./errorLogger');
const { ErrorCodeManager } = require('./errorCodes');

/**
 * 错误处理使用示例类
 */
class ErrorHandlingExample {

  /**
   * 初始化错误处理系统
   */
  static initErrorHandling() {
    // 配置错误管理器
    errorManager.configure({
      uploadUrl: 'https://your-api.com/logs',
      appId: 'your-app-id',
      userId: 'current-user-id',
      enableUpload: true
    });

    console.log('错误处理系统初始化完成');
  }

  /**
   * 示例1：处理API请求错误
   */
  static async exampleApiErrorHandling() {
    try {
      // 模拟API请求
      const response = await this.mockApiRequest();
      
      // 检查响应是否成功
      if (response.code !== 200) {
        // 使用错误管理器处理API错误
        await errorManager.handleApiError(response, {
          api: 'getUserInfo',
          requestData: { userId: '123' }
        });
        return;
      }

      // 处理成功响应
      console.log('API请求成功:', response.data);
      
    } catch (error) {
      // 处理网络错误或其他异常
      await errorManager.handleNetworkError(error, {
        url: '/api/user/info',
        method: 'GET'
      }, {
        operation: () => this.mockApiRequest(),
        maxRetries: 3
      });
    }
  }

  /**
   * 示例2：用户友好的错误提示
   */
  static async exampleUserFriendlyErrors() {
    // 权限不足错误
    const permissionError = ErrorCodeManager.createError(1006, '您没有权限访问此功能');
    await ErrorDisplay.showError(permissionError, {
      level: 'modal',
      title: '权限不足',
      showContactAdmin: true
    });

    // 网络连接错误
    const networkError = ErrorCodeManager.createError(6001, '网络连接失败');
    await ErrorDisplay.showError(networkError, {
      level: 'toast',
      showRetryButton: true,
      onRetry: () => {
        console.log('用户点击了重试按钮');
      }
    });

    // 数据验证错误
    const validationError = ErrorCodeManager.createError(400, '请填写完整的用户信息');
    await ErrorDisplay.showError(validationError, {
      level: 'toast',
      type: 'warning'
    });
  }

  /**
   * 示例3：错误日志记录
   */
  static exampleErrorLogging() {
    // 记录用户操作
    logger.logUserAction('clickButton', {
      buttonId: 'submitForm',
      formData: { name: 'test', email: 'test@example.com' }
    });

    // 记录性能指标
    logger.logPerformance('pageLoadTime', 1500, {
      page: 'order-list',
      threshold: 2000
    });

    // 记录API错误
    logger.logApiError('getOrderList', {
      page: 1,
      size: 10
    }, {
      code: 500,
      message: '服务器内部错误'
    }, {
      message: '获取订单列表失败',
      code: 500
    });

    // 记录网络错误
    logger.logNetworkError({
      url: '/api/orders',
      method: 'GET',
      duration: 5000
    }, null, {
      message: '请求超时',
      code: 'TIMEOUT'
    });
  }

  /**
   * 示例4：页面级错误处理
   */
  static setupPageErrorHandling(page) {
    // 为页面添加错误处理方法
    page.handleError = async function(error, context = {}) {
      // 设置页面错误状态
      this.setData({
        hasError: true,
        errorMessage: error.message || '操作失败',
        isLoading: false
      });

      // 使用错误管理器处理
      await errorManager.handleError(error, {
        page: this.route,
        ...context
      }, {
        strategy: 'page_error'
      });
    };

    // 为页面添加重试方法
    page.retry = async function(operation) {
      this.setData({ isLoading: true, hasError: false });
      
      try {
        const result = await operation();
        this.setData({ isLoading: false });
        return result;
      } catch (error) {
        await this.handleError(error);
        throw error;
      }
    };

    // 为页面添加清除错误状态方法
    page.clearError = function() {
      this.setData({
        hasError: false,
        errorMessage: '',
        errorCode: null
      });
    };
  }

  /**
   * 示例5：组件级错误处理
   */
  static setupComponentErrorHandling(component) {
    // 为组件添加错误处理方法
    component.showError = async function(error, options = {}) {
      // 触发错误事件给父组件
      this.triggerEvent('error', {
        error: error,
        component: this.is
      });

      // 显示错误提示
      await ErrorDisplay.showError(error, {
        level: 'toast',
        ...options
      });
    };

    // 为组件添加错误状态管理
    component.setData({
      hasError: false,
      errorMessage: ''
    });

    component.setError = function(error) {
      this.setData({
        hasError: true,
        errorMessage: error.message || '组件错误'
      });
    };

    component.clearError = function() {
      this.setData({
        hasError: false,
        errorMessage: ''
      });
    };
  }

  /**
   * 示例6：API服务错误处理集成
   */
  static createApiServiceWithErrorHandling() {
    return {
      // 基础请求方法
      async request(options) {
        try {
          const response = await wx.request({
            url: options.url,
            method: options.method || 'GET',
            data: options.data,
            header: options.header
          });

          // 检查响应状态
          if (response.statusCode !== 200) {
            throw new Error(`HTTP ${response.statusCode}: ${response.statusText}`);
          }

          // 检查业务状态
          if (response.data.code !== 200 && response.data.code !== 0) {
            await errorManager.handleApiError(response.data, {
              api: options.api,
              request: options
            });
            throw new Error(response.data.message || '请求失败');
          }

          return response.data;

        } catch (error) {
          // 处理网络错误
          await errorManager.handleNetworkError(error, {
            url: options.url,
            method: options.method,
            api: options.api
          }, {
            operation: () => this.request(options),
            maxRetries: options.retry ? 3 : 0
          });
          throw error;
        }
      },

      // 获取订单列表
      async getOrderList(params) {
        return this.request({
          url: '/api/orders',
          method: 'GET',
          data: params,
          api: 'getOrderList',
          retry: true
        });
      },

      // 创建订单
      async createOrder(orderData) {
        return this.request({
          url: '/api/orders',
          method: 'POST',
          data: orderData,
          api: 'createOrder',
          retry: false
        });
      }
    };
  }

  /**
   * 示例7：表单验证错误处理
   */
  static setupFormErrorHandling(page) {
    page.validateForm = function(formData, rules) {
      const errors = [];

      for (const field in rules) {
        const rule = rules[field];
        const value = formData[field];

        if (rule.required && (!value || value.trim() === '')) {
          errors.push({
            field: field,
            message: rule.message || `${field}不能为空`
          });
        }

        if (rule.pattern && value && !rule.pattern.test(value)) {
          errors.push({
            field: field,
            message: rule.patternMessage || `${field}格式不正确`
          });
        }
      }

      return errors;
    };

    page.showFormErrors = async function(errors) {
      if (errors.length === 0) return;

      // 显示第一个错误
      const firstError = errors[0];
      await ErrorDisplay.showError({
        message: firstError.message,
        code: 400,
        type: 'validation'
      }, {
        level: 'toast',
        type: 'warning'
      });

      // 聚焦到错误字段
      if (firstError.field) {
        this.setData({
          [`${firstError.field}Error`]: firstError.message
        });
      }
    };
  }

  /**
   * 示例8：全局错误监控
   */
  static setupGlobalErrorMonitoring() {
    // 监听小程序错误
    wx.onError((error) => {
      logger.logFatal({
        message: '小程序全局错误',
        stack: error
      }, {
        source: 'wx.onError',
        timestamp: Date.now()
      });
    });

    // 监听页面未处理的Promise拒绝
    wx.onUnhandledRejection((res) => {
      logger.logError({
        message: '未处理的Promise拒绝',
        reason: res.reason
      }, {
        source: 'wx.onUnhandledRejection',
        timestamp: Date.now()
      });
    });

    // 定期上报错误统计
    setInterval(() => {
      const stats = errorManager.getErrorStats();
      if (stats.total > 0) {
        logger.logInfo('错误统计', stats);
      }
    }, 60000); // 每分钟上报一次
  }

  /**
   * 示例9：错误恢复机制
   */
  static setupErrorRecovery() {
    // 自动重试机制
    const autoRetry = async (operation, maxRetries = 3) => {
      for (let i = 0; i < maxRetries; i++) {
        try {
          return await operation();
        } catch (error) {
          if (i === maxRetries - 1) throw error;
          
          // 等待指数退避时间
          await new Promise(resolve => setTimeout(resolve, Math.pow(2, i) * 1000));
        }
      }
    };

    // 断线重连机制
    const reconnectOnNetworkError = async (operation) => {
      try {
        return await operation();
      } catch (error) {
        if (error.code === 6001 || error.code === 6002) {
          // 网络错误，等待网络恢复
          await this.waitForNetworkRecovery();
          return await operation();
        }
        throw error;
      }
    };

    return { autoRetry, reconnectOnNetworkError };
  }

  /**
   * 等待网络恢复
   */
  static async waitForNetworkRecovery() {
    return new Promise((resolve) => {
      const checkNetwork = () => {
        wx.getNetworkType({
          success: (res) => {
            if (res.networkType !== 'none') {
              resolve();
            } else {
              setTimeout(checkNetwork, 1000);
            }
          },
          fail: () => {
            setTimeout(checkNetwork, 1000);
          }
        });
      };
      
      checkNetwork();
    });
  }

  /**
   * 模拟API请求
   */
  static async mockApiRequest() {
    return new Promise((resolve, reject) => {
      setTimeout(() => {
        const random = Math.random();
        if (random < 0.7) {
          resolve({
            code: 200,
            message: '成功',
            data: { id: 1, name: 'test' }
          });
        } else if (random < 0.8) {
          resolve({
            code: 1006,
            message: '权限不足'
          });
        } else if (random < 0.9) {
          resolve({
            code: 6001,
            message: '网络连接失败'
          });
        } else {
          reject(new Error('网络请求失败'));
        }
      }, 1000);
    });
  }

  /**
   * 示例10：错误处理最佳实践
   */
  static demonstrateBestPractices() {
    return {
      // 1. 统一错误处理入口
      handleUnifiedError: async (error, context, options) => {
        return errorManager.handleError(error, context, options);
      },

      // 2. 分层错误处理
      handleLayeredErrors: {
        // 网络层错误
        network: (error) => errorManager.handleNetworkError(error),
        
        // 业务层错误
        business: (error) => errorManager.handleApiError(error),
        
        // 表示层错误
        ui: (error) => ErrorDisplay.showError(error)
      },

      // 3. 错误预防
      preventErrors: {
        // 参数验证
        validateParams: (params, schema) => {
          // 实现参数验证逻辑
        },
        
        // 边界检查
        checkBoundaries: (value, min, max) => {
          return value >= min && value <= max;
        },
        
        // 类型检查
        checkType: (value, expectedType) => {
          return typeof value === expectedType;
        }
      },

      // 4. 错误监控
      monitoring: {
        // 错误率监控
        trackErrorRate: () => {
          const stats = errorManager.getErrorStats();
          const totalOperations = 1000; // 假设的总操作数
          const errorRate = stats.total / totalOperations;
          
          if (errorRate > 0.05) { // 错误率超过5%
            logger.logWarning('错误率过高', { errorRate, stats });
          }
        },
        
        // 性能监控
        trackPerformance: (operation, duration) => {
          if (duration > 3000) { // 超过3秒
            logger.logPerformance('慢操作', duration, {
              operation,
              threshold: 3000
            });
          }
        }
      }
    };
  }
}

module.exports = ErrorHandlingExample;
