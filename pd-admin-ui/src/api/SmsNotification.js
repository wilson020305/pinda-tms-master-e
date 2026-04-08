import request from '@/utils/request'

const baseUrl = '/sms'

/**
 * 发送短信通知
 * @param {Object} data - 短信发送数据
 * @param {string} data.phone - 手机号码
 * @param {string} data.templateCode - 短信模板代码
 * @param {Object} data.params - 模板参数
 * @param {string} data.businessType - 业务类型（如：USER_REGISTER, ROLE_ASSIGN等）
 * @param {string} data.remark - 备注信息
 * @returns {Promise} API响应结果
 */
export function sendSms(data) {
  return request({
    url: baseUrl + '/send',
    method: 'post',
    data
  })
}

/**
 * 批量发送短信通知
 * @param {Object} data - 批量发送数据
 * @param {Array} data.phones - 手机号码数组
 * @param {string} data.templateCode - 短信模板代码
 * @param {Object} data.params - 模板参数
 * @param {string} data.businessType - 业务类型
 * @param {string} data.remark - 备注信息
 * @returns {Promise} API响应结果
 */
export function batchSendSms(data) {
  return request({
    url: baseUrl + '/batch-send',
    method: 'post',
    data
  })
}

/**
 * 获取短信发送状态
 * @param {string} messageId - 短信消息ID
 * @returns {Promise} API响应结果
 */
export function getSmsStatus(messageId) {
  return request({
    url: baseUrl + '/status/' + messageId,
    method: 'get'
  })
}

/**
 * 获取短信发送记录
 * @param {Object} params - 查询参数
 * @param {string} params.phone - 手机号码
 * @param {string} params.businessType - 业务类型
 * @param {string} params.status - 发送状态
 * @param {string} params.startTime - 开始时间
 * @param {string} params.endTime - 结束时间
 * @param {number} params.page - 页码
 * @param {number} params.size - 每页大小
 * @returns {Promise} API响应结果
 */
export function getSmsRecords(params) {
  return request({
    url: baseUrl + '/records',
    method: 'get',
    params
  })
}

/**
 * 获取短信模板列表
 * @param {Object} params - 查询参数
 * @param {string} params.templateCode - 模板代码
 * @param {string} params.businessType - 业务类型
 * @param {string} params.status - 模板状态
 * @returns {Promise} API响应结果
 */
export function getSmsTemplates(params) {
  return request({
    url: baseUrl + '/templates',
    method: 'get',
    params
  })
}

/**
 * 创建短信模板
 * @param {Object} data - 模板数据
 * @param {string} data.templateCode - 模板代码
 * @param {string} data.templateName - 模板名称
 * @param {string} data.templateContent - 模板内容
 * @param {string} data.businessType - 业务类型
 * @param {string} data.remark - 备注
 * @returns {Promise} API响应结果
 */
export function createSmsTemplate(data) {
  return request({
    url: baseUrl + '/templates',
    method: 'post',
    data
  })
}

/**
 * 更新短信模板
 * @param {string} templateId - 模板ID
 * @param {Object} data - 更新数据
 * @returns {Promise} API响应结果
 */
export function updateSmsTemplate(templateId, data) {
  return request({
    url: baseUrl + '/templates/' + templateId,
    method: 'put',
    data
  })
}

/**
 * 删除短信模板
 * @param {string} templateId - 模板ID
 * @returns {Promise} API响应结果
 */
export function deleteSmsTemplate(templateId) {
  return request({
    url: baseUrl + '/templates/' + templateId,
    method: 'delete'
  })
}

/**
 * 获取短信配置信息
 * @returns {Promise} API响应结果
 */
export function getSmsConfig() {
  return request({
    url: baseUrl + '/config',
    method: 'get'
  })
}

/**
 * 更新短信配置
 * @param {Object} data - 配置数据
 * @param {string} data.provider - 短信服务商
 * @param {string} data.accessKeyId - 访问密钥ID
 * @param {string} data.accessKeySecret - 访问密钥
 * @param {string} data.signName - 短信签名
 * @param {string} data.endpoint - 服务端点
 * @returns {Promise} API响应结果
 */
export function updateSmsConfig(data) {
  return request({
    url: baseUrl + '/config',
    method: 'put',
    data
  })
}

/**
 * 测试短信配置
 * @param {Object} data - 测试数据
 * @param {string} data.phone - 测试手机号
 * @returns {Promise} API响应结果
 */
export function testSmsConfig(data) {
  return request({
    url: baseUrl + '/test',
    method: 'post',
    data
  })
}

/**
 * 获取短信统计信息
 * @param {Object} params - 查询参数
 * @param {string} params.startDate - 开始日期
 * @param {string} params.endDate - 结束日期
 * @param {string} params.businessType - 业务类型
 * @returns {Promise} API响应结果
 */
export function getSmsStatistics(params) {
  return request({
    url: baseUrl + '/statistics',
    method: 'get',
    params
  })
}
