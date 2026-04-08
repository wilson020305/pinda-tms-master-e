// utils/errorLogger.js

/**
 * 错误日志记录器
 * 实现错误记录和上报机制
 */

const { ErrorCodeManager } = require('./errorCodes');

/**
 * 日志级别
 */
const LOG_LEVELS = {
  DEBUG: 0,
  INFO: 1,
  WARN: 2,
  ERROR: 3,
  FATAL: 4
};

/**
 * 日志类型
 */
const LOG_TYPES = {
  API_ERROR: 'api_error',           // API错误
  NETWORK_ERROR: 'network_error',   // 网络错误
  UI_ERROR: 'ui_error',             // 界面错误
  LOGIC_ERROR: 'logic_error',       // 逻辑错误
  SYSTEM_ERROR: 'system_error',     // 系统错误
  USER_ACTION: 'user_action',       // 用户操作
  PERFORMANCE: 'performance'        // 性能问题
};

/**
 * 存储配置
 */
const STORAGE_CONFIG = {
  MAX_LOGS: 1000,                   // 最大日志数量
  MAX_SIZE: 5 * 1024 * 1024,        // 最大存储大小（5MB）
  STORAGE_KEY: 'error_logs',        // 存储键名
  BATCH_SIZE: 50,                   // 批量上报大小
  UPLOAD_INTERVAL: 30000,           // 上报间隔（30秒）
  RETRY_TIMES: 3,                   // 重试次数
  COMPRESS_THRESHOLD: 100           // 压缩阈值
};

/**
 * 错误日志记录器类
 */
class ErrorLogger {
  
  constructor() {
    this.logs = [];
    this.uploadQueue = [];
    this.isUploading = false;
    this.config = {
      logLevel: LOG_LEVELS.INFO,
      enableUpload: true,
      uploadUrl: '',
      appId: '',
      userId: '',
      deviceInfo: null,
      ...STORAGE_CONFIG
    };
    
    this.init();
  }

  /**
   * 初始化日志记录器
   */
  init() {
    // 获取设备信息
    this.getDeviceInfo();
    
    // 加载本地日志
    this.loadLocalLogs();
    
    // 启动定时上报
    this.startUploadTimer();
    
    // 注册全局错误处理
    this.registerGlobalErrorHandler();
  }

  /**
   * 配置日志记录器
   * @param {Object} options 配置选项
   */
  configure(options = {}) {
    this.config = { ...this.config, ...options };
    
    // 如果配置了上报URL，启用上报
    if (options.uploadUrl) {
      this.config.enableUpload = true;
    }
  }

  /**
   * 记录错误日志
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {string} type 日志类型
   */
  logError(error, context = {}, type = LOG_TYPES.API_ERROR) {
    const logEntry = this.createLogEntry(error, context, type, LOG_LEVELS.ERROR);
    this.addLog(logEntry);
  }

  /**
   * 记录警告日志
   * @param {string} message 警告消息
   * @param {Object} context 上下文信息
   * @param {string} type 日志类型
   */
  logWarning(message, context = {}, type = LOG_TYPES.LOGIC_ERROR) {
    const logEntry = this.createLogEntry({ message }, context, type, LOG_LEVELS.WARN);
    this.addLog(logEntry);
  }

  /**
   * 记录信息日志
   * @param {string} message 信息消息
   * @param {Object} context 上下文信息
   * @param {string} type 日志类型
   */
  logInfo(message, context = {}, type = LOG_TYPES.USER_ACTION) {
    const logEntry = this.createLogEntry({ message }, context, type, LOG_LEVELS.INFO);
    this.addLog(logEntry);
  }

  /**
   * 记录调试日志
   * @param {string} message 调试消息
   * @param {Object} context 上下文信息
   * @param {string} type 日志类型
   */
  logDebug(message, context = {}, type = LOG_TYPES.SYSTEM_ERROR) {
    if (this.config.logLevel <= LOG_LEVELS.DEBUG) {
      const logEntry = this.createLogEntry({ message }, context, type, LOG_LEVELS.DEBUG);
      this.addLog(logEntry);
    }
  }

