// utils/errorDisplay.js

/**
 * 错误提示显示工具
 * 提供用户友好的错误提示功能
 */

// 确保__route__变量存在
if (typeof __route__ === 'undefined') {
  global.__route__ = '';
}

const { ErrorCodeManager } = require('./errorCodes.js');

/**
 * 错误显示级别
 */
const DISPLAY_LEVELS = {
  SILENT: 'silent',       // 静默（不显示）
  TOAST: 'toast',         // Toast提示
  MODAL: 'modal',         // Modal弹窗
  PAGE: 'page',           // 页面级提示
  NOTIFICATION: 'notification' // 通知提示
};

/**
 * 错误显示类型
 */
const DISPLAY_TYPES = {
  ERROR: 'error',         // 错误
  WARNING: 'warning',     // 警告
  INFO: 'info',           // 信息
  SUCCESS: 'success'      // 成功
};

/**
 * 错误显示配置
 */
const DISPLAY_CONFIG = {
  // 默认显示级别映射
  levelMapping: {
    'error': DISPLAY_LEVELS.MODAL,
    'warning': DISPLAY_LEVELS.TOAST,
    'info': DISPLAY_LEVELS.TOAST,
    'success': DISPLAY_LEVELS.TOAST
  },
  
  // 错误码特殊显示配置
  codeConfig: {
    1005: { level: DISPLAY_LEVELS.MODAL, redirectToLogin: true }, // Token过期，跳转登录
    1006: { level: DISPLAY_LEVELS.MODAL, showContactAdmin: true }, // 权限不足，联系管理员
    6001: { level: DISPLAY_LEVELS.TOAST, showRetryButton: true },  // 网络错误，显示重试
    6002: { level: DISPLAY_LEVELS.TOAST, showRetryButton: true }   // 网络超时，显示重试
  },
  
  // 默认配置
  defaults: {
    toastDuration: 3000,
    modalTitle: '提示',
    modalConfirmText: '确定',
    modalCancelText: '取消',
    showRetryButton: false,
    maxRetryTimes: 3,
    retryDelay: 1000
  }
};

/**
 * 错误显示工具类
 */
class ErrorDisplay {
  
  /**
   * 显示错误提示
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static async showError(error, options = {}) {
    if (!error) {
      console.warn('错误对象为空，无法显示错误提示');
      return;
    }

    // 标准化错误对象
    const standardError = ErrorDisplay.standardizeError(error);
    
    // 合并显示选项
    const displayOptions = ErrorDisplay.mergeOptions(standardError, options);
    
    // 记录错误日志
    ErrorDisplay.logError(standardError, displayOptions);
    
    // 根据显示级别选择显示方式
    switch (displayOptions.level) {
      case DISPLAY_LEVELS.MODAL:
        return ErrorDisplay.showModal(standardError, displayOptions);
      case DISPLAY_LEVELS.TOAST:
        return ErrorDisplay.showToast(standardError, displayOptions);
      case DISPLAY_LEVELS.PAGE:
        return ErrorDisplay.showPageError(standardError, displayOptions);
      case DISPLAY_LEVELS.NOTIFICATION:
        return ErrorDisplay.showNotification(standardError, displayOptions);
      case DISPLAY_LEVELS.SILENT:
      default:
        return Promise.resolve();
    }
  }

  /**
   * 显示成功提示
   * @param {string} message 成功消息
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static async showSuccess(message, options = {}) {
    const successOptions = {
      level: DISPLAY_LEVELS.TOAST,
      type: DISPLAY_TYPES.SUCCESS,
      duration: 2000,
      ...options
    };

    if (successOptions.level === DISPLAY_LEVELS.TOAST) {
      return ErrorDisplay.showToast({ message }, successOptions);
    } else if (successOptions.level === DISPLAY_LEVELS.MODAL) {
      return ErrorDisplay.showModal({ message }, successOptions);
    }

    return Promise.resolve();
  }

  /**
   * 显示警告提示
   * @param {string} message 警告消息
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static async showWarning(message, options = {}) {
    const warningOptions = {
      level: DISPLAY_LEVELS.TOAST,
      type: DISPLAY_TYPES.WARNING,
      duration: 3000,
      ...options
    };

    return ErrorDisplay.showError({ message, level: 'warning' }, warningOptions);
  }

  /**
   * 显示信息提示
   * @param {string} message 信息消息
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static async showInfo(message, options = {}) {
    const infoOptions = {
      level: DISPLAY_LEVELS.TOAST,
      type: DISPLAY_TYPES.INFO,
      duration: 2000,
      ...options
    };

    return ErrorDisplay.showError({ message, level: 'info' }, infoOptions);
  }

  /**
   * 显示Toast提示
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static showToast(error, options = {}) {
    return new Promise((resolve) => {
      const toastOptions = {
        title: error.message || '操作提示',
        icon: ErrorDisplay.getToastIcon(error, options),
        duration: options.duration || DISPLAY_CONFIG.defaults.toastDuration,
        mask: options.mask || false,
        success: resolve,
        fail: resolve
      };

      wx.showToast(toastOptions);
    });
  }

  /**
   * 显示Modal弹窗
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static showModal(error, options = {}) {
    return new Promise((resolve) => {
      const modalOptions = {
        title: options.title || ErrorDisplay.getModalTitle(error, options),
        content: ErrorDisplay.getModalContent(error, options),
        showCancel: options.showCancel !== false,
        confirmText: options.confirmText || DISPLAY_CONFIG.defaults.modalConfirmText,
        cancelText: options.cancelText || DISPLAY_CONFIG.defaults.modalCancelText,
        confirmColor: ErrorDisplay.getConfirmColor(error, options),
        success: (res) => {
          if (res.confirm) {
            ErrorDisplay.handleModalConfirm(error, options);
          } else if (res.cancel) {
            ErrorDisplay.handleModalCancel(error, options);
          }
          resolve(res);
        },
        fail: resolve
      };

      wx.showModal(modalOptions);
    });
  }

  /**
   * 显示页面级错误
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static showPageError(error, options = {}) {
    // 触发全局错误事件，由页面处理
    if (typeof options.onPageError === 'function') {
      options.onPageError(error, options);
    } else {
      // 默认处理：设置页面错误状态
      const currentPage = getCurrentPages().pop();
      if (currentPage && currentPage.setData) {
        currentPage.setData({
          hasError: true,
          errorMessage: error.message,
          errorCode: error.code,
          errorSuggestion: error.suggestion
        });
      }
    }

    return Promise.resolve();
  }

  /**
   * 显示通知提示
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static showNotification(error, options = {}) {
    // 如果支持系统通知，使用系统通知
    if (wx.showNotification) {
      return new Promise((resolve) => {
        wx.showNotification({
          title: error.message,
          content: error.suggestion || '',
          success: resolve,
          fail: resolve
        });
      });
    } else {
      // 降级到Toast显示
      return ErrorDisplay.showToast(error, options);
    }
  }

  /**
   * 标准化错误对象
   * @param {*} error 原始错误
   * @returns {Object} 标准化错误对象
   */
  static standardizeError(error) {
    if (typeof error === 'string') {
      return {
        code: 9999,
        message: error,
        type: 'unknown',
        level: 'error',
        suggestion: '请稍后重试或联系技术支持'
      };
    }

    if (typeof error === 'number') {
      return ErrorCodeManager.createError(error);
    }

    if (error && typeof error === 'object') {
      return {
        code: error.code || 9999,
        message: error.message || '未知错误',
        type: error.type || 'unknown',
        level: error.level || 'error',
        suggestion: error.suggestion || ErrorCodeManager.getSuggestion(error.code),
        details: error.details || null,
        timestamp: error.timestamp || Date.now()
      };
    }

    return ErrorCodeManager.createError(9999, '未知错误');
  }

