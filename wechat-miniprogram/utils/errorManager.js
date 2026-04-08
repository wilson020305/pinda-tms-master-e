// utils/errorManager.js

/**
 * 错误管理器
 * 统一管理错误处理的所有功能
 */

const { ErrorCodeManager } = require('./errorCodes');
const { ErrorDisplay } = require('./errorDisplay');
const { logger, LOG_TYPES } = require('./errorLogger');

/**
 * 错误处理策略
 */
const ERROR_STRATEGIES = {
  SILENT: 'silent',           // 静默处理
  LOG_ONLY: 'log_only',       // 仅记录日志
  TOAST: 'toast',             // Toast提示
  MODAL: 'modal',             // Modal弹窗
  PAGE_ERROR: 'page_error',   // 页面错误状态
  RETRY: 'retry',             // 重试机制
  REDIRECT: 'redirect'        // 页面跳转
};

/**
 * 错误处理配置
 */
const ERROR_HANDLING_CONFIG = {
  // 默认策略
  defaultStrategy: ERROR_STRATEGIES.TOAST,
  
  // 错误码策略映射
  codeStrategies: {
    1005: ERROR_STRATEGIES.REDIRECT,    // Token过期 -> 跳转登录
    1006: ERROR_STRATEGIES.MODAL,       // 权限不足 -> Modal提示
    6001: ERROR_STRATEGIES.RETRY,       // 网络错误 -> 重试
    6002: ERROR_STRATEGIES.RETRY        // 网络超时 -> 重试
  },
  
  // 类型策略映射
  typeStrategies: {
    'network': ERROR_STRATEGIES.RETRY,
    'permission': ERROR_STRATEGIES.MODAL,
    'validation': ERROR_STRATEGIES.TOAST,
    'auth': ERROR_STRATEGIES.REDIRECT
  },
  
  // 重试配置
  retryConfig: {
    maxRetries: 3,
    retryDelay: 1000,
    exponentialBackoff: true
  },
  
  // 跳转配置
  redirectConfig: {
    loginPage: '/pages/login/login',
    errorPage: '/pages/error/error',
    homePage: '/pages/index/index'
  }
};

/**
 * 错误管理器类
 */
class ErrorManager {
  
  constructor() {
    this.config = { ...ERROR_HANDLING_CONFIG };
    this.errorHistory = [];
    this.retryOperations = new Map();
    this.init();
  }

  /**
   * 初始化错误管理器
   */
  init() {
    // 配置日志记录器
    logger.configure({
      uploadUrl: this.config.uploadUrl || '',
      appId: this.config.appId || '',
      userId: this.config.userId || ''
    });

    // 设置全局错误处理器
    this.setupGlobalErrorHandler();
  }

  /**
   * 配置错误管理器
   * @param {Object} options 配置选项
   */
  configure(options = {}) {
    this.config = { ...this.config, ...options };
    
    // 重新配置日志记录器
    logger.configure({
      uploadUrl: this.config.uploadUrl,
      appId: this.config.appId,
      userId: this.config.userId
    });
  }

  /**
   * 处理错误
   * @param {*} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleError(error, context = {}, options = {}) {
    // 标准化错误对象
    const standardError = this.standardizeError(error);
    
    // 记录错误历史
    this.recordErrorHistory(standardError, context);
    
    // 记录错误日志
    this.logError(standardError, context);
    
    // 确定处理策略
    const strategy = this.determineStrategy(standardError, options);
    
    // 执行处理策略
    return this.executeStrategy(strategy, standardError, context, options);
  }

  /**
   * 标准化错误对象
   * @param {*} error 原始错误
   * @returns {Object} 标准化错误
   */
  standardizeError(error) {
    if (typeof error === 'string') {
      return ErrorCodeManager.createError(9999, error);
    }

    if (typeof error === 'number') {
      return ErrorCodeManager.createError(error);
    }

    if (error && typeof error === 'object') {
      return {
        code: error.code || 9999,
        message: error.message || '未知错误',
        type: error.type || ErrorCodeManager.getErrorType(error.code),
        level: error.level || ErrorCodeManager.getErrorLevel(error.code),
        suggestion: error.suggestion || ErrorCodeManager.getSuggestion(error.code),
        details: error.details || null,
        timestamp: error.timestamp || Date.now(),
        ...error
      };
    }

    return ErrorCodeManager.createError(9999);
  }

  /**
   * 记录错误历史
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   */
  recordErrorHistory(error, context) {
    const historyEntry = {
      error,
      context,
      timestamp: Date.now(),
      page: this.getCurrentPage(),
      userAgent: wx.getSystemInfoSync()
    };

    this.errorHistory.push(historyEntry);

    // 限制历史记录数量
    if (this.errorHistory.length > 100) {
      this.errorHistory = this.errorHistory.slice(-100);
    }
  }

  /**
   * 记录错误日志
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   */
  logError(error, context) {
    const logType = this.getLogType(error);
    logger.logError(error, context, logType);
  }

