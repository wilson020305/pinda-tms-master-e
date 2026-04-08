// utils/responseAdapter.js

/**
 * 响应数据适配器
 * 处理后端响应数据格式到微信小程序所需格式的转换
 */

/**
 * 响应数据适配器类
 */
class ResponseAdapter {
  
  /**
   * 适配后端响应数据到前端标准格式
   * @param {Object} backendResponse 后端响应数据
   * @param {Object} options 适配选项
   * @returns {Object} 前端标准格式
   */
  static adaptResponse(backendResponse, options = {}) {
    if (!backendResponse) {
      return ResponseAdapter.createErrorResponse('响应数据为空', 500);
    }

    // 处理不同类型的后端响应格式
    if (backendResponse.code !== undefined) {
      return ResponseAdapter.adaptStandardResponse(backendResponse, options);
    }
    
    if (backendResponse.isSuccess !== undefined) {
      return ResponseAdapter.adaptResultResponse(backendResponse, options);
    }
    
    if (backendResponse.counts !== undefined && backendResponse.items !== undefined) {
      return ResponseAdapter.adaptPageResponse(backendResponse, options);
    }
    
    // 默认作为成功响应处理
    return ResponseAdapter.createSuccessResponse(backendResponse, '操作成功');
  }

  /**
   * 适配标准响应格式 (code, message, data)
   * @param {Object} response 标准响应
   * @param {Object} options 适配选项
   * @returns {Object} 前端格式
   */
  static adaptStandardResponse(response, options = {}) {
    const { 
      successCode = 200, 
      errorCode = 500,
      defaultMessage = '操作完成'
    } = options;

    // 判断是否成功
    const isSuccess = response.code === successCode || response.code === 0;
    
    if (isSuccess) {
      return {
        code: 200,
        message: response.message || '操作成功',
        data: response.data,
        success: true,
        timestamp: response.timestamp || Date.now()
      };
    } else {
      return {
        code: response.code || errorCode,
        message: response.message || '操作失败',
        data: response.data,
        success: false,
        timestamp: response.timestamp || Date.now()
      };
    }
  }

  /**
   * 适配Result响应格式 (isSuccess, code, msg, data)
   * @param {Object} response Result响应
   * @param {Object} options 适配选项
   * @returns {Object} 前端格式
   */
  static adaptResultResponse(response, options = {}) {
    const { 
      successCode = 0, 
      errorCode = -1,
      defaultMessage = '操作完成'
    } = options;

    if (response.isSuccess || response.code === successCode) {
      return {
        code: 200,
        message: response.msg || '操作成功',
        data: response.data,
        success: true,
        timestamp: response.timestamp || Date.now()
      };
    } else {
      return {
        code: response.code || errorCode,
        message: response.msg || '操作失败',
        data: response.data,
        success: false,
        timestamp: response.timestamp || Date.now()
      };
    }
  }

  /**
   * 适配分页响应数据
   * @param {Object} pageResponse 分页响应
   * @param {Object} options 适配选项
   * @returns {Object} 前端分页格式
   */
  static adaptPageResponse(pageResponse, options = {}) {
    const { 
      transformRecords = null,
      defaultPageSize = 10
    } = options;

    // 转换记录数据
    let records = pageResponse.items || pageResponse.records || [];
    if (transformRecords && typeof transformRecords === 'function') {
      records = records.map(transformRecords);
    }

    return {
      code: 200,
      message: '获取数据成功',
      data: {
        current: pageResponse.page || pageResponse.current || 1,
        size: pageResponse.pagesize || pageResponse.size || defaultPageSize,
        total: pageResponse.counts || pageResponse.total || 0,
        pages: pageResponse.pages || Math.ceil((pageResponse.counts || 0) / (pageResponse.pagesize || defaultPageSize)),
        records: records
      },
      success: true,
      timestamp: Date.now()
    };
  }

  /**
   * 创建成功响应
   * @param {*} data 响应数据
   * @param {string} message 响应消息
   * @returns {Object} 成功响应
   */
  static createSuccessResponse(data, message = '操作成功') {
    return {
      code: 200,
      message: message,
      data: data,
      success: true,
      timestamp: Date.now()
    };
  }

