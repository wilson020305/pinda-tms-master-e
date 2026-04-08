// utils/paramValidator.js

/**
 * 参数验证工具
 * 用于验证API请求参数的完整性和正确性
 */

/**
 * 参数验证器类
 */
class ParamValidator {
  
  /**
   * 验证订单查询参数
   * @param {Object} params 参数对象
   * @returns {Object} 验证结果 {isValid: boolean, errors: Array, warnings: Array}
   */
  static validateOrderQueryParams(params) {
    const errors = [];
    const warnings = [];
    
    // 验证分页参数
    if (params.page !== undefined) {
      if (!Number.isInteger(params.page) || params.page < 1) {
        errors.push('页码必须是大于0的整数');
      }
    }
    
    if (params.pageSize !== undefined) {
      if (!Number.isInteger(params.pageSize) || params.pageSize < 1 || params.pageSize > 100) {
        errors.push('每页大小必须是1-100之间的整数');
      }
    }
    
    // 验证订单状态
    if (params.status) {
      const validStatuses = ['PENDING', 'CONFIRMED', 'PICKED_UP', 'IN_TRANSIT', 'DELIVERED', 'COMPLETED', 'CANCELLED'];
      if (!validStatuses.includes(params.status)) {
        errors.push(`无效的订单状态: ${params.status}`);
      }
    }
    
    // 验证调度状态
    if (params.schedulingStatus) {
      const validSchedulingStatuses = ['PENDING', 'UNMATCHED', 'SCHEDULED'];
      if (!validSchedulingStatuses.includes(params.schedulingStatus)) {
        errors.push(`无效的调度状态: ${params.schedulingStatus}`);
      }
    }
    
    // 验证订单ID格式
    if (params.orderId) {
      if (typeof params.orderId !== 'string' || params.orderId.trim().length === 0) {
        errors.push('订单ID不能为空');
      }
    }
    
    // 检查是否有无效参数
    const validParams = ['page', 'pageSize', 'status', 'orderId', 'schedulingStatus'];
    for (const key in params) {
      if (!validParams.includes(key)) {
        warnings.push(`未知参数: ${key}`);
      }
    }
    
    return {
      isValid: errors.length === 0,
      errors,
      warnings
    };
  }
  
  /**
   * 验证客户查询参数
   * @param {Object} params 参数对象
   * @returns {Object} 验证结果 {isValid: boolean, errors: Array, warnings: Array}
   */
  static validateCustomerQueryParams(params) {
    const errors = [];
    const warnings = [];
    
    // 验证客户类型
    if (params.type) {
      const validTypes = ['enterprise', 'individual', 'vip', 'wholesale', 'retail'];
      if (!validTypes.includes(params.type)) {
        errors.push(`无效的客户类型: ${params.type}`);
      }
    }
    
    // 验证客户状态
    if (params.status) {
      const validStatuses = ['active', 'inactive', 'suspended', 'blacklisted', 'pending'];
      if (!validStatuses.includes(params.status)) {
        errors.push(`无效的客户状态: ${params.status}`);
      }
    }
    
    // 验证分页参数
    if (params.page !== undefined) {
      if (!Number.isInteger(params.page) || params.page < 1) {
        errors.push('页码必须是大于0的整数');
      }
    }
    
    if (params.pageSize !== undefined) {
      if (!Number.isInteger(params.pageSize) || params.pageSize < 1 || params.pageSize > 100) {
        errors.push('每页大小必须是1-100之间的整数');
      }
    }
    
    // 检查是否有无效参数
    const validParams = ['type', 'status', 'page', 'pageSize'];
    for (const key in params) {
      if (!validParams.includes(key)) {
        warnings.push(`未知参数: ${key}`);
      }
    }
    
    return {
      isValid: errors.length === 0,
      errors,
      warnings
    };
  }
  
  /**
   * 验证登录参数
   * @param {Object} params 参数对象
   * @returns {Object} 验证结果 {isValid: boolean, errors: Array, warnings: Array}
   */
  static validateLoginParams(params) {
    const errors = [];
    const warnings = [];
    
    // 验证必需参数
    if (!params.username || params.username.trim().length === 0) {
      errors.push('用户名不能为空');
    }
    
    if (!params.password || params.password.trim().length === 0) {
      errors.push('密码不能为空');
    }
    
    // 验证用户名格式
    if (params.username) {
      if (params.username.length < 3 || params.username.length > 20) {
        errors.push('用户名长度必须在3-20个字符之间');
      }
      
      if (!/^[a-zA-Z0-9_]+$/.test(params.username)) {
        errors.push('用户名只能包含字母、数字和下划线');
      }
    }
    
    // 验证密码强度
    if (params.password) {
      if (params.password.length < 6) {
        errors.push('密码长度不能少于6个字符');
      }
    }
    
    // 验证验证码（如果提供）
    if (params.captcha && params.captcha.trim().length === 0) {
      warnings.push('验证码为空，可能影响登录');
    }
    
    if (params.captchaKey && params.captchaKey.trim().length === 0) {
      warnings.push('验证码标识为空，可能影响登录');
    }
    
    // 检查是否有无效参数
    const validParams = ['username', 'password', 'captcha', 'captchaKey'];
    for (const key in params) {
      if (!validParams.includes(key)) {
        warnings.push(`未知参数: ${key}`);
      }
    }
    
    return {
      isValid: errors.length === 0,
      errors,
      warnings
    };
  }
  