  /**
   * 获取日志类型
   * @param {Object} error 错误对象
   * @returns {string} 日志类型
   */
  getLogType(error) {
    switch (error.type) {
      case 'network': return LOG_TYPES.NETWORK_ERROR;
      case 'auth': return LOG_TYPES.API_ERROR;
      case 'validation': return LOG_TYPES.UI_ERROR;
      case 'permission': return LOG_TYPES.API_ERROR;
      case 'system': return LOG_TYPES.SYSTEM_ERROR;
      default: return LOG_TYPES.API_ERROR;
    }
  }

  /**
   * 确定处理策略
   * @param {Object} error 错误对象
   * @param {Object} options 处理选项
   * @returns {string} 处理策略
   */
  determineStrategy(error, options) {
    // 优先使用手动指定的策略
    if (options.strategy) {
      return options.strategy;
    }

    // 根据错误码确定策略
    if (this.config.codeStrategies[error.code]) {
      return this.config.codeStrategies[error.code];
    }

    // 根据错误类型确定策略
    if (this.config.typeStrategies[error.type]) {
      return this.config.typeStrategies[error.type];
    }

    // 使用默认策略
    return this.config.defaultStrategy;
  }

  /**
   * 执行处理策略
   * @param {string} strategy 处理策略
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async executeStrategy(strategy, error, context, options) {
    switch (strategy) {
      case ERROR_STRATEGIES.SILENT:
        return this.handleSilent(error, context, options);
      
      case ERROR_STRATEGIES.LOG_ONLY:
        return this.handleLogOnly(error, context, options);
      
      case ERROR_STRATEGIES.TOAST:
        return this.handleToast(error, context, options);
      
      case ERROR_STRATEGIES.MODAL:
        return this.handleModal(error, context, options);
      
      case ERROR_STRATEGIES.PAGE_ERROR:
        return this.handlePageError(error, context, options);
      
      case ERROR_STRATEGIES.RETRY:
        return this.handleRetry(error, context, options);
      
      case ERROR_STRATEGIES.REDIRECT:
        return this.handleRedirect(error, context, options);
      
      default:
        return this.handleToast(error, context, options);
    }
  }

  /**
   * 静默处理
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleSilent(error, context, options) {
    // 仅记录日志，不做任何用户提示
    return Promise.resolve({ handled: true, strategy: 'silent' });
  }

  /**
   * 仅记录日志
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleLogOnly(error, context, options) {
    // 已在handleError中记录了日志，这里直接返回
    return Promise.resolve({ handled: true, strategy: 'log_only' });
  }

  /**
   * Toast提示处理
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleToast(error, context, options) {
    await ErrorDisplay.showError(error, {
      level: 'toast',
      duration: options.duration || 3000,
      ...options
    });

    return { handled: true, strategy: 'toast' };
  }

  /**
   * Modal弹窗处理
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleModal(error, context, options) {
    const result = await ErrorDisplay.showError(error, {
      level: 'modal',
      showCancel: options.showCancel !== false,
      ...options
    });

    return { handled: true, strategy: 'modal', result };
  }

  /**
   * 页面错误状态处理
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handlePageError(error, context, options) {
    const currentPage = this.getCurrentPageInstance();
    
    if (currentPage && currentPage.setData) {
      currentPage.setData({
        hasError: true,
        errorCode: error.code,
        errorMessage: error.message,
        errorSuggestion: error.suggestion,
        errorType: error.type
      });
    }

    return { handled: true, strategy: 'page_error' };
  }

  /**
   * 重试机制处理
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleRetry(error, context, options) {
    const { operation, maxRetries, retryDelay } = options;
    
    if (!operation || typeof operation !== 'function') {
      // 没有提供重试操作，降级到Toast提示
      return this.handleToast(error, context, options);
    }

    const retryConfig = {
      maxRetries: maxRetries || this.config.retryConfig.maxRetries,
      retryDelay: retryDelay || this.config.retryConfig.retryDelay,
      exponentialBackoff: this.config.retryConfig.exponentialBackoff
    };

    try {
      const result = await this.executeRetry(operation, retryConfig, error);
      return { handled: true, strategy: 'retry', result };
    } catch (retryError) {
      // 重试失败，显示错误提示
      await this.handleModal(retryError, context, {
        title: '操作失败',
        showRetryButton: false
      });
      return { handled: false, strategy: 'retry', error: retryError };
    }
  }

  /**
   * 页面跳转处理
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleRedirect(error, context, options) {
    let redirectUrl = options.redirectUrl;

    // 根据错误类型确定跳转页面
    if (!redirectUrl) {
      switch (error.type) {
        case 'auth':
          redirectUrl = this.config.redirectConfig.loginPage;
          break;
        case 'permission':
          redirectUrl = this.config.redirectConfig.homePage;
          break;
        default:
          redirectUrl = this.config.redirectConfig.errorPage;
      }
    }

    // 显示跳转提示
    if (options.showRedirectModal !== false) {
      await this.handleModal(error, context, {
        title: '页面跳转',
        showCancel: false,
        confirmText: '确定'
      });
    }

    // 执行页面跳转
    if (options.reLaunch) {
      wx.reLaunch({ url: redirectUrl });
    } else {
      wx.navigateTo({ url: redirectUrl });
    }

    return { handled: true, strategy: 'redirect', redirectUrl };
  }

  /**
   * 执行重试操作
   * @param {Function} operation 重试操作
   * @param {Object} config 重试配置
   * @param {Object} originalError 原始错误
   * @returns {Promise} 重试结果
   */
  async executeRetry(operation, config, originalError) {
    let lastError = originalError;
    let delay = config.retryDelay;

    for (let attempt = 0; attempt <= config.maxRetries; attempt++) {
      try {
        if (attempt > 0) {
          // 显示重试提示
          ErrorDisplay.showInfo(`正在重试... (${attempt}/${config.maxRetries})`);
          
          // 等待重试延迟
          await this.delay(delay);
          
          // 指数退避
          if (config.exponentialBackoff) {
            delay *= 2;
          }
        }

        const result = await operation();
        
        if (attempt > 0) {
          ErrorDisplay.showSuccess('操作成功');
        }
        
        return result;
      } catch (error) {
        lastError = error;
        
        // 记录重试失败
        logger.logWarning(`重试失败 (${attempt + 1}/${config.maxRetries + 1})`, {
          originalError,
          retryError: error,
          attempt
        });
      }
    }

    throw lastError;
  }

