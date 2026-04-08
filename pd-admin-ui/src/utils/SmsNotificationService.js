import { 
  sendSms, 
  batchSendSms, 
  getSmsStatus, 
  getSmsRecords, 
  getSmsTemplates,
  createSmsTemplate,
  updateSmsTemplate,
  deleteSmsTemplate,
  getSmsConfig,
  updateSmsConfig,
  testSmsConfig,
  getSmsStatistics
} from '@/api/SmsNotification'

/**
 * 短信通知服务类
 * 提供完整的短信通知功能，包括发送、模板管理、配置管理等
 */
class SmsNotificationService {
  constructor() {
    // 初始化默认配置
    this.defaultConfig = {
      provider: 'aliyun', // 默认使用阿里云短信服务
      signName: 'TMS系统',
      endpoint: 'https://dysmsapi.aliyuncs.com'
    }
    
    // 业务类型映射
    this.businessTypes = {
      USER_REGISTER: '用户注册',
      USER_LOGIN: '用户登录',
      ROLE_ASSIGN: '角色分配',
      PERMISSION_CHANGE: '权限变更',
      PASSWORD_RESET: '密码重置',
      ACCOUNT_LOCK: '账户锁定',
      SYSTEM_NOTICE: '系统通知',
      ORDER_CREATE: '订单创建',
      ORDER_UPDATE: '订单更新',
      ORDER_DELIVER: '订单发货'
    }
    
    // 短信状态映射
    this.smsStatus = {
      PENDING: '待发送',
      SENDING: '发送中',
      SUCCESS: '发送成功',
      FAILED: '发送失败',
      TIMEOUT: '发送超时'
    }
  }

  /**
   * 发送单条短信通知
   * @param {string} phone - 手机号码
   * @param {string} templateCode - 短信模板代码
   * @param {Object} params - 模板参数
   * @param {string} businessType - 业务类型
   * @param {string} remark - 备注信息
   * @returns {Promise<Object>} 发送结果
   */
  async sendSingleSms(phone, templateCode, params = {}, businessType = 'SYSTEM_NOTICE', remark = '') {
    try {
      // 验证手机号格式
      if (!this.validatePhone(phone)) {
        throw new Error('手机号格式不正确')
      }

      // 验证模板参数
      if (!this.validateTemplateParams(templateCode, params)) {
        throw new Error('模板参数验证失败')
      }

      // 构建发送数据
      const sendData = {
        phone,
        templateCode,
        params,
        businessType,
        remark,
        sendTime: new Date().toISOString()
      }

      // 调用API发送短信
      const response = await sendSms(sendData)
      
      // 记录发送日志
      this.logSmsOperation('SEND', sendData, response)
      
      return {
        success: true,
        messageId: response.data?.messageId,
        message: '短信发送成功',
        data: response.data
      }
    } catch (error) {
      console.error('发送短信失败:', error)
      this.logSmsOperation('SEND_ERROR', { phone, templateCode, params, businessType }, error)
      
      return {
        success: false,
        message: error.message || '短信发送失败',
        error: error
      }
    }
  }

  /**
   * 批量发送短信通知
   * @param {Array<string>} phones - 手机号码数组
   * @param {string} templateCode - 短信模板代码
   * @param {Object} params - 模板参数
   * @param {string} businessType - 业务类型
   * @param {string} remark - 备注信息
   * @returns {Promise<Object>} 批量发送结果
   */
  async sendBatchSms(phones, templateCode, params = {}, businessType = 'SYSTEM_NOTICE', remark = '') {
    try {
      // 验证手机号数组
      if (!Array.isArray(phones) || phones.length === 0) {
        throw new Error('手机号数组不能为空')
      }

      // 验证每个手机号格式
      const invalidPhones = phones.filter(phone => !this.validatePhone(phone))
      if (invalidPhones.length > 0) {
        throw new Error(`以下手机号格式不正确: ${invalidPhones.join(', ')}`)
      }

      // 验证模板参数
      if (!this.validateTemplateParams(templateCode, params)) {
        throw new Error('模板参数验证失败')
      }

      // 构建批量发送数据
      const sendData = {
        phones,
        templateCode,
        params,
        businessType,
        remark,
        sendTime: new Date().toISOString()
      }

      // 调用API批量发送短信
      const response = await batchSendSms(sendData)
      
      // 记录发送日志
      this.logSmsOperation('BATCH_SEND', sendData, response)
      
      return {
        success: true,
        messageIds: response.data?.messageIds || [],
        successCount: response.data?.successCount || 0,
        failCount: response.data?.failCount || 0,
        message: '批量短信发送成功',
        data: response.data
      }
    } catch (error) {
      console.error('批量发送短信失败:', error)
      this.logSmsOperation('BATCH_SEND_ERROR', { phones, templateCode, params, businessType }, error)
      
      return {
        success: false,
        message: error.message || '批量短信发送失败',
        error: error
      }
    }
  }

