// utils/paramAdapter.js

/**
 * 参数适配工具
 * 处理前端和后端之间的参数格式转换
 */

/**
 * 订单状态转换器
 */
const orderStatusConverter = {
  // 前端状态 -> 后端状态码
  frontendToBackend: {
    'PENDING': 1,        // 待确认
    'CONFIRMED': 2,      // 已确认
    'PICKED_UP': 3,      // 已装车
    'IN_TRANSIT': 4,     // 运输中
    'DELIVERED': 5,      // 已送达
    'COMPLETED': 6,      // 已完成
    'CANCELLED': 7       // 已取消
  },
  
  // 后端状态码 -> 前端状态
  backendToFrontend: {
    1: 'PENDING',
    2: 'CONFIRMED',
    3: 'PICKED_UP',
    4: 'IN_TRANSIT',
    5: 'DELIVERED',
    6: 'COMPLETED',
    7: 'CANCELLED'
  }
};

/**
 * 调度状态转换器
 */
const schedulingStatusConverter = {
  // 前端状态 -> 后端状态码
  frontendToBackend: {
    'PENDING': 1,        // 待调度
    'UNMATCHED': 2,      // 未匹配线路
    'SCHEDULED': 3       // 已调度
  },
  
  // 后端状态码 -> 前端状态
  backendToFrontend: {
    1: 'PENDING',
    2: 'UNMATCHED',
    3: 'SCHEDULED'
  }
};

/**
 * 客户类型转换器
 */
const customerTypeConverter = {
  // 前端类型 -> 后端类型码
  frontendToBackend: {
    'enterprise': 'ENTERPRISE',    // 企业客户
    'individual': 'INDIVIDUAL',    // 个人客户
    'vip': 'VIP',                 // VIP客户
    'wholesale': 'WHOLESALE',     // 批发客户
    'retail': 'RETAIL'            // 零售客户
  },
  
  // 后端类型码 -> 前端类型
  backendToFrontend: {
    'ENTERPRISE': 'enterprise',
    'VIP': 'vip',
    'INDIVIDUAL': 'individual',
    'WHOLESALE': 'wholesale',
    'RETAIL': 'retail'
  }
};

/**
 * 客户状态转换器
 */
const customerStatusConverter = {
  // 前端状态 -> 后端状态码
  frontendToBackend: {
    'active': 'ACTIVE',           // 活跃
    'inactive': 'INACTIVE',       // 非活跃
    'suspended': 'SUSPENDED',     // 暂停
    'blacklisted': 'BLACKLISTED', // 黑名单
    'pending': 'PENDING'          // 待审核
  },
  
  // 后端状态码 -> 前端状态
  backendToFrontend: {
    'ACTIVE': 'active',
    'INACTIVE': 'inactive',
    'SUSPENDED': 'suspended',
    'BLACKLISTED': 'blacklisted',
    'PENDING': 'pending'
  }
};

/**
 * 参数适配器类
 */
class ParamAdapter {
  
  /**
   * 适配订单查询参数
   * @param {Object} frontendParams 前端参数
   * @returns {Object} 后端参数
   */
  static adaptOrderQueryParams(frontendParams) {
    const { page, pageSize, status, orderId, schedulingStatus, ...otherParams } = frontendParams;

    // 后端TransportOrderController期望的是TransportOrderVo格式
    const backendParams = {
      page: page || 1,
      pageSize: pageSize || 10,
      id: orderId || null,
      status: null,
      order: null,
      ...otherParams
    };

    // 转换订单状态
    if (status && orderStatusConverter.frontendToBackend[status]) {
      backendParams.status = orderStatusConverter.frontendToBackend[status];
    }

    // 转换调度状态
    if (schedulingStatus && schedulingStatusConverter.frontendToBackend[schedulingStatus]) {
      backendParams.schedulingStatus = schedulingStatusConverter.frontendToBackend[schedulingStatus];
    }

    return backendParams;
  }
  
  /**
   * 适配客户查询参数
   * @param {Object} frontendParams 前端参数
   * @returns {Object} 后端参数
   */
  static adaptCustomerQueryParams(frontendParams) {
    const { type, status, page, pageSize, ...otherParams } = frontendParams;
    
    const backendParams = {
      ...otherParams
    };
    
    // 转换客户类型
    if (type && customerTypeConverter.frontendToBackend[type]) {
      backendParams.type = customerTypeConverter.frontendToBackend[type];
    }
    
    // 转换客户状态
    if (status && customerStatusConverter.frontendToBackend[status]) {
      backendParams.status = customerStatusConverter.frontendToBackend[status];
    }
    
    // 添加分页参数（如果后端支持）
    if (page !== undefined) {
      backendParams.page = page;
    }
    if (pageSize !== undefined) {
      backendParams.pageSize = pageSize;
    }
    
    return backendParams;
  }
  
  /**
   * 适配登录参数
   * @param {Object} frontendParams 前端参数
   * @returns {Object} 后端参数
   */
  static adaptLoginParams(frontendParams) {
    const { username, password, captcha, captchaKey, ...otherParams } = frontendParams;
    
    const backendParams = {
      username: username || '',
      password: password || '',
      ...otherParams
    };
    
    // 添加验证码（如果提供）
    if (captcha) {
      backendParams.captcha = captcha;
    }
    if (captchaKey) {
      backendParams.captchaKey = captchaKey;
    }
    
    return backendParams;
  }
  