  /**
   * 记录致命错误
   * @param {Object} error 错误对象
   * @param {Object} context 上下文信息
   * @param {string} type 日志类型
   */
  logFatal(error, context = {}, type = LOG_TYPES.SYSTEM_ERROR) {
    const logEntry = this.createLogEntry(error, context, type, LOG_LEVELS.FATAL);
    this.addLog(logEntry);
    
    // 致命错误立即上报
    this.uploadLogs(true);
  }

  /**
   * 记录网络错误
   * @param {Object} requestInfo 请求信息
   * @param {Object} response 响应信息
   * @param {Object} error 错误信息
   */
  logNetworkError(requestInfo, response, error) {
    const context = {
      url: requestInfo.url,
      method: requestInfo.method,
      headers: requestInfo.headers,
      data: requestInfo.data,
      statusCode: response?.statusCode,
      responseData: response?.data,
      duration: requestInfo.duration
    };

    this.logError(error, context, LOG_TYPES.NETWORK_ERROR);
  }

  /**
   * 记录API错误
   * @param {string} apiName API名称
   * @param {Object} request 请求信息
   * @param {Object} response 响应信息
   * @param {Object} error 错误信息
   */
  logApiError(apiName, request, response, error) {
    const context = {
      apiName,
      request,
      response,
      timestamp: Date.now()
    };

    this.logError(error, context, LOG_TYPES.API_ERROR);
  }

  /**
   * 记录用户操作
   * @param {string} action 操作名称
   * @param {Object} params 操作参数
   * @param {Object} result 操作结果
   */
  logUserAction(action, params = {}, result = {}) {
    const context = {
      action,
      params,
      result,
      page: this.getCurrentPage(),
      timestamp: Date.now()
    };

    this.logInfo(`用户操作: ${action}`, context, LOG_TYPES.USER_ACTION);
  }

  /**
   * 记录性能问题
   * @param {string} metric 性能指标
   * @param {number} value 指标值
   * @param {Object} context 上下文信息
   */
  logPerformance(metric, value, context = {}) {
    const performanceContext = {
      metric,
      value,
      threshold: context.threshold,
      page: this.getCurrentPage(),
      timestamp: Date.now(),
      ...context
    };

    if (context.threshold && value > context.threshold) {
      this.logWarning(`性能问题: ${metric} = ${value}`, performanceContext, LOG_TYPES.PERFORMANCE);
    } else {
      this.logInfo(`性能指标: ${metric} = ${value}`, performanceContext, LOG_TYPES.PERFORMANCE);
    }
  }

  /**
   * 创建日志条目
   * @param {Object} error 错误信息
   * @param {Object} context 上下文信息
   * @param {string} type 日志类型
   * @param {number} level 日志级别
   * @returns {Object} 日志条目
   */
  createLogEntry(error, context, type, level) {
    const timestamp = Date.now();
    const page = this.getCurrentPage();
    
    return {
      id: this.generateLogId(),
      timestamp,
      level,
      type,
      error: this.standardizeError(error),
      context: {
        page,
        userAgent: this.config.deviceInfo,
        userId: this.config.userId,
        appId: this.config.appId,
        ...context
      },
      stackTrace: this.getStackTrace(),
      sessionId: this.getSessionId(),
      deviceInfo: this.config.deviceInfo
    };
  }

  /**
   * 标准化错误对象
   * @param {*} error 原始错误
   * @returns {Object} 标准化错误
   */
  standardizeError(error) {
    if (typeof error === 'string') {
      return { message: error, code: 0, type: 'unknown' };
    }

    if (error && typeof error === 'object') {
      return {
        message: error.message || '未知错误',
        code: error.code || 0,
        type: error.type || 'unknown',
        level: error.level || 'error',
        stack: error.stack
      };
    }

    return { message: '未知错误', code: 0, type: 'unknown' };
  }