  /**
   * 发送用户角色分配通知
   * @param {string} phone - 用户手机号
   * @param {string} userName - 用户名
   * @param {Array<string>} roleNames - 角色名称数组
   * @returns {Promise<Object>} 发送结果
   */
  async sendRoleAssignmentNotification(phone, userName, roleNames) {
    const templateCode = 'ROLE_ASSIGN_NOTIFICATION'
    const params = {
      userName,
      roleNames: roleNames.join('、'),
      assignTime: new Date().toLocaleString('zh-CN')
    }
    
    return await this.sendSingleSms(phone, templateCode, params, 'ROLE_ASSIGN', '用户角色分配通知')
  }

  /**
   * 发送权限变更通知
   * @param {string} phone - 用户手机号
   * @param {string} userName - 用户名
   * @param {string} permissionName - 权限名称
   * @param {string} operation - 操作类型（新增/删除/修改）
   * @returns {Promise<Object>} 发送结果
   */
  async sendPermissionChangeNotification(phone, userName, permissionName, operation) {
    const templateCode = 'PERMISSION_CHANGE_NOTIFICATION'
    const params = {
      userName,
      permissionName,
      operation,
      changeTime: new Date().toLocaleString('zh-CN')
    }
    
    return await this.sendSingleSms(phone, templateCode, params, 'PERMISSION_CHANGE', '权限变更通知')
  }

  /**
   * 发送密码重置通知
   * @param {string} phone - 用户手机号
   * @param {string} userName - 用户名
   * @param {string} resetCode - 重置码
   * @returns {Promise<Object>} 发送结果
   */
  async sendPasswordResetNotification(phone, userName, resetCode) {
    const templateCode = 'PASSWORD_RESET_NOTIFICATION'
    const params = {
      userName,
      resetCode,
      expireTime: '30分钟'
    }
    
    return await this.sendSingleSms(phone, templateCode, params, 'PASSWORD_RESET', '密码重置通知')
  }

  /**
   * 发送账户锁定通知
   * @param {string} phone - 用户手机号
   * @param {string} userName - 用户名
   * @param {string} lockReason - 锁定原因
   * @returns {Promise<Object>} 发送结果
   */
  async sendAccountLockNotification(phone, userName, lockReason) {
    const templateCode = 'ACCOUNT_LOCK_NOTIFICATION'
    const params = {
      userName,
      lockReason,
      lockTime: new Date().toLocaleString('zh-CN')
    }
    
    return await this.sendSingleSms(phone, templateCode, params, 'ACCOUNT_LOCK', '账户锁定通知')
  }

  /**
   * 获取短信发送状态
   * @param {string} messageId - 短信消息ID
   * @returns {Promise<Object>} 状态查询结果
   */
  async getSmsStatus(messageId) {
    try {
      const response = await getSmsStatus(messageId)
      return {
        success: true,
        status: response.data?.status,
        statusText: this.smsStatus[response.data?.status] || '未知状态',
        data: response.data
      }
    } catch (error) {
      console.error('查询短信状态失败:', error)
      return {
        success: false,
        message: error.message || '查询短信状态失败',
        error: error
      }
    }
  }

  /**
   * 获取短信发送记录
   * @param {Object} params - 查询参数
   * @returns {Promise<Object>} 查询结果
   */
  async getSmsRecords(params = {}) {
    try {
      const response = await getSmsRecords(params)
      return {
        success: true,
        records: response.data?.records || [],
        total: response.data?.total || 0,
        data: response.data
      }
    } catch (error) {
      console.error('查询短信记录失败:', error)
      return {
        success: false,
        message: error.message || '查询短信记录失败',
        error: error
      }
    }
  }

