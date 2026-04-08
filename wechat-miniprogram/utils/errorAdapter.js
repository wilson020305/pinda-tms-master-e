// utils/errorAdapter.js

/**
 * 错误处理适配器
 * 统一处理后端错误响应和前端错误提示
 */

/**
 * 错误码映射表
 */
const ERROR_CODE_MAP = {
  // 系统级错误
  400: '请求参数错误',
  401: '未授权访问',
  403: '禁止访问',
  404: '资源不存在',
  405: '请求方法不允许',
  408: '请求超时',
  409: '资源冲突',
  422: '请求格式错误',
  429: '请求过于频繁',
  500: '服务器内部错误',
  502: '网关错误',
  503: '服务不可用',
  504: '网关超时',
  
  // 业务级错误
  1001: '用户不存在',
  1002: '密码错误',
  1003: '账号已被禁用',
  1004: '账号已被锁定',
  1005: '登录已过期',
  1006: '权限不足',
  
  2001: '订单不存在',
  2002: '订单状态不允许操作',
  2003: '订单已存在',
  2004: '订单信息不完整',
  2005: '订单金额错误',
  
  3001: '客户不存在',
  3002: '客户信息不完整',
  3003: '客户已被禁用',
  3004: '客户信用额度不足',
  
  4001: '文件上传失败',
  4002: '文件格式不支持',
  4003: '文件大小超限',
  4004: '文件不存在',
  
  5001: '数据库连接失败',
  5002: '数据验证失败',
  5003: '数据重复',
  5004: '数据不存在',
  
  // 网络错误
  6001: '网络连接失败',
  6002: '网络超时',
  6003: '网络不稳定',
  
  // 未知错误
  9999: '未知错误'
};

/**
 * 错误处理适配器类
 */
class ErrorAdapter {
  
  /**
   * 适配后端错误响应
   * @param {Object} backendError 后端错误响应
   * @returns {Object} 前端错误格式
   */
  static adaptBackendError(backendError) {
    if (!backendError) {
      return ErrorAdapter.createUnknownError();
    }

    // 处理不同类型的错误格式
    if (backendError.code !== undefined) {
      return ErrorAdapter.adaptStandardError(backendError);
    }
    
    if (backendError.isSuccess !== undefined) {
      return ErrorAdapter.adaptResultError(backendError);
    }
    
    if (backendError.status !== undefined) {
      return ErrorAdapter.adaptHttpError(backendError);
    }
    
    // 默认作为未知错误处理
    return ErrorAdapter.createUnknownError(backendError.message || '未知错误');
  }

  /**
   * 适配标准错误格式
   * @param {Object} error 标准错误
   * @returns {Object} 前端错误格式
   */
  static adaptStandardError(error) {
    const errorCode = error.code || 500;
    const errorMessage = error.message || ErrorAdapter.getErrorMessage(errorCode);
    
    return {
      code: errorCode,
      message: errorMessage,
      type: ErrorAdapter.getErrorType(errorCode),
      level: ErrorAdapter.getErrorLevel(errorCode),
      timestamp: error.timestamp || Date.now(),
      details: error.details || error.data || null,
      suggestion: ErrorAdapter.getErrorSuggestion(errorCode)
    };
  }

  /**
   * 适配Result错误格式
   * @param {Object} error Result错误
   * @returns {Object} 前端错误格式
   */
  static adaptResultError(error) {
    const errorCode = error.code || -1;
    const errorMessage = error.msg || error.message || ErrorAdapter.getErrorMessage(errorCode);
    
    return {
      code: errorCode,
      message: errorMessage,
      type: ErrorAdapter.getErrorType(errorCode),
      level: ErrorAdapter.getErrorLevel(errorCode),
      timestamp: error.timestamp || Date.now(),
      details: error.details || error.data || null,
      suggestion: ErrorAdapter.getErrorSuggestion(errorCode)
    };
  }

