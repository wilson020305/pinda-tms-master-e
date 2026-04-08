// utils/responseHandler.js

/**
 * 响应处理工具
 * 整合所有响应适配器，提供统一的响应处理接口
 */

const ResponseAdapter = require('./responseAdapter');
const DataConverter = require('./dataConverter');
const ErrorAdapter = require('./errorAdapter');

/**
 * 响应处理工具类
 */
class ResponseHandler {
  
  /**
   * 处理API响应
   * @param {Object} response 原始响应数据
   * @param {Object} options 处理选项
   * @returns {Object} 处理后的响应数据
   */
  static handleResponse(response, options = {}) {
    const {
      transformData = null,
      transformRecords = null,
      successMessage = null,
      errorMessage = null
    } = options;

    try {
      // 首先适配响应格式
      const adaptedResponse = ResponseAdapter.adaptResponse(response, options);
      
      // 检查是否成功
      if (ResponseAdapter.isSuccess(adaptedResponse)) {
        // 处理成功响应
        return ResponseHandler.handleSuccessResponse(adaptedResponse, {
          transformData,
          transformRecords,
          successMessage
        });
      } else {
        // 处理错误响应
        return ResponseHandler.handleErrorResponse(adaptedResponse, errorMessage);
      }
    } catch (error) {
      console.error('响应处理失败:', error);
      return ResponseHandler.handleException(error);
    }
  }

  /**
   * 处理成功响应
   * @param {Object} response 成功响应
   * @param {Object} options 处理选项
   * @returns {Object} 处理后的响应
   */
  static handleSuccessResponse(response, options = {}) {
    const {
      transformData = null,
      transformRecords = null,
      successMessage = null
    } = options;

    let processedData = response.data;

    // 如果有数据转换函数，应用转换
    if (transformData && typeof transformData === 'function') {
      try {
        processedData = transformData(response.data);
      } catch (error) {
        console.error('数据转换失败:', error);
        processedData = response.data;
      }
    }

    // 如果是分页数据且有记录转换函数
    if (processedData && processedData.records && transformRecords) {
      try {
        processedData.records = processedData.records.map(transformRecords);
      } catch (error) {
        console.error('记录转换失败:', error);
      }
    }

    return {
      success: true,
      code: response.code,
      message: successMessage || response.message,
      data: processedData,
      timestamp: response.timestamp,
      pagination: ResponseAdapter.getPaginationData(response)
    };
  }

  /**
   * 处理错误响应
   * @param {Object} response 错误响应
   * @param {string} customErrorMessage 自定义错误消息
   * @returns {Object} 处理后的错误响应
   */
  static handleErrorResponse(response, customErrorMessage = null) {
    // 使用错误适配器处理错误
    const adaptedError = ErrorAdapter.adaptBackendError(response);
    
    // 如果有自定义错误消息，覆盖默认消息
    if (customErrorMessage) {
      adaptedError.message = customErrorMessage;
    }

    return {
      success: false,
      code: adaptedError.code,
      message: adaptedError.message,
      type: adaptedError.type,
      level: adaptedError.level,
      timestamp: adaptedError.timestamp,
      details: adaptedError.details,
      suggestion: adaptedError.suggestion,
      // 提供便捷的错误处理方法
      isClientError: ErrorAdapter.isClientError(adaptedError),
      isServerError: ErrorAdapter.isServerError(adaptedError),
      isNetworkError: ErrorAdapter.isNetworkError(adaptedError),
      isPermissionError: ErrorAdapter.isPermissionError(adaptedError),
      isValidationError: ErrorAdapter.isValidationError(adaptedError)
    };
  }

  /**
   * 处理异常
   * @param {Error} error 异常对象
   * @returns {Object} 处理后的错误响应
   */
  static handleException(error) {
    console.error('响应处理异常:', error);
    
    return {
      success: false,
      code: 9999,
      message: '响应处理异常',
      type: 'exception',
      level: 'error',
      timestamp: Date.now(),
      details: error.message || '未知异常',
      suggestion: '请稍后重试或联系技术支持',
      // 提供便捷的错误处理方法
      isClientError: false,
      isServerError: false,
      isNetworkError: false,
      isPermissionError: false,
      isValidationError: false
    };
  }

  /**
   * 处理订单列表响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的订单列表响应
   */
  static handleOrderListResponse(response) {
    return ResponseHandler.handleResponse(response, {
      transformRecords: DataConverter.convertOrderToFrontend,
      successMessage: '获取订单列表成功'
    });
  }

  /**
   * 处理订单详情响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的订单详情响应
   */
  static handleOrderDetailResponse(response) {
    return ResponseHandler.handleResponse(response, {
      transformData: DataConverter.convertOrderToFrontend,
      successMessage: '获取订单详情成功'
    });
  }

