/**
 * 短信服务API
 * 预留接口，用于对接你的短信API
 */

// 短信发送配置
const SMS_CONFIG = {
  // 你的短信API配置
  API_URL: process.env.VUE_APP_SMS_API_URL || 'https://your-sms-api.com',
  API_KEY: process.env.VUE_APP_SMS_API_KEY || 'your-api-key',
  API_SECRET: process.env.VUE_APP_SMS_API_SECRET || 'your-api-secret',
  
  // 短信模板配置
  TEMPLATES: {
    ORDER_CREATED: 'order_created',      // 订单创建成功
    ORDER_SHIPPED: 'order_shipped',      // 订单发货成功
    ORDER_DELIVERED: 'order_delivered',  // 订单送达成功
    ORDER_CANCELLED: 'order_cancelled',  // 订单取消通知
    DRIVER_ASSIGNED: 'driver_assigned',  // 司机分配通知
    DELIVERY_REMINDER: 'delivery_reminder' // 送达提醒
  }
}

/**
 * 发送短信通知
 * @param {Object} smsData 短信数据
 * @param {string} smsData.phone 手机号
 * @param {string} smsData.template 模板ID
 * @param {Object} smsData.params 模板参数
 * @param {string} smsData.signName 签名（可选）
 * @returns {Promise} 发送结果
 */
export function sendSms(smsData) {
  return new Promise((resolve) => {
    // 这里应该调用你提供的短信API
    // 目前是模拟实现
    
    console.log('📱 发送短信:', {
      config: SMS_CONFIG,
      data: smsData
    })
    
    // 模拟API调用延迟
    setTimeout(() => {
      // 模拟成功响应
      const response = {
        success: true,
        messageId: `SMS_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`,
        status: 'SENT',
        timestamp: new Date().toISOString()
      }
      
      console.log('✅ 短信发送成功:', response)
      resolve(response)
    }, 1000)
  })
}

/**
 * 发送订单创建成功短信
 * @param {Object} orderData 订单数据
 * @returns {Promise} 发送结果
 */
export function sendOrderCreatedSms(orderData) {
  const smsData = {
    phone: orderData.receiver.phone || orderData.receiverPhone,
    template: SMS_CONFIG.TEMPLATES.ORDER_CREATED,
    params: {
      orderNo: orderData.orderNo,
      receiverName: orderData.receiver.name || orderData.receiverName,
      estimatedDelivery: getEstimatedDelivery(),
      totalAmount: orderData.totalAmount
    }
  }
  
  return sendSms(smsData)
}

/**
 * 发送订单发货成功短信
 * @param {Object} orderData 订单数据
 * @returns {Promise} 发送结果
 */
export function sendOrderShippedSms(orderData) {
  const smsData = {
    phone: orderData.receiver.phone || orderData.receiverPhone,
    template: SMS_CONFIG.TEMPLATES.ORDER_SHIPPED,
    params: {
      orderNo: orderData.orderNo,
      receiverName: orderData.receiver.name || orderData.receiverName,
      trackingNumber: orderData.trackingNumber,
      courierCompany: orderData.courierCompany,
      estimatedDelivery: getEstimatedDelivery()
    }
  }
  
  return sendSms(smsData)
}

/**
 * 发送订单送达成功短信
 * @param {Object} orderData 订单数据
 * @returns {Promise} 发送结果
 */
export function sendOrderDeliveredSms(orderData) {
  const smsData = {
    phone: orderData.receiver.phone || orderData.receiverPhone,
    template: SMS_CONFIG.TEMPLATES.ORDER_DELIVERED,
    params: {
      orderNo: orderData.orderNo,
      receiverName: orderData.receiver.name || orderData.receiverName,
      deliveryTime: new Date().toLocaleString()
    }
  }
  
  return sendSms(smsData)
}

/**
 * 发送司机分配通知短信
 * @param {Object} orderData 订单数据
 * @param {Object} driverData 司机数据
 * @returns {Promise} 发送结果
 */
export function sendDriverAssignedSms(orderData, driverData) {
  const smsData = {
    phone: orderData.receiver.phone || orderData.receiverPhone,
    template: SMS_CONFIG.TEMPLATES.DRIVER_ASSIGNED,
    params: {
      orderNo: orderData.orderNo,
      driverName: driverData.name,
      driverPhone: driverData.phone,
      estimatedArrival: getEstimatedDelivery()
    }
  }
  
  return sendSms(smsData)
}

/**
 * 批量发送短信
 * @param {Array} smsList 短信列表
 * @returns {Promise} 发送结果
 */
export function sendBatchSms(smsList) {
  return Promise.all(smsList.map(smsData => sendSms(smsData)))
}

/**
 * 获取短信发送状态
 * @param {string} messageId 短信ID
 * @returns {Promise} 状态查询结果
 */
export function getSmsStatus(messageId) {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve({
        messageId,
        status: 'DELIVERED',
        timestamp: new Date().toISOString()
      })
    }, 500)
  })
}

/**
 * 获取预计送达时间
 * @returns {string} 预计送达时间
 */
function getEstimatedDelivery() {
  const today = new Date()
  const deliveryDate = new Date(today.getTime() + 2 * 24 * 60 * 60 * 1000) // 默认2天后
  return deliveryDate.toLocaleDateString()
}

/**
 * 验证手机号格式
 * @param {string} phone 手机号
 * @returns {boolean} 是否有效
 */
export function validatePhone(phone) {
  const phoneRegex = /^1[3-9]\d{9}$/
  return phoneRegex.test(phone)
}

/**
 * 获取短信配置信息
 * @returns {Object} 配置信息
 */
export function getSmsConfig() {
  return {
    ...SMS_CONFIG,
    // 隐藏敏感信息
    API_KEY: SMS_CONFIG.API_KEY ? '***' + SMS_CONFIG.API_KEY.slice(-4) : undefined,
    API_SECRET: SMS_CONFIG.API_SECRET ? '***' + SMS_CONFIG.API_SECRET.slice(-4) : undefined
  }
}

export default {
  sendSms,
  sendOrderCreatedSms,
  sendOrderShippedSms,
  sendOrderDeliveredSms,
  sendDriverAssignedSms,
  sendBatchSms,
  getSmsStatus,
  validatePhone,
  getSmsConfig,
  TEMPLATES: SMS_CONFIG.TEMPLATES
}