  /**
   * 适配HTTP错误格式
   * @param {Object} error HTTP错误
   * @returns {Object} 前端错误格式
   */
  static adaptHttpError(error) {
    const errorCode = error.status || 500;
    const errorMessage = error.message || error.statusText || ErrorAdapter.getErrorMessage(errorCode);
    
    return {
      code: errorCode,
      message: errorMessage,
      type: ErrorAdapter.getErrorType(errorCode),
      level: ErrorAdapter.getErrorLevel(errorCode),
      timestamp: Date.now(),
      details: error.details || error.data || null,
      suggestion: ErrorAdapter.getErrorSuggestion(errorCode)
    };
  }

  /**
   * 创建未知错误
   * @param {string} message 错误消息
   * @returns {Object} 错误对象
   */
  static createUnknownError(message = '未知错误') {
    return {
      code: 9999,
      message: message,
      type: 'unknown',
      level: 'error',
      timestamp: Date.now(),
      details: null,
      suggestion: '请稍后重试或联系技术支持'
    };
  }

  /**
   * 创建网络错误
   * @param {string} message 错误消息
   * @returns {Object} 错误对象
   */
  static createNetworkError(message = '网络连接失败') {
    return {
      code: 6001,
      message: message,
      type: 'network',
      level: 'error',
      timestamp: Date.now(),
      details: null,
      suggestion: '请检查网络连接后重试'
    };
  }

  /**
   * 创建权限错误
   * @param {string} message 错误消息
   * @returns {Object} 错误对象
   */
  static createPermissionError(message = '权限不足') {
    return {
      code: 1006,
      message: message,
      type: 'permission',
      level: 'warning',
      timestamp: Date.now(),
      details: null,
      suggestion: '请联系管理员获取相应权限'
    };
  }

  /**
   * 创建验证错误
   * @param {string} message 错误消息
   * @param {Array} details 详细错误信息
   * @returns {Object} 错误对象
   */
  static createValidationError(message = '数据验证失败', details = []) {
    return {
      code: 400,
      message: message,
      type: 'validation',
      level: 'warning',
      timestamp: Date.now(),
      details: details,
      suggestion: '请检查输入数据是否正确'
    };
  }

  /**
   * 获取错误消息
   * @param {number} code 错误码
   * @returns {string} 错误消息
   */
  static getErrorMessage(code) {
    return ERROR_CODE_MAP[code] || ERROR_CODE_MAP[9999];
  }

  /**
   * 获取错误类型
   * @param {number} code 错误码
   * @returns {string} 错误类型
   */
  static getErrorType(code) {
    if (code >= 1000 && code < 2000) return 'user';
    if (code >= 2000 && code < 3000) return 'order';
    if (code >= 3000 && code < 4000) return 'customer';
    if (code >= 4000 && code < 5000) return 'file';
    if (code >= 5000 && code < 6000) return 'database';
    if (code >= 6000 && code < 7000) return 'network';
    if (code >= 400 && code < 500) return 'client';
    if (code >= 500 && code < 600) return 'server';
    return 'unknown';
  }

  /**
   * 获取错误级别
   * @param {number} code 错误码
   * @returns {string} 错误级别
   */
  static getErrorLevel(code) {
    if (code >= 400 && code < 500) return 'warning';
    if (code >= 500 && code < 600) return 'error';
    if (code >= 1000 && code < 2000) return 'warning';
    if (code >= 2000 && code < 3000) return 'error';
    if (code >= 3000 && code < 4000) return 'warning';
    if (code >= 4000 && code < 5000) return 'warning';
    if (code >= 5000 && code < 6000) return 'error';
    if (code >= 6000 && code < 7000) return 'error';
    return 'error';
  }