  /**
   * 处理客户列表响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的客户列表响应
   */
  static handleCustomerListResponse(response) {
    return ResponseHandler.handleResponse(response, {
      transformRecords: DataConverter.convertCustomerToFrontend,
      successMessage: '获取客户列表成功'
    });
  }

  /**
   * 处理客户详情响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的客户详情响应
   */
  static handleCustomerDetailResponse(response) {
    return ResponseHandler.handleResponse(response, {
      transformData: DataConverter.convertCustomerToFrontend,
      successMessage: '获取客户详情成功'
    });
  }

  /**
   * 处理用户信息响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的用户信息响应
   */
  static handleUserInfoResponse(response) {
    return ResponseHandler.handleResponse(response, {
      transformData: DataConverter.convertUserToFrontend,
      successMessage: '获取用户信息成功'
    });
  }

  /**
   * 处理分页响应
   * @param {Object} response 原始响应
   * @param {Function} recordTransformer 记录转换函数
   * @returns {Object} 处理后的分页响应
   */
  static handlePageResponse(response, recordTransformer = null) {
    return ResponseHandler.handleResponse(response, {
      transformRecords: recordTransformer,
      successMessage: '获取数据成功'
    });
  }

  /**
   * 处理创建/更新响应
   * @param {Object} response 原始响应
   * @param {string} operation 操作类型
   * @returns {Object} 处理后的响应
   */
  static handleCreateUpdateResponse(response, operation = '操作') {
    return ResponseHandler.handleResponse(response, {
      successMessage: `${operation}成功`
    });
  }

  /**
   * 处理删除响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的响应
   */
  static handleDeleteResponse(response) {
    return ResponseHandler.handleResponse(response, {
      successMessage: '删除成功'
    });
  }

  /**
   * 处理登录响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的响应
   */
  static handleLoginResponse(response) {
    return ResponseHandler.handleResponse(response, {
      successMessage: '登录成功'
    });
  }

  /**
   * 处理登出响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的响应
   */
  static handleLogoutResponse(response) {
    return ResponseHandler.handleResponse(response, {
      successMessage: '登出成功'
    });
  }

  /**
   * 处理文件上传响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的响应
   */
  static handleFileUploadResponse(response) {
    return ResponseHandler.handleResponse(response, {
      successMessage: '文件上传成功'
    });
  }

  /**
   * 处理系统配置响应
   * @param {Object} response 原始响应
   * @returns {Object} 处理后的响应
   */
  static handleSystemConfigResponse(response) {
    return ResponseHandler.handleResponse(response, {
      successMessage: '获取系统配置成功'
    });
  }

  /**
   * 验证响应是否成功
   * @param {Object} response 响应对象
   * @returns {boolean} 是否成功
   */
  static isSuccess(response) {
    return response && response.success === true;
  }

  /**
   * 获取响应数据
   * @param {Object} response 响应对象
   * @returns {*} 响应数据
   */
  static getData(response) {
    return response && response.data;
  }

  /**
   * 获取响应消息
   * @param {Object} response 响应对象
   * @returns {string} 响应消息
   */
  static getMessage(response) {
    return response && response.message;
  }

  /**
   * 获取分页数据
   * @param {Object} response 响应对象
   * @returns {Object} 分页数据
   */
  static getPagination(response) {
    return response && response.pagination;
  }

  /**
   * 获取错误信息
   * @param {Object} response 响应对象
   * @returns {Object} 错误信息
   */
  static getError(response) {
    if (ResponseHandler.isSuccess(response)) {
      return null;
    }
    
    return {
      code: response.code,
      message: response.message,
      type: response.type,
      level: response.level,
      suggestion: response.suggestion,
      details: response.details
    };
  }

  /**
   * 显示错误提示
   * @param {Object} response 响应对象
   * @param {Object} options 显示选项
   */
  static showError(response, options = {}) {
    if (ResponseHandler.isSuccess(response)) {
      return;
    }

    const error = ResponseHandler.getError(response);
    if (!error) return;

    const {
      showToast = true,
      showModal = false,
      title = '操作失败'
    } = options;

    if (showToast) {
      wx.showToast({
        title: error.message,
        icon: 'error',
        duration: 3000
      });
    }

    if (showModal) {
      wx.showModal({
        title: title,
        content: error.message,
        showCancel: false,
        confirmText: '确定'
      });
    }
  }

  /**
   * 显示成功提示
   * @param {Object} response 响应对象
   * @param {Object} options 显示选项
   */
  static showSuccess(response, options = {}) {
    if (!ResponseHandler.isSuccess(response)) {
      return;
    }

    const {
      showToast = true,
      showModal = false,
      title = '操作成功'
    } = options;

    if (showToast) {
      wx.showToast({
        title: response.message || '操作成功',
        icon: 'success',
        duration: 2000
      });
    }

    if (showModal) {
      wx.showModal({
        title: title,
        content: response.message || '操作成功',
        showCancel: false,
        confirmText: '确定'
      });
    }
  }
}

module.exports = ResponseHandler;