  /**
   * 添加日志到队列
   * @param {Object} logEntry 日志条目
   */
  addLog(logEntry) {
    this.logs.push(logEntry);
    
    // 控制日志数量
    if (this.logs.length > this.config.MAX_LOGS) {
      this.logs = this.logs.slice(-this.config.MAX_LOGS);
    }
    
    // 保存到本地存储
    this.saveLogsToLocal();
    
    // 添加到上报队列
    this.uploadQueue.push(logEntry);
    
    // 控制台输出（开发环境）
    this.consoleLog(logEntry);
  }

  /**
   * 控制台输出日志
   * @param {Object} logEntry 日志条目
   */
  consoleLog(logEntry) {
    const { level, type, error, context } = logEntry;
    const levelNames = ['DEBUG', 'INFO', 'WARN', 'ERROR', 'FATAL'];
    const levelName = levelNames[level] || 'UNKNOWN';
    
    const logMessage = `[${levelName}][${type}] ${error.message}`;
    const logData = { error, context };
    
    switch (level) {
      case LOG_LEVELS.DEBUG:
        console.debug(logMessage, logData);
        break;
      case LOG_LEVELS.INFO:
        console.info(logMessage, logData);
        break;
      case LOG_LEVELS.WARN:
        console.warn(logMessage, logData);
        break;
      case LOG_LEVELS.ERROR:
      case LOG_LEVELS.FATAL:
        console.error(logMessage, logData);
        break;
      default:
        console.log(logMessage, logData);
    }
  }

  /**
   * 保存日志到本地存储
   */
  saveLogsToLocal() {
    try {
      const logsData = {
        logs: this.logs,
        timestamp: Date.now()
      };
      
      wx.setStorageSync(this.config.STORAGE_KEY, logsData);
    } catch (error) {
      console.error('保存日志到本地失败:', error);
    }
  }

  /**
   * 从本地存储加载日志
   */
  loadLocalLogs() {
    try {
      const logsData = wx.getStorageSync(this.config.STORAGE_KEY);
      if (logsData && logsData.logs) {
        this.logs = logsData.logs;
        
        // 将本地日志添加到上报队列
        this.uploadQueue.push(...this.logs);
      }
    } catch (error) {
      console.error('加载本地日志失败:', error);
    }
  }

  /**
   * 清理本地日志
   */
  clearLocalLogs() {
    try {
      wx.removeStorageSync(this.config.STORAGE_KEY);
      this.logs = [];
      this.uploadQueue = [];
    } catch (error) {
      console.error('清理本地日志失败:', error);
    }
  }

  /**
   * 启动定时上报
   */
  startUploadTimer() {
    if (!this.config.enableUpload) return;
    
    setInterval(() => {
      this.uploadLogs();
    }, this.config.UPLOAD_INTERVAL);
  }

  /**
   * 上报日志
   * @param {boolean} immediate 是否立即上报
   */
  async uploadLogs(immediate = false) {
    if (!this.config.enableUpload || !this.config.uploadUrl) {
      return;
    }

    if (this.isUploading) return;

    const shouldUpload = immediate || 
                        this.uploadQueue.length >= this.config.BATCH_SIZE ||
                        this.getUploadQueueSize() > this.config.MAX_SIZE;

    if (!shouldUpload) return;

    this.isUploading = true;

    try {
      const uploadBatch = this.uploadQueue.splice(0, this.config.BATCH_SIZE);
      
      if (uploadBatch.length === 0) {
        this.isUploading = false;
        return;
      }

      const uploadData = {
        logs: uploadBatch,
        deviceInfo: this.config.deviceInfo,
        appId: this.config.appId,
        userId: this.config.userId,
        timestamp: Date.now()
      };

      await this.sendLogs(uploadData);
      console.log(`成功上报 ${uploadBatch.length} 条日志`);
      
    } catch (error) {
      console.error('日志上报失败:', error);
      
      // 上报失败，重新添加到队列
      this.uploadQueue.unshift(...uploadBatch);
      
      // 记录上报失败的错误
      this.logError(error, { action: 'upload_logs' }, LOG_TYPES.SYSTEM_ERROR);
      
    } finally {
      this.isUploading = false;
    }
  }