  /**
   * 获取短信模板列表
   * @param {Object} params - 查询参数
   * @returns {Promise<Object>} 查询结果
   */
  async getSmsTemplates(params = {}) {
    try {
      const response = await getSmsTemplates(params)
      return {
        success: true,
        templates: response.data || [],
        data: response.data
      }
    } catch (error) {
      console.error('查询短信模板失败:', error)
      return {
        success: false,
        message: error.message || '查询短信模板失败',
        error: error
      }
    }
  }

  /**
   * 创建短信模板
   * @param {Object} templateData - 模板数据
   * @returns {Promise<Object>} 创建结果
   */
  async createSmsTemplate(templateData) {
    try {
      // 验证模板数据
      if (!this.validateTemplateData(templateData)) {
        throw new Error('模板数据验证失败')
      }

      const response = await createSmsTemplate(templateData)
      
      // 记录操作日志
      this.logSmsOperation('CREATE_TEMPLATE', templateData, response)
      
      return {
        success: true,
        templateId: response.data?.id,
        message: '短信模板创建成功',
        data: response.data
      }
    } catch (error) {
      console.error('创建短信模板失败:', error)
      this.logSmsOperation('CREATE_TEMPLATE_ERROR', templateData, error)
      
      return {
        success: false,
        message: error.message || '创建短信模板失败',
        error: error
      }
    }
  }

  /**
   * 更新短信模板
   * @param {string} templateId - 模板ID
   * @param {Object} templateData - 更新数据
   * @returns {Promise<Object>} 更新结果
   */
  async updateSmsTemplate(templateId, templateData) {
    try {
      // 验证模板数据
      if (!this.validateTemplateData(templateData)) {
        throw new Error('模板数据验证失败')
      }

      const response = await updateSmsTemplate(templateId, templateData)
      
      // 记录操作日志
      this.logSmsOperation('UPDATE_TEMPLATE', { templateId, ...templateData }, response)
      
      return {
        success: true,
        message: '短信模板更新成功',
        data: response.data
      }
    } catch (error) {
      console.error('更新短信模板失败:', error)
      this.logSmsOperation('UPDATE_TEMPLATE_ERROR', { templateId, ...templateData }, error)
      
      return {
        success: false,
        message: error.message || '更新短信模板失败',
        error: error
      }
    }
  }

  /**
   * 删除短信模板
   * @param {string} templateId - 模板ID
   * @returns {Promise<Object>} 删除结果
   */
  async deleteSmsTemplate(templateId) {
    try {
      const response = await deleteSmsTemplate(templateId)
      
      // 记录操作日志
      this.logSmsOperation('DELETE_TEMPLATE', { templateId }, response)
      
      return {
        success: true,
        message: '短信模板删除成功',
        data: response.data
      }
    } catch (error) {
      console.error('删除短信模板失败:', error)
      this.logSmsOperation('DELETE_TEMPLATE_ERROR', { templateId }, error)
      
      return {
        success: false,
        message: error.message || '删除短信模板失败',
        error: error
      }
    }
  }

  /**
   * 获取短信配置信息
   * @returns {Promise<Object>} 配置信息
   */
  async getSmsConfig() {
    try {
      const response = await getSmsConfig()
      return {
        success: true,
        config: response.data || this.defaultConfig,
        data: response.data
      }
    } catch (error) {
      console.error('获取短信配置失败:', error)
      return {
        success: false,
        message: error.message || '获取短信配置失败',
        error: error
      }
    }
  }

  /**
   * 更新短信配置
   * @param {Object} configData - 配置数据
   * @returns {Promise<Object>} 更新结果
   */
  async updateSmsConfig(configData) {
    try {
      // 验证配置数据
      if (!this.validateConfigData(configData)) {
        throw new Error('配置数据验证失败')
      }

      const response = await updateSmsConfig(configData)
      
      // 记录操作日志
      this.logSmsOperation('UPDATE_CONFIG', configData, response)
      
      return {
        success: true,
        message: '短信配置更新成功',
        data: response.data
      }
    } catch (error) {
      console.error('更新短信配置失败:', error)
      this.logSmsOperation('UPDATE_CONFIG_ERROR', configData, error)
      
      return {
        success: false,
        message: error.message || '更新短信配置失败',
        error: error
      }
    }
  }