  /**
   * 合并显示选项
   * @param {Object} error 错误对象
   * @param {Object} options 用户选项
   * @returns {Object} 合并后的选项
   */
  static mergeOptions(error, options) {
    // 获取错误码特殊配置
    const codeConfig = DISPLAY_CONFIG.codeConfig[error.code] || {};
    
    // 获取默认级别
    const defaultLevel = DISPLAY_CONFIG.levelMapping[error.level] || DISPLAY_LEVELS.TOAST;
    
    // 合并选项
    return {
      ...DISPLAY_CONFIG.defaults,
      level: defaultLevel,
      type: error.level,
      ...codeConfig,
      ...options
    };
  }

  /**
   * 获取Toast图标
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {string} 图标类型
   */
  static getToastIcon(error, options) {
    if (options.type === DISPLAY_TYPES.SUCCESS) return 'success';
    if (options.type === DISPLAY_TYPES.WARNING) return 'none';
    if (options.type === DISPLAY_TYPES.INFO) return 'none';
    return 'error';
  }

  /**
   * 获取Modal标题
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {string} Modal标题
   */
  static getModalTitle(error, options) {
    if (options.type === DISPLAY_TYPES.SUCCESS) return '操作成功';
    if (options.type === DISPLAY_TYPES.WARNING) return '警告';
    if (options.type === DISPLAY_TYPES.INFO) return '提示';
    
    switch (error.type) {
      case 'auth': return '认证失败';
      case 'network': return '网络错误';
      case 'permission': return '权限不足';
      case 'validation': return '数据验证失败';
      default: return '操作失败';
    }
  }

  /**
   * 获取Modal内容
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {string} Modal内容
   */
  static getModalContent(error, options) {
    let content = error.message || '未知错误';
    
    if (error.suggestion && options.showSuggestion !== false) {
      content += `\n\n建议：${error.suggestion}`;
    }
    
    if (options.showContactAdmin && error.code === 1006) {
      content += '\n\n如需帮助，请联系系统管理员。';
    }
    
    return content;
  }

  /**
   * 获取确认按钮颜色
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   * @returns {string} 按钮颜色
   */
  static getConfirmColor(error, options) {
    if (options.type === DISPLAY_TYPES.SUCCESS) return '#1AAD19';
    if (options.type === DISPLAY_TYPES.WARNING) return '#FA9550';
    if (options.type === DISPLAY_TYPES.INFO) return '#10AEFF';
    return '#FA5151';
  }