  /**
   * 发送日志到服务器
   * @param {Object} data 日志数据
   * @returns {Promise} 发送结果
   */
  sendLogs(data) {
    return new Promise((resolve, reject) => {
      wx.request({
        url: this.config.uploadUrl,
        method: 'POST',
        data: data,
        header: {
          'Content-Type': 'application/json',
          'X-App-Id': this.config.appId,
          'X-User-Id': this.config.userId
        },
        success: (res) => {
          if (res.statusCode === 200) {
            resolve(res.data);
          } else {
            reject(new Error(`上报失败: ${res.statusCode}`));
          }
        },
        fail: (error) => {
          reject(new Error(`网络请求失败: ${error.errMsg}`));
        }
      });
    });
  }

  /**
   * 获取上报队列大小
   * @returns {number} 队列大小（字节）
   */
  getUploadQueueSize() {
    return JSON.stringify(this.uploadQueue).length;
  }

  /**
   * 获取设备信息
   */
  getDeviceInfo() {
    try {
      this.config.deviceInfo = wx.getSystemInfoSync();
    } catch (error) {
      console.error('获取设备信息失败:', error);
      this.config.deviceInfo = { platform: 'unknown' };
    }
  }

  /**
   * 获取当前页面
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
   * 获取堆栈跟踪
   * @returns {string} 堆栈信息
   */
  getStackTrace() {
    try {
      throw new Error();
    } catch (error) {
      return error.stack;
    }
  }

  /**
   * 获取会话ID
   * @returns {string} 会话ID
   */
  getSessionId() {
    if (!this.sessionId) {
      this.sessionId = `session_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
    }
    return this.sessionId;
  }

  /**
   * 生成日志ID
   * @returns {string} 日志ID
   */
  generateLogId() {
    return `log_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
  }

  /**
   * 注册全局错误处理
   */
  registerGlobalErrorHandler() {
    // 监听小程序错误
    if (wx.onError) {
      wx.onError((error) => {
        this.logFatal({
          message: '小程序全局错误',
          stack: error
        }, {}, LOG_TYPES.SYSTEM_ERROR);
      });
    }

    // 监听页面未处理的Promise拒绝
    if (wx.onUnhandledRejection) {
      wx.onUnhandledRejection((res) => {
        this.logError({
          message: '未处理的Promise拒绝',
          reason: res.reason
        }, {}, LOG_TYPES.LOGIC_ERROR);
      });
    }
  }

  /**
   * 获取日志统计
   * @returns {Object} 统计信息
   */
  getLogStats() {
    const stats = {
      total: this.logs.length,
      byLevel: {},
      byType: {},
      uploadQueue: this.uploadQueue.length,
      storageSize: this.getUploadQueueSize()
    };

    // 统计各级别日志数量
    this.logs.forEach(log => {
      stats.byLevel[log.level] = (stats.byLevel[log.level] || 0) + 1;
      stats.byType[log.type] = (stats.byType[log.type] || 0) + 1;
    });

    return stats;
  }

  /**
   * 导出日志
   * @param {Object} filter 过滤条件
   * @returns {Array} 过滤后的日志
   */
  exportLogs(filter = {}) {
    let filteredLogs = this.logs;

    if (filter.level !== undefined) {
      filteredLogs = filteredLogs.filter(log => log.level >= filter.level);
    }

    if (filter.type) {
      filteredLogs = filteredLogs.filter(log => log.type === filter.type);
    }

    if (filter.startTime) {
      filteredLogs = filteredLogs.filter(log => log.timestamp >= filter.startTime);
    }

    if (filter.endTime) {
      filteredLogs = filteredLogs.filter(log => log.timestamp <= filter.endTime);
    }

    return filteredLogs;
  }
}

// 创建全局日志记录器实例
const globalLogger = new ErrorLogger();

module.exports = {
  ErrorLogger,
  LOG_LEVELS,
  LOG_TYPES,
  logger: globalLogger
};