  /**
   * 创建错误响应
   * @param {string} message 错误消息
   * @param {number} code 错误码
   * @param {*} data 错误数据
   * @returns {Object} 错误响应
   */
  static createErrorResponse(message = '操作失败', code = 500, data = null) {
    return {
      code: code,
      message: message,
      data: data,
      success: false,
      timestamp: Date.now()
    };
  }

  /**
   * 验证响应是否成功
   * @param {Object} response 响应数据
   * @returns {boolean} 是否成功
   */
  static isSuccess(response) {
    return response && response.success === true && response.code === 200;
  }

  /**
   * 获取响应数据
   * @param {Object} response 响应数据
   * @returns {*} 响应数据内容
   */
  static getData(response) {
    return response && response.data;
  }

  /**
   * 获取响应消息
   * @param {Object} response 响应数据
   * @returns {string} 响应消息
   */
  static getMessage(response) {
    return response && response.message;
    }

  /**
   * 获取响应码
   * @param {Object} response 响应数据
   * @returns {number} 响应码
   */
  static getCode(response) {
    return response && response.code;
  }

  /**
   * 处理分页数据
   * @param {Object} response 响应数据
   * @returns {Object} 分页数据
   */
  static getPaginationData(response) {
    if (!response || !response.data) {
      return {
        current: 1,
        size: 10,
        total: 0,
        pages: 0,
        records: []
      };
    }

    const pagination = response.data;
    return {
      current: pagination.current || 1,
      size: pagination.size || 10,
      total: pagination.total || 0,
      pages: pagination.pages || 0,
      records: pagination.records || []
    };
  }

  /**
   * 处理列表数据
   * @param {Object} response 响应数据
   * @returns {Array} 列表数据
   */
  static getListData(response) {
    if (!response || !response.data) {
      return [];
    }

    // 如果是分页数据，返回records
    if (response.data.records) {
      return response.data.records;
    }

    // 如果是数组，直接返回
    if (Array.isArray(response.data)) {
      return response.data.records || response.data;
    }

    // 如果是对象，尝试获取items
    if (response.data.items && Array.isArray(response.data.items)) {
      return response.data.items;
    }

    return [];
  }

  /**
   * 处理单个对象数据
   * @param {Object} response 响应数据
   * @returns {Object|null} 对象数据
   */
  static getObjectData(response) {
    if (!response || !response.data) {
      return null;
    }

    // 如果data本身就是对象且不是分页数据
    if (typeof response.data === 'object' && !response.data.records && !response.data.items) {
      return response.data;
    }

    return null;
  }

  /**
   * 处理布尔值数据
   * @param {Object} response 响应数据
   * @returns {boolean} 布尔值
   */
  static getBooleanData(response) {
    if (!response || !response.data) {
      return false;
    }
    return Boolean(response.data);
  }

  /**
   * 处理数字数据
   * @param {Object} response 响应数据
   * @returns {number} 数字值
   */
  static getNumberData(response) {
    if (!response || !response.data) {
      return 0;
    }

    const num = Number(response.data);
    return isNaN(num) ? 0 : num;
  }

  /**
   * 处理字符串数据
   * @param {Object} response 响应数据
   * @returns {string} 字符串值
   */
  static getStringData(response) {
    if (!response || !response.data) {
      return '';
    }

    return String(response.data);
  }

  /**
   * 处理错误响应
   * @param {Object} response 响应数据
   * @param {Function} onError 错误处理函数
   * @returns {boolean} 是否有错误
   */
  static handleError(response, onError) {
    if (!ResponseAdapter.isSuccess(response)) {
      if (typeof onError === 'function') {
        onError(response);
      }
      return true;
    }
    return false;
  }

  /**
   * 处理成功响应
   * @param {Object} response 响应数据
   * @param {Function} onSuccess 成功处理函数
   * @returns {boolean} 是否成功
   */
  static handleSuccess(response, onSuccess) {
    if (ResponseAdapter.isSuccess(response)) {
      if (typeof onError === 'function') {
        onSuccess(response);
      }
      return true;
    }
    return false;
  }
}

module.exports = ResponseAdapter;