  /**
   * 处理Modal确认
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   */
  static handleModalConfirm(error, options) {
    // 特殊处理：Token过期跳转登录
    if (options.redirectToLogin && error.code === 1005) {
      wx.reLaunch({
        url: '/pages/login/login'
      });
      return;
    }
    
    // 显示重试按钮
    if (options.showRetryButton && typeof options.onRetry === 'function') {
      options.onRetry();
      return;
    }
    
    // 自定义确认处理
    if (typeof options.onConfirm === 'function') {
      options.onConfirm(error, options);
    }
  }

  /**
   * 处理Modal取消
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   */
  static handleModalCancel(error, options) {
    if (typeof options.onCancel === 'function') {
      options.onCancel(error, options);
    }
  }

  /**
   * 记录错误日志
   * @param {Object} error 错误对象
   * @param {Object} options 显示选项
   */
  static logError(error, options) {
    const logData = {
      error: error,
      options: options,
      timestamp: Date.now(),
      userAgent: wx.getSystemInfoSync(),
      page: getCurrentPages().pop()?.route || 'unknown'
    };
    
    console.error('错误提示显示:', logData);
    
    // 如果配置了错误上报，进行上报
    if (options.reportError !== false && typeof options.onErrorReport === 'function') {
      options.onErrorReport(logData);
    }
  }

  /**
   * 批量显示错误
   * @param {Array} errors 错误数组
   * @param {Object} options 显示选项
   * @returns {Promise} 显示结果
   */
  static async showMultipleErrors(errors, options = {}) {
    if (!Array.isArray(errors) || errors.length === 0) {
      return;
    }

    const { showAll = false, mergeMessages = true } = options;

    if (showAll) {
      // 显示所有错误
      const promises = errors.map(error => ErrorDisplay.showError(error, options));
      return Promise.all(promises);
    } else if (mergeMessages) {
      // 合并错误消息
      const mergedMessage = errors.map(error => {
        const standardError = ErrorDisplay.standardizeError(error);
        return standardError.message;
      }).join('\n');
      
      return ErrorDisplay.showError({ message: mergedMessage }, options);
    } else {
      // 只显示第一个错误
      return ErrorDisplay.showError(errors[0], options);
    }
  }

  /**
   * 创建重试机制
   * @param {Function} operation 操作函数
   * @param {Object} options 重试选项
   * @returns {Function} 带重试的操作函数
   */
  static createRetryOperation(operation, options = {}) {
    const {
      maxRetries = DISPLAY_CONFIG.defaults.maxRetryTimes,
      retryDelay = DISPLAY_CONFIG.defaults.retryDelay,
      showProgress = true
    } = options;

    return async function retryWrapper(...args) {
      let lastError = null;
      
      for (let attempt = 0; attempt <= maxRetries; attempt++) {
        try {
          if (showProgress && attempt > 0) {
            ErrorDisplay.showInfo(`正在重试... (${attempt}/${maxRetries})`);
          }
          
          const result = await operation(...args);
          
          if (showProgress && attempt > 0) {
            ErrorDisplay.showSuccess('操作成功');
          }
          
          return result;
        } catch (error) {
          lastError = error;
          
          if (attempt < maxRetries) {
            await new Promise(resolve => setTimeout(resolve, retryDelay));
          }
        }
      }
      
      // 所有重试都失败，显示最后的错误
      ErrorDisplay.showError(lastError, {
        title: '操作失败',
        content: `已尝试 ${maxRetries + 1} 次，操作仍然失败。`,
        showRetryButton: false
      });
      
      throw lastError;
    };
  }

  /**
   * 设置全局错误处理器
   * @param {Function} handler 错误处理函数
   */
  static setGlobalErrorHandler(handler) {
    if (typeof handler === 'function') {
      ErrorDisplay.globalErrorHandler = handler;
    }
  }

  /**
   * 获取当前页面
   * @returns {Object} 当前页面对象
   */
  static getCurrentPage() {
    const pages = getCurrentPages();
    return pages[pages.length - 1];
  }

  /**
   * 获取用户友好的错误消息
   * @param {Object} error 错误对象
   * @returns {string} 用户友好的错误消息
   */
  static getUserFriendlyMessage(error) {
    const standardError = ErrorDisplay.standardizeError(error);
    
    // 根据错误类型返回用户友好的消息
    switch (standardError.type) {
      case 'network':
        return '网络连接有问题，请检查网络设置后重试';
      case 'auth':
        return '登录信息已过期，请重新登录';
      case 'permission':
        return '您暂无权限进行此操作，请联系管理员';
      case 'validation':
        return '输入的信息有误，请检查后重新提交';
      default:
        return standardError.message || '操作失败，请稍后重试';
    }
  }
}

module.exports = {
  ErrorDisplay,
  DISPLAY_LEVELS,
  DISPLAY_TYPES,
  DISPLAY_CONFIG
};