  /**
   * 延迟执行
   * @param {number} ms 延迟毫秒数
   * @returns {Promise} 延迟Promise
   */
  delay(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
  }

  /**
   * 获取当前页面路径
   * @returns {string} 页面路径
   */
  getCurrentPage() {
    try {
      const pages = getCurrentPages();
      const currentPage = pages[pages.length - 1];
      return currentPage ? currentPage.route : 'unknown';
    } catch (error) {
      return 'unknown';
    }
  }

  /**
   * 获取当前页面实例
   * @returns {Object} 页面实例
   */
  getCurrentPageInstance() {
    try {
      const pages = getCurrentPages();
      return pages[pages.length - 1];
    } catch (error) {
      return null;
    }
  }

  /**
   * 设置全局错误处理器
   */
  setupGlobalErrorHandler() {
    // 设置ErrorDisplay的全局错误处理器
    ErrorDisplay.setGlobalErrorHandler((error) => {
      this.handleError(error, { source: 'global' });
    });
  }

  /**
   * 获取错误统计
   * @returns {Object} 错误统计信息
   */
  getErrorStats() {
    const stats = {
      total: this.errorHistory.length,
      byType: {},
      byCode: {},
      byPage: {},
      recent: this.errorHistory.slice(-10)
    };

    this.errorHistory.forEach(entry => {
      const { error } = entry;
      
      // 按类型统计
      stats.byType[error.type] = (stats.byType[error.type] || 0) + 1;
      
      // 按错误码统计
      stats.byCode[error.code] = (stats.byCode[error.code] || 0) + 1;
      
      // 按页面统计
      stats.byPage[entry.page] = (stats.byPage[entry.page] || 0) + 1;
    });

    return stats;
  }

  /**
   * 清理错误历史
   */
  clearErrorHistory() {
    this.errorHistory = [];
    logger.clearLocalLogs();
  }

  /**
   * 导出错误报告
   * @returns {Object} 错误报告
   */
  exportErrorReport() {
    return {
      errorHistory: this.errorHistory,
      errorStats: this.getErrorStats(),
      logStats: logger.getLogStats(),
      config: this.config,
      timestamp: Date.now()
    };
  }

  /**
   * 处理API错误的便捷方法
   * @param {Object} response API响应
   * @param {Object} context 上下文信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleApiError(response, context = {}, options = {}) {
    const error = {
      code: response.code || response.status || 500,
      message: response.message || response.msg || '请求失败',
      type: 'api',
      details: response
    };

    return this.handleError(error, { ...context, apiResponse: response }, options);
  }

  /**
   * 处理网络错误的便捷方法
   * @param {Object} networkError 网络错误
   * @param {Object} requestInfo 请求信息
   * @param {Object} options 处理选项
   * @returns {Promise} 处理结果
   */
  async handleNetworkError(networkError, requestInfo = {}, options = {}) {
    const error = {
      code: 6001,
      message: '网络连接失败',
      type: 'network',
      details: networkError
    };

    return this.handleError(error, { ...requestInfo, networkError }, {
      strategy: ERROR_STRATEGIES.RETRY,
      ...options
    });
  }
}

// 创建全局错误管理器实例
const globalErrorManager = new ErrorManager();

module.exports = {
  ErrorManager,
  ERROR_STRATEGIES,
  errorManager: globalErrorManager
};
