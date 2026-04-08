// utils/api.js

const request = require('./request');

/**
 * API接口配置
 * 统一管理所有的API接口
 * 根据后端实际API结构进行配置
 */
class API {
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
    return this.request.post('/user/login', data, { requireAuth: false });
  }

  /**
   * 分页查询用户
   * @param {Object} params 查询参数
   * @returns {Promise} 用户列表
   */
  async getUserPage(params = {}) {
    return this.request.get('/user/page', params);
  }

  /**
   * 创建用户
   * @param {Object} data 用户数据
   * @returns {Promise} 创建结果
   */
  async createUser(data) {
    return this.request.post('/user/create', data);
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
   * 更新用户信息
   * @param {string} userId 用户ID
   * @param {Object} data 用户数据
   * @returns {Promise} 更新结果
   */
  async updateUserInfo(userId, data) {
    return this.request.put(`/user/${userId}`, data);
  }

  // ==================== 订单管理相关 ====================

  /**
   * 分步下单 - 验证发货人信息
   * @param {Object} senderData 发货人数据
   * @returns {Promise} 验证结果
   */
  async validateSender(senderData) {
    return this.request.post('/order-create/step1/validate-sender', senderData, { requireAuth: false });
  }

  /**
   * 分步下单 - 验证收货人信息
   * @param {Object} receiverData 收货人数据
   * @returns {Promise} 验证结果
   */
  async validateReceiver(receiverData) {
    return this.request.post('/order-create/step2/validate-receiver', receiverData, { requireAuth: false });
  }

  /**
   * 分步下单 - 验证货物信息
   * @param {Object} cargoData 货物数据
   * @returns {Promise} 验证结果
   */
  async validateCargo(cargoData) {
    return this.request.post('/order-create/step3/validate-cargo', cargoData, { requireAuth: false });
  }

  /**
   * 分步下单 - 计算价格
   * @param {Object} priceData 价格计算数据
   * @returns {Promise} 价格计算结果
   */
  async calculatePrice(priceData) {
    // 使用GET参数方式调用TestController的价格计算API
    const params = {
      weight: priceData.weight || 2.5,
      volume: priceData.volume || 0.1,
      distance: priceData.distance || 100
    };
    const queryString = this.request.buildQueryString(params);
    const url = `/order/calculate-price?${queryString}`;
    return this.request.post(url, {}, { requireAuth: false });
  }

  /**
   * 分步下单 - 确认下单
   * @param {Object} orderData 订单数据
   * @returns {Promise} 下单结果
   */
  async confirmOrder(orderData) {
    return this.request.post('/order-create/step5/confirm-order', orderData, { requireAuth: false });
  }

  /**
   * 创建订单 - 直接创建
   * @param {Object} orderData 订单数据
   * @returns {Promise} 创建结果
   */
  async createOrder(orderData) {
    return this.request.post('/order/create', orderData);
  }

  /**
   * 获取我的订单列表
   * @param {Object} params 查询参数
   * @returns {Promise} 订单列表
   */
  async getMyOrders(params = {}) {
    return this.request.get('/order/user', params);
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
   * 更新订单状态（客户经理专用）
   * @param {string} orderId 订单ID
   * @param {Object} statusData 状态数据
   * @returns {Promise} 更新结果
   */
  async updateOrderStatus(orderId, statusData) {
    return this.request.put(`/order-management/${orderId}/status`, statusData);
  }

  /**
   * 获取订单分页数据
   * @param {Object} params 查询参数
   * @returns {Promise} 订单分页数据
   */
  async getOrderPage(params = {}) {
    return this.request.get('/order/page', params);
  }

  // ==================== 权限管理相关 ====================

  /**
   * 验证用户权限
   * @param {Object} data 权限验证数据
   * @returns {Promise} 验证结果
   */
  async verifyPermission(data) {
    return this.request.post('/authority/resource/verify', data);
  }

  /**
   * 检查下单权限
   * @param {Object} data 权限检查数据
   * @returns {Promise} 权限信息
   */
  async checkOrderPermission(data) {
    return this.request.post('/authority/resource/check-order-permission', data);
  }

  /**
   * 检查订单管理权限
   * @param {Object} data 权限检查数据
   * @returns {Promise} 权限信息
   */
  async checkOrderManagementPermission(data) {
    return this.request.post('/authority/resource/check-order-management-permission', data);
  }

  // ==================== 测试接口相关 ====================

  /**
   * 健康检查
   * @returns {Promise} 健康状态
   */
  async healthCheck() {
    return this.request.get('/api-doc/health', {}, { requireAuth: false });
  }

  /**
   * 获取用户管理API列表
   * @returns {Promise} API列表
   */
  async getUserApis() {
    return this.request.get('/api-doc/user-apis', {}, { requireAuth: false });
  }

  /**
   * 获取订单创建API列表
   * @returns {Promise} API列表
   */
  async getOrderCreateApis() {
    return this.request.get('/api-doc/order-create-apis', {}, { requireAuth: false });
  }

  /**
   * 获取订单管理API列表
   * @returns {Promise} API列表
   */
  async getOrderManagementApis() {
    return this.request.get('/api-doc/order-management-apis', {}, { requireAuth: false });
  }

  /**
   * 获取权限管理API列表
   * @returns {Promise} API列表
   */
  async getPermissionApis() {
    return this.request.get('/api-doc/permission-apis', {}, { requireAuth: false });
  }

  /**
   * 测试用户登录
   * @param {Object} params 测试参数
   * @returns {Promise} 测试结果
   */
  async testUserLogin(params = {}) {
    return this.request.post('/test/user/login', params, { requireAuth: false });
  }

  /**
   * 测试创建订单
   * @returns {Promise} 测试结果
   */
  async testCreateOrder() {
    return this.request.post('/test/order/create', {}, { requireAuth: false });
  }

  /**
   * 综合功能测试
   * @returns {Promise} 测试结果
   */
  async comprehensiveTest() {
    return this.request.post('/test/comprehensive', {}, { requireAuth: false });
  }

  // ==================== 工具方法 ====================

  /**
   * 带权限验证的请求
   * @param {string} feature 功能名称
   * @param {Function} requestFn 请求函数
   * @returns {Promise} 请求结果
   */
  async requestWithPermission(feature, requestFn) {
    return this.request.requestWithPermission(feature, requestFn);
  }

  /**
   * 上传文件
   * @param {string} filePath 文件路径
   * @param {Object} options 上传选项
   * @returns {Promise} 上传结果
   */
  async uploadFile(filePath, options = {}) {
    return this.request.uploadFile('/common/upload', filePath, 'file', {}, options);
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
}

// 导出单例实例
module.exports = new API();