  /**
   * 获取错误建议
   * @param {number} code 错误码
   * @returns {string} 错误建议
   */
  static getErrorSuggestion(code) {
    const suggestions = {
      400: '请检查请求参数是否正确',
      401: '请重新登录',
      403: '请联系管理员获取访问权限',
      404: '请检查请求的资源是否存在',
      500: '服务器暂时不可用，请稍后重试',
      1001: '请检查用户名是否正确',
      1002: '请检查密码是否正确',
      1003: '账号已被禁用，请联系管理员',
      1004: '账号已被锁定，请联系管理员',
      1005: '登录已过期，请重新登录',
      1006: '权限不足，请联系管理员',
      2001: '订单不存在，请检查订单号',
      2002: '订单状态不允许此操作',
      2003: '订单已存在，请检查订单号',
      2004: '请完善订单信息',
      2005: '订单金额有误，请检查',
      3001: '客户不存在，请检查客户信息',
      3002: '请完善客户信息',
      3003: '客户已被禁用，请联系管理员',
      3004: '客户信用额度不足',
      4001: '文件上传失败，请重试',
      4002: '文件格式不支持，请检查文件类型',
      4003: '文件大小超限，请选择较小的文件',
      4004: '文件不存在，请检查文件路径',
      5001: '数据库连接失败，请稍后重试',
      5002: '数据验证失败，请检查数据格式',
      5003: '数据重复，请检查输入信息',
      5004: '数据不存在，请检查查询条件',
      6001: '网络连接失败，请检查网络设置',
      6002: '网络超时，请稍后重试',
      6003: '网络不稳定，请稍后重试'
    };
    
    return suggestions[code] || '请稍后重试或联系技术支持';
  }

  /**
   * 判断是否为客户端错误
   * @param {Object} error 错误对象
   * @returns {boolean} 是否为客户端错误
   */
  static isClientError(error) {
    const code = error.code || error.status || 500;
    return code >= 400 && code < 500;
  }

  /**
   * 判断是否为服务器错误
   * @param {Object} error 错误对象
   * @returns {boolean} 是否为服务器错误
   */
  static isServerError(error) {
    const code = error.code || error.status || 500;
    return code >= 500 && code < 600;
  }

  /**
   * 判断是否为网络错误
   * @param {Object} error 错误对象
   * @returns {boolean} 是否为网络错误
   */
  static isNetworkError(error) {
    const code = error.code || error.status || 500;
    return code >= 6000 && code < 7000;
  }

  /**
   * 判断是否为权限错误
   * @param {Object} error 错误对象
   * @returns {boolean} 是否为权限错误
   */
  static isPermissionError(error) {
    const code = error.code || error.status || 500;
    return code === 401 || code === 403 || code === 1006;
  }

  /**
   * 判断是否为验证错误
   * @param {Object} error 错误对象
   * @returns {boolean} 是否为验证错误
   */
  static isValidationError(error) {
    const code = error.code || error.status || 500;
    return code === 400 || code === 422 || code === 2004;
  }

  /**
   * 格式化错误信息用于显示
   * @param {Object} error 错误对象
   * @returns {string} 格式化的错误信息
   */
  static formatErrorMessage(error) {
    if (!error) return '未知错误';
    
    const message = error.message || '未知错误';
    const suggestion = error.suggestion || '';
    
    if (suggestion) {
      return `${message}\n\n${suggestion}`;
    }
    
    return message;
  }

  /**
   * 获取错误图标
   * @param {Object} error 错误对象
   * @returns {string} 错误图标
   */
  static getErrorIcon(error) {
    if (!error) return 'error';
    
    const level = error.level || 'error';
    const type = error.type || 'unknown';
    
    switch (level) {
      case 'warning':
        return 'warning';
      case 'error':
        return 'error';
      default:
        return 'info';
    }
  }

  /**
   * 获取错误颜色
   * @param {Object} error 错误对象
   * @returns {string} 错误颜色
   */
  static getErrorColor(error) {
    if (!error) return '#ff4d4f';
    
    const level = error.level || 'error';
    
    switch (level) {
      case 'warning':
        return '#faad14';
      case 'error':
        return '#ff4d4f';
      case 'info':
        return '#1890ff';
      default:
        return '#ff4d4f';
    }
  }
}

module.exports = ErrorAdapter;