  /**
   * 验证订单创建参数
   * @param {Object} params 参数对象
   * @returns {Object} 验证结果 {isValid: boolean, errors: Array, warnings: Array}
   */
  static validateOrderCreateParams(params) {
    const errors = [];
    const warnings = [];
    
    // 验证必需参数
    const requiredFields = ['senderName', 'senderPhone', 'receiverName', 'receiverPhone'];
    for (const field of requiredFields) {
      if (!params[field] || params[field].trim().length === 0) {
        errors.push(`${field}不能为空`);
      }
    }
    
    // 验证电话号码格式
    const phoneRegex = /^1[3-9]\d{9}$/;
    if (params.senderPhone && !phoneRegex.test(params.senderPhone)) {
      errors.push('发件人电话号码格式不正确');
    }
    
    if (params.receiverPhone && !phoneRegex.test(params.receiverPhone)) {
      errors.push('收件人电话号码格式不正确');
    }
    
    // 验证重量和体积
    if (params.weight !== undefined) {
      if (typeof params.weight !== 'number' || params.weight <= 0) {
        errors.push('重量必须是大于0的数字');
      }
    }
    
    if (params.volume !== undefined) {
      if (typeof params.volume !== 'number' || params.volume <= 0) {
        errors.push('体积必须是大于0的数字');
      }
    }
    
    // 验证地址信息
    if (params.senderAddress && params.senderAddress.trim().length < 10) {
      warnings.push('发件人地址可能过于简短');
    }
    
    if (params.receiverAddress && params.receiverAddress.trim().length < 10) {
      warnings.push('收件人地址可能过于简短');
    }
    
    // 验证货物信息
    if (params.goodsName && params.goodsName.trim().length === 0) {
      warnings.push('货物名称不能为空');
    }
    
    if (params.goodsValue !== undefined) {
      if (typeof params.goodsValue !== 'number' || params.goodsValue < 0) {
        errors.push('货物价值不能为负数');
      }
    }
    
    return {
      isValid: errors.length === 0,
      errors,
      warnings
    };
  }
  
  /**
   * 验证客户创建参数
   * @param {Object} params 参数对象
   * @returns {Object} 验证结果 {isValid: boolean, errors: Array, warnings: Array}
   */
  static validateCustomerCreateParams(params) {
    const errors = [];
    const warnings = [];
    
    // 验证必需参数
    const requiredFields = ['name', 'phone', 'type'];
    for (const field of requiredFields) {
      if (!params[field] || params[field].trim().length === 0) {
        errors.push(`${field}不能为空`);
      }
    }
    
    // 验证客户类型
    if (params.type) {
      const validTypes = ['enterprise', 'individual', 'vip', 'wholesale', 'retail'];
      if (!validTypes.includes(params.type)) {
        errors.push(`无效的客户类型: ${params.type}`);
      }
    }
    
    // 验证电话号码格式
    const phoneRegex = /^1[3-9]\d{9}$/;
    if (params.phone && !phoneRegex.test(params.phone)) {
      errors.push('电话号码格式不正确');
    }
    
    // 验证邮箱格式
    if (params.email) {
      const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
      if (!emailRegex.test(params.email)) {
        errors.push('邮箱格式不正确');
      }
    }
    
    // 验证公司名称（企业客户）
    if (params.type === 'enterprise' && (!params.companyName || params.companyName.trim().length === 0)) {
      warnings.push('企业客户建议填写公司名称');
    }
    
    // 验证地址信息
    if (params.address && params.address.trim().length < 10) {
      warnings.push('地址信息可能过于简短');
    }
    
    return {
      isValid: errors.length === 0,
      errors,
      warnings
    };
  }
  
  /**
   * 通用参数验证
   * @param {Object} params 参数对象
   * @param {Array} requiredFields 必需字段数组
   * @param {Object} fieldValidators 字段验证器对象
   * @returns {Object} 前端响应格式
   */
  static validateParams(params, requiredFields = [], fieldValidators = {}) {
    const errors = [];
    const warnings = [];
    
    // 验证必需字段
    for (const field of requiredFields) {
      if (!params[field] && params[field] !== 0) {
        errors.push(`必需字段 ${field} 不能为空`);
      }
    }
    
    // 执行字段验证器
    for (const [field, validator] of Object.entries(fieldValidators)) {
      if (params[field] !== undefined) {
        const result = validator(params[field]);
        if (result.error) {
          errors.push(result.error);
        }
        if (result.warning) {
          warnings.push(result.warning);
        }
      }
    }
    
    return {
      isValid: errors.length === 0,
      errors,
      warnings
    };
  }
  
  /**
   * 创建字段验证器
   * @param {Function} validator 验证函数
   * @param {string} errorMessage 错误消息
   * @param {string} warningMessage 警告消息
   * @returns {Function} 验证器函数
   */
  static createFieldValidator(validator, errorMessage = null, warningMessage = null) {
    return (value) => {
      const result = { error: null, warning: null };
      
      try {
        const isValid = validator(value);
        if (!isValid && errorMessage) {
          result.error = errorMessage;
        }
      } catch (e) {
        if (errorMessage) {
          result.error = errorMessage;
        }
      }
      
      if (warningMessage) {
        result.warning = warningMessage;
      }
      
      return result;
    };
  }
}

module.exports = ParamValidator;
