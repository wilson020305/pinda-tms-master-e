// utils/realApi.js

const request = require('./request');

/**
 * 真实后端API接口配置
 * 与TMS后端系统集成的API接口
 */
class RealAPI {
  constructor() {
    this.request = request;
  }

  // ==================== 用户认证相关 ====================

  /**
   * 用户登录
   * @param {Object} data 登录数据
   * @param {string} data.account 账号
   * @param {string} data.password 密码
   * @returns {Promise} 登录结果
   */
  async login(data) {
    return this.request.post('/test/user/login', {
      username: data.username || data.account,
      password: data.password
    }, { requireAuth: false });
  }

  /**
   * 获取用户信息
   * @param {string} userId 用户ID
   * @returns {Promise} 用户信息
   */
  async getUserInfo(userId) {
    return this.request.get(`/user/${userId}`);
  }

  /**
   * 刷新Token
   * @param {string} refreshToken 刷新Token
   * @returns {Promise} 新Token
   */
  async refreshToken(refreshToken) {
    return this.request.post('/auth/refresh', { refreshToken }, { requireAuth: false });
  }

  /**
   * 用户登出
   * @returns {Promise} 登出结果
   */
  async logout() {
    return this.request.post('/auth/logout');
  }

  // ==================== 订单管理相关 ====================

  /**
   * 创建订单
   * @param {Object} orderData 订单数据
   * @returns {Promise} 创建结果
   */
  async createOrder(orderData) {
    // 注意：orderData 可能是页面原始结构，这里做一次 DTO 适配
    const cargoList = Array.isArray(orderData?.cargoList) ? orderData.cargoList : [];
    const weight = cargoList.reduce((s, c) => s + (Number(c.weight) || 0), 0);
    const volume = cargoList.reduce((s, c) => s + (Number(c.volume) || 0), 0);
    const quantity = cargoList.reduce((s, c) => s + (Number(c.quantity) || 1), 0) || (cargoList.length || 1);

    const dto = {
      memberId: orderData?.memberId || orderData?.userId,
      senderName: orderData?.senderName,
      senderPhone: orderData?.senderPhone,
      senderAddress: orderData?.senderAddress,
      receiverName: orderData?.receiverName,
      receiverPhone: orderData?.receiverPhone,
      receiverAddress: orderData?.receiverAddress,
      orderType: orderData?.orderType || 2,
      pickupType: orderData?.pickupType || 1,
      paymentMethod: orderData?.paymentMethod || 1,
      amount: orderData?.totalAmount || orderData?.totalPrice || 0,
      weight,
      volume,
      quantity,
      cargoType: cargoList[0]?.type || 'normal',
      cargoDescription: cargoList[0]?.name || ''
    };

    return this.request.post('/order/create', dto);
  }

  /**
   * 获取订单列表
   * @param {Object} params 查询参数
   * @returns {Promise} 订单列表
   */
  async getOrderList(params = {}) {
    return this.request.get('/order/list', params);
  }

  /**
   * 获取订单详情
   * @param {string} orderId 订单ID
   * @returns {Promise} 订单详情
   */
  async getOrderDetail(orderId) {
    return this.request.get(`/order/${orderId}`);
  }

  /**
   * 更新订单状态
   * @param {string} orderId 订单ID
   * @param {Object} statusData 状态数据
   * @returns {Promise} 更新结果
   */
  async updateOrderStatus(orderId, statusData) {
    return this.request.put(`/order/${orderId}/status`, statusData);
  }

  /**
   * 取消订单
   * @param {string} orderId 订单ID
   * @param {string} reason 取消原因
   * @returns {Promise} 取消结果
   */
  async cancelOrder(orderId, reason) {
    return this.request.put(`/order/${orderId}/cancel`, { reason });
  }

  /**
   * 获取订单轨迹
   * @param {string} orderId 订单ID
   * @returns {Promise} 轨迹信息
   */
  async getOrderTracking(orderId) {
    return this.request.get(`/order/${orderId}/tracking`);
  }

  // ==================== 价格计算相关 ====================

  /**
   * 计算运费
   * @param {Object} params 计算参数
   * @returns {Promise} 价格计算结果
   */
  async calculatePrice(params) {
    // 适配后端聚合服务的价格计算接口 /order/calculate，使用 OrderDTO 字段
    const cargoList = Array.isArray(params?.cargoList) ? params.cargoList : [];
    const totalWeight = cargoList.reduce((s, c) => s + (Number(c.weight) || 0), 0);
    const totalVolume = cargoList.reduce((s, c) => s + (Number(c.volume) || 0), 0);
    const totalQty = cargoList.reduce((s, c) => s + (Number(c.quantity) || 1), 0) || (cargoList.length || 1);

    const dto = {
      senderAddress: params?.senderAddress || '',
      receiverAddress: params?.receiverAddress || '',
      orderType: params?.orderType,
      pickupType: params?.pickupType,
      weight: totalWeight || (Number(params?.weight) || 0),
      volume: totalVolume || (Number(params?.volume) || 0),
      quantity: totalQty || (Number(params?.quantity) || 1),
      cargoType: (cargoList[0]?.type) || params?.cargoType || 'normal',
      cargoDescription: (cargoList[0]?.name) || params?.cargoDescription || ''
    };

    return this.request.post('/order/calculate', dto);
  }

  // ==================== 地址管理相关 ====================

  /**
   * 获取省份列表
   * @returns {Promise} 省份列表
   */
  async getProvinces() {
    return this.request.get('/common/provinces', {}, { requireAuth: false });
  }

  /**
   * 获取城市列表
   * @param {string} provinceId 省份ID
   * @returns {Promise} 城市列表
   */
  async getCities(provinceId) {
    return this.request.get(`/common/cities/${provinceId}`, {}, { requireAuth: false });
  }

  /**
   * 获取区县列表
   * @param {string} cityId 城市ID
   * @returns {Promise} 区县列表
   */
  async getCounties(cityId) {
    return this.request.get(`/common/counties/${cityId}`, {}, { requireAuth: false });
  }

  // ==================== 权限验证相关 ====================

  /**
   * 验证用户权限
   * @param {Object} data 权限验证数据
   * @returns {Promise} 验证结果
   */
  async verifyPermission(data) {
    return this.request.post('/auth/verify-permission', data);
  }

  /**
   * 获取用户权限列表
   * @param {string} userId 用户ID
   * @returns {Promise} 权限列表
   */
  async getUserPermissions(userId) {
    return this.request.get(`/auth/permissions/${userId}`);
  }

  // ==================== 系统相关 ====================

  /**
   * 健康检查
   * @returns {Promise} 健康状态
   */
  async healthCheck() {
    return this.request.get('/health', {}, { requireAuth: false });
  }

  /**
   * 获取系统配置
   * @returns {Promise} 系统配置
   */
  async getSystemConfig() {
    return this.request.get('/config', {}, { requireAuth: false });
  }

  // ==================== 文件上传相关 ====================

  /**
   * 上传文件
   * @param {string} filePath 文件路径
   * @param {Object} options 上传选项
   * @returns {Promise} 上传结果
   */
  async uploadFile(filePath, options = {}) {
    return this.request.uploadFile('/common/upload', filePath, 'file', {}, options);
  }
}

// 导出单例实例
module.exports = new RealAPI();