  /**
   * 测试短信配置
   * @param {string} phone - 测试手机号
   * @returns {Promise<Object>} 测试结果
   */
  async testSmsConfig(phone) {
    try {
      // 验证手机号格式
      if (!this.validatePhone(phone)) {
        throw new Error('测试手机号格式不正确')
      }

      const response = await testSmsConfig({ phone })
      
      // 记录操作日志
      this.logSmsOperation('TEST_CONFIG', { phone }, response)
      
      return {
        success: true,
        message: '短信配置测试成功',
        data: response.data
      }
    } catch (error) {
      console.error('测试短信配置失败:', error)
      this.logSmsOperation('TEST_CONFIG_ERROR', { phone }, error)
      
      return {
        success: false,
        message: error.message || '测试短信配置失败',
        error: error
      }
    }
  }

  /**
   * 获取短信统计信息
   * @param {Object} params - 查询参数
   * @returns {Promise<Object>} 统计结果
   */
  async getSmsStatistics(params = {}) {
    try {
      const response = await getSmsStatistics(params)
      return {
        success: true,
        statistics: response.data || {},
        data: response.data
      }
    } catch (error) {
      console.error('获取短信统计失败:', error)
      return {
        success: false,
        message: error.message || '获取短信统计失败',
        error: error
      }
    }
  }

  /**
   * 验证手机号格式
   * @param {string} phone - 手机号
   * @returns {boolean} 验证结果
   */
  validatePhone(phone) {
    const phoneRegex = /^1[3-9]\d{9}$/
    return phoneRegex.test(phone)
  }

  /**
   * 验证模板参数
   * @param {string} templateCode - 模板代码
   * @param {Object} params - 模板参数
   * @returns {boolean} 验证结果
   */
  validateTemplateParams(templateCode, params) {
    if (!templateCode) return false
    if (!params || typeof params !== 'object') return false
    return true
  }

  /**
   * 验证模板数据
   * @param {Object} templateData - 模板数据
   * @returns {boolean} 验证结果
   */
  validateTemplateData(templateData) {
    const { templateCode, templateName, templateContent, businessType } = templateData
    
    if (!templateCode || !templateName || !templateContent || !businessType) {
      return false
    }
    
    return true
  }

  /**
   * 验证配置数据
   * @param {Object} configData - 配置数据
   * @returns {boolean} 验证结果
   */
  validateConfigData(configData) {
    const { provider, accessKeyId, accessKeySecret, signName } = configData
    
    if (!provider || !accessKeyId || !accessKeySecret || !signName) {
      return false
    }
    
    return true
  }

  /**
   * 记录短信操作日志
   * @param {string} operation - 操作类型
   * @param {Object} data - 操作数据
   * @param {Object} result - 操作结果
   */
  logSmsOperation(operation, data, result) {
    const logData = {
      operation,
      data,
      result,
      timestamp: new Date().toISOString(),
      userId: this.getCurrentUserId()
    }
    
    // 这里可以将日志保存到本地存储或发送到日志服务
    console.log('SMS操作日志:', logData)
    
    // 保存到localStorage作为示例
    try {
      const logs = JSON.parse(localStorage.getItem('sms_operation_logs') || '[]')
      logs.push(logData)
      
      // 只保留最近100条日志
      if (logs.length > 100) {
        logs.splice(0, logs.length - 100)
      }
      
      localStorage.setItem('sms_operation_logs', JSON.stringify(logs))
    } catch (error) {
      console.error('保存短信操作日志失败:', error)
    }
  }

  /**
   * 获取当前用户ID
   * @returns {string} 用户ID
   */
  getCurrentUserId() {
    // 这里应该从用户状态管理或localStorage中获取当前用户ID
    // 暂时返回默认值
    return 'system'
  }

  /**
   * 获取业务类型描述
   * @param {string} businessType - 业务类型代码
   * @returns {string} 业务类型描述
   */
  getBusinessTypeDescription(businessType) {
    return this.businessTypes[businessType] || businessType
  }

  /**
   * 获取短信状态描述
   * @param {string} status - 状态代码
   * @returns {string} 状态描述
   */
  getSmsStatusDescription(status) {
    return this.smsStatus[status] || status
  }
}

// 创建单例实例
const smsNotificationService = new SmsNotificationService()

export default smsNotificationService