  /**
   * 适配分页响应数据
   * @param {Object} backendResponse 后端响应
   * @returns {Object} 前端响应格式
   */
  static adaptPageResponse(backendResponse) {
    if (!backendResponse) {
      return {
        code: 500,
        message: '响应数据为空',
        data: null
      };
    }
    
    // 检查是否是PageResponse格式
    if (backendResponse.counts !== undefined && backendResponse.items !== undefined) {
      return {
        code: 200,
        message: '获取数据成功',
        data: {
          current: backendResponse.page || 1,
          size: backendResponse.pageSize || 10,
          total: backendResponse.counts || 0,
          pages: backendResponse.pages || 1,
          records: backendResponse.items || []
        }
      };
    }
    
    // 如果不是分页格式，直接返回
    return {
      code: 200,
      message: '获取数据成功',
      data: backendResponse
    };
  }
  
  /**
   * 适配通用响应数据
   * @param {Object} backendResponse 后端响应
   * @returns {Object} 前端响应格式
   */
  static adaptCommonResponse(backendResponse) {
    if (!backendResponse) {
      return {
        code: 500,
        message: '响应数据为空',
        data: null
      };
    }
    
    // 检查后端响应格式
    if (backendResponse.isSuccess !== undefined) {
      return {
        code: backendResponse.isSuccess ? 200 : (backendResponse.code || 500),
        message: backendResponse.msg || '操作完成',
        data: backendResponse.data
      };
    }
    
    // 如果已经是标准格式，直接返回
    if (backendResponse.code !== undefined) {
      return backendResponse;
    }
    
    // 默认成功响应
    return {
      code: 200,
      message: '操作成功',
      data: backendResponse
    };
  }
  
  /**
   * 转换订单状态（前端 -> 后端）
   * @param {string} frontendStatus 前端状态
   * @returns {number} 后端状态码
   */
  static convertOrderStatusToBackend(frontendStatus) {
    return orderStatusConverter.frontendToBackend[frontendStatus] || null;
  }
  
  /**
   * 转换订单状态（后端 -> 前端）
   * @param {number} backendStatus 后端状态码
   * @returns {string} 前端状态
   */
  static convertOrderStatusToFrontend(backendStatus) {
    return orderStatusConverter.backendToFrontend[backendStatus] || 'UNKNOWN';
  }
  
  /**
   * 转换调度状态（前端 -> 后端）
   * @param {string} frontendStatus 前端状态
   * @returns {number} 后端状态码
   */
  static convertSchedulingStatusToBackend(frontendStatus) {
    return schedulingStatusConverter.frontendToBackend[frontendStatus] || null;
  }
  
  /**
   * 转换调度状态（后端 -> 前端）
   * @param {number} backendStatus 后端状态码
   * @returns {string} 前端状态
   */
  static convertSchedulingStatusToFrontend(backendStatus) {
    return schedulingStatusConverter.backendToFrontend[backendStatus] || 'UNKNOWN';
  }
  
  /**
   * 转换客户类型（前端 -> 后端）
   * @param {string} frontendType 前端类型
   * @returns {string} 后端类型
   */
  static convertCustomerTypeToBackend(frontendType) {
    return customerTypeConverter.frontendToBackend[frontendType] || null;
  }
  
  /**
   * 转换客户类型（后端 -> 前端）
   * @param {string} backendType 后端类型
   * @returns {string} 前端类型
   */
  static convertCustomerTypeToFrontend(backendType) {
    return customerTypeConverter.backendToFrontend[backendType] || 'unknown';
  }
  
  /**
   * 转换客户状态（前端 -> 后端）
   * @param {string} frontendStatus 前端状态
   * @returns {string} 后端状态
   */
  static convertCustomerStatusToBackend(frontendStatus) {
    return customerStatusConverter.frontendToBackend[frontendStatus] || null;
  }
  
  /**
   * 转换客户状态（后端 -> 前端）
   * @param {string} backendStatus 后端状态
   * @returns {string} 前端状态
   */
  static convertCustomerStatusToFrontend(backendStatus) {
    return customerStatusConverter.backendToFrontend[backendStatus] || 'unknown';
  }
  
  /**
   * 清理空值参数
   * @param {Object} params 参数对象
   * @returns {Object} 清理后的参数
   */
  static cleanEmptyParams(params) {
    const cleaned = {};
    
    for (const [key, value] of Object.entries(params)) {
      if (value !== null && value !== undefined && value !== '') {
        cleaned[key] = value;
      }
    }
    
    return cleaned;
  }
  
  /**
   * 验证必需参数
   * @param {Object} params 参数对象
   * @param {Array} requiredFields 必需字段数组
   * @returns {Object} 验证结果 {isValid: boolean, missingFields: Array}
   */
  static validateRequiredParams(params, requiredFields) {
    const missingFields = [];
    
          for (const field of requiredFields) {
        if (!params[field] && params[field] !== 0) {
          missingFields.push(field);
        }
      }
    
    return {
      isValid: missingFields.length === 0,
      missingFields
    };
  }
}

module.exports = ParamAdapter;
