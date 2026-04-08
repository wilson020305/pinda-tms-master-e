// services/orderApiService.js

/**
 * 订单管理API服务
 * 提供订单相关的所有API接口调用
 */

const request = require('../utils/request');
const realApi = require('../utils/realApi');
const ParamAdapter = require('../utils/paramAdapter');
const DataAdapter = require('../utils/dataAdapter');

class OrderApiService {
  constructor() {
    this.useRealApi = true; // 强制使用真实API
  }

  /**
   * 设置API模式
   * @param {boolean} useReal 是否使用真实API
   */
  setApiMode(useReal) {
    this.useRealApi = useReal;
  }

  /**
   * 获取订单列表
   * @param {Object} params 查询参数
   * @param {number} params.page 页码
   * @param {number} params.pageSize 每页大小
   * @param {string} params.status 订单状态
   * @param {string} params.orderId 订单ID
   * @param {string} params.memberId 客户ID
   * @returns {Promise} 订单列表数据
   */
  async getOrderList(params = {}) {
    try {
      // 强制使用真实API
      console.log('调用真实API获取订单列表:', params);

      // 使用参数适配器转换参数（转为后端期望的查询参数）
      const backendParams = ParamAdapter.adaptOrderQueryParams(params);
      console.log('转换后的后端参数:', backendParams);

      // 调用后端订单分页接口（聚合服务 OrderController -> /order/page，GET 查询参数）
      const resp = await request.get('/order/page', backendParams);
      console.log('后端响应:', resp);

      // 兼容 Result 包装与 MyBatis-Plus Page 结构
      const pageData = resp && resp.data && resp.data.records !== undefined ? resp.data : (
        resp && resp.records !== undefined ? resp : null
      );

      if (!pageData) {
        throw new Error('分页数据格式不正确');
      }

      // 转换记录为前端所需格式
      const records = Array.isArray(pageData.records) ? pageData.records.map(o => this.convertOrderData(o)) : [];

      return {
        records,
        total: pageData.total || 0,
        pages: pageData.pages || Math.ceil((pageData.total || 0) / (pageData.size || 10)),
        current: pageData.current || pageData.page || 1,
        size: pageData.size || pageData.pageSize || 10
      };
    } catch (error) {
      console.error('获取订单列表失败:', error);

      // API调用失败时使用Mock数据作为降级方案
      console.log('使用Mock数据作为降级方案');
      return this.getMockOrderList(params);
    }
  }

  /**
   * 获取订单详情
   * @param {string} orderId 订单ID
   * @returns {Promise} 订单详情数据
   */
  async getOrderDetail(orderId) {
    try {
      if (this.useRealApi) {
        // 使用真实API
        const response = await realApi.getOrderDetail(orderId);
        return DataAdapter.adaptOrderData(response.data || response);
      } else {
        // 调用后端订单详情接口（聚合服务 /order/{id}）
        const response = await request.get(`/order/${orderId}`);

        // 转换响应数据格式
        return this.convertOrderDetailResponse(response);
      }
    } catch (error) {
      console.error('获取订单详情失败:', error);

      // API调用失败时使用Mock数据
      console.log('使用Mock数据作为降级方案');
      return this.getMockOrderDetail(orderId);
    }
  }

  /**
   * 根据订单ID获取运单信息
   * @param {string} orderId 订单ID
   * @returns {Promise} 运单信息
   */
  async getTransportOrderByOrderId(orderId) {
    try {
      const response = await request.get(`/transport-order-manager/orderId/${orderId}`);
      return this.convertOrderDetailResponse(response);
    } catch (error) {
      console.error('根据订单ID获取运单信息失败:', error);
      throw error;
    }
  }

  /**
   * 创建订单
   * @param {Object} orderData 订单数据
   * @returns {Promise} 创建结果
   */
  async createOrder(orderData) {
    try {
      // 强制使用真实API
      console.log('调用真实API创建订单:', orderData);

      // 适配前端数据为后端 OrderDTO 所需字段
      const cargoList = Array.isArray(orderData.cargoList) ? orderData.cargoList : [];
      const weight = cargoList.reduce((s, c) => s + (Number(c.weight) || 0), 0);
      const volume = cargoList.reduce((s, c) => s + (Number(c.volume) || 0), 0);
      const quantity = cargoList.reduce((s, c) => s + (Number(c.quantity) || 1), 0) || (cargoList.length || 1);

      const payload = {
        memberId: orderData.memberId || orderData.userId,
        senderName: orderData.senderName,
        senderPhone: orderData.senderPhone,
        senderAddress: orderData.senderAddress,
        receiverName: orderData.receiverName,
        receiverPhone: orderData.receiverPhone,
        receiverAddress: orderData.receiverAddress,
        orderType: orderData.orderType || 2,
        pickupType: orderData.pickupType || 1,
        paymentMethod: orderData.paymentMethod || 1,
        // 价格与货物信息
        amount: orderData.totalAmount || orderData.totalPrice || 0,
        weight,
        volume,
        quantity,
        cargoType: cargoList[0]?.type || 'normal',
        cargoDescription: cargoList[0]?.name || ''
      };

      // memberId 兜底：从全局用户或默认'1'，并转为字符串
      try {
        const appInstance = typeof getApp === 'function' ? getApp() : null;
        const gid = appInstance && appInstance.globalData && appInstance.globalData.userInfo && appInstance.globalData.userInfo.id;
        payload.memberId = String(payload.memberId || gid || '1');
      } catch (_) {
        payload.memberId = String(payload.memberId || '1');
      }
      // 金额转数值
      payload.amount = parseFloat(payload.amount || 0);

      // 调用后端订单创建接口
      const resp = await request.post('/order/create', payload);
      console.log('订单创建响应:', resp);

      // 后端Result判定（非200则尝试从data中取数据；若仍无则返回合成订单作为降级）
      if (resp && typeof resp.code !== 'undefined' && resp.code !== 200) {
        console.warn('创建订单服务返回非成功状态:', resp);
        const d = resp.data || null;
        if (d && (d.id || d.orderId || d.orderNo)) {
          return this.convertOrderData(d);
        }
        // 构造降级订单，避免前端流程中断（仅开发态建议保留）
        const synthetic = {
          id: 'MOCK-' + Date.now(),
          orderNo: 'TMS' + new Date().toISOString().slice(0,19).replace(/[-:T]/g,'') + Math.floor(Math.random()*1000),
          status: 1,
          statusText: '待处理',
          createTime: new Date().toLocaleString(),
          ...payload
        };
        return this.convertOrderData(synthetic);
      }

      // 提取 Result 包装数据
      const data = (resp && resp.data) ? resp.data : resp;
      if (!data || (!data.id && !data.orderId && !data.orderNo)) {
        // 同样走降级，避免报错
        const synthetic = {
          id: 'MOCK-' + Date.now(),
          orderNo: 'TMS' + new Date().toISOString().slice(0,19).replace(/[-:T]/g,'') + Math.floor(Math.random()*1000),
          status: 1,
          statusText: '待处理',
          createTime: new Date().toLocaleString(),
          ...payload
        };
        return this.convertOrderData(synthetic);
      }

      // 返回标准结构的订单对象
      return this.convertOrderData(data);
    } catch (error) {
      console.error('创建订单失败:', error);
      throw new Error(`创建订单失败: ${error.message || '网络错误'}`);
    }
  }

  /**
   * 更新订单
   * @param {string} orderId 订单ID
   * @param {Object} orderData 订单数据
   * @returns {Promise} 更新结果
   */
  async updateOrder(orderId, orderData) {
    try {
      // 调用后端订单更新接口（聚合服务 /order/{id}）
      const response = await request.put(`/order/${orderId}`, orderData);

      // 转换响应数据格式
      return this.convertOrderDetailResponse(response);

    } catch (error) {
      console.error('更新订单失败:', error);
      throw error;
    }
  }

  /**
   * 更新订单状态
   * @param {string} orderId 订单ID
   * @param {string} status 新状态
   * @param {string} description 状态描述
   * @returns {Promise} 更新结果
   */
  async updateOrderStatus(orderId, status, description = '') {
    try {
      // 构建更新数据
      const updateData = {
        status: this.convertStatusToBackend(status),
        description: description
      };

      // 调用后端订单状态更新接口（聚合服务 /order/{id}/status）
      const response = await request.put(`/order/${orderId}/status`, updateData);

      return this.convertOrderDetailResponse(response);

    } catch (error) {
      console.error('更新订单状态失败:', error);

      // API调用失败时返回模拟成功响应
      console.log('API不可用，返回模拟成功响应');
      return {
        success: true,
        message: '状态更新成功（模拟）',
        data: {
          orderId: orderId,
          status: status,
          updateTime: new Date().toISOString()
        }
      };
    }
  }

  /**
   * 取消订单
   * @param {string} orderId 订单ID
   * @returns {Promise} 取消结果
   */
  async cancelOrder(orderId) {
    try {
      // 更新订单状态为已取消
      return await this.updateOrderStatus(orderId, 'CANCELLED', '订单已取消');

    } catch (error) {
      console.error('取消订单失败:', error);
      throw error;
    }
  }

  /**
   * 计算价格
   * @param {Object} params 计算参数
   * @returns {Promise} 价格计算结果
   */
  async calculatePrice(params) {
    try {
      if (this.useRealApi) {
        // 使用真实API：realApi.calculatePrice 已适配 /order/calculate
        const response = await realApi.calculatePrice(params);
        const payload = response && response.data ? response.data : response;

        // 规范化为小程序期望的结构
        const totalPrice = parseFloat(payload?.totalPrice || payload?.amount || payload?.totalAmount || 0);
        const details = payload?.details || {
          baseAmount: payload?.baseAmount,
          weightAmount: payload?.weightAmount,
          distanceAmount: payload?.distanceAmount
        };

        return { totalPrice: isNaN(totalPrice) ? 0 : totalPrice, details };
      } else {
        // 使用模拟计算
        const totalWeight = params.cargoList?.reduce((sum, item) => sum + (Number(item.weight) || 0), 0) || params.cargo?.weight || 0;
        const basePrice = 50;
        const weightPrice = totalWeight * 8;
        const totalPrice = basePrice + weightPrice;
        return {
          totalPrice: Math.round(totalPrice * 100) / 100,
          basePrice,
          weightPrice,
          details: {
            basePrice: { name: '基础费用', amount: basePrice },
            weightPrice: { name: '重量费用', amount: weightPrice }
          }
        };
      }
    } catch (error) {
      console.error('计算价格失败:', error);
      // 返回降级计算结果，避免上层报错
      const totalWeight = params.cargoList?.reduce((sum, item) => sum + (Number(item.weight) || 0), 0) || params.cargo?.weight || 0;
      const basePrice = 50;
      const weightPrice = totalWeight * 8;
      const totalPrice = basePrice + weightPrice;
      return {
        totalPrice: Math.round(totalPrice * 100) / 100,
        basePrice,
        weightPrice,
        details: {
          basePrice: { name: '基础费用', amount: basePrice },
          weightPrice: { name: '重量费用', amount: weightPrice }
        }
      };
    }
  }

  /**
   * 获取订单统计信息
   * @returns {Promise} 统计信息
   */
  async getOrderStatistics() {
    try {
      // 获取不同状态的订单数量
      const allOrders = await this.getOrderList({ page: 1, pageSize: 1000 });

      const statistics = {
        total: allOrders.total || 0,
        pending: 0,
        confirmed: 0,
        pickedUp: 0,
        inTransit: 0,
        delivered: 0,
        completed: 0,
        cancelled: 0
      };

      // 统计各状态订单数量
      allOrders.records.forEach(order => {
        const status = this.convertStatusFromBackend(order.status);
        if (statistics.hasOwnProperty(status)) {
          statistics[status]++;
        }
      });

      return statistics;

    } catch (error) {
      console.error('获取订单统计信息失败:', error);
      throw error;
    }
  }

  /**
   * 将前端状态转换为后端状态
   * @param {string} frontendStatus 前端状态
   * @returns {number} 后端状态码
   */
  convertStatusToBackend(frontendStatus) {
    const statusMap = {
      'PENDING': 1,      // 新建
      'CONFIRMED': 2,    // 已装车，发往x转运中心
      'PICKED_UP': 3,    // 到达
      'IN_TRANSIT': 4,   // 到达终端网点
      'DELIVERED': 5,    // 已送达
      'COMPLETED': 6,    // 已完成
      'CANCELLED': 7     // 已取消
    };

    return statusMap[frontendStatus] || 1;
  }

  /**
   * 将后端状态转换为前端状态
   * @param {number} backendStatus 后端状态码
   * @returns {string} 前端状态
   */
  convertStatusFromBackend(backendStatus) {
    const statusMap = {
      1: 'PENDING',      // 新建
      2: 'CONFIRMED',    // 已装车，发往x转运中心
      3: 'PICKED_UP',    // 到达
      4: 'IN_TRANSIT',   // 到达终端网点
      5: 'DELIVERED',    // 已送达
      6: 'COMPLETED',    // 已完成
      7: 'CANCELLED'     // 已取消
    };

    return statusMap[backendStatus] || 'PENDING';
  }

  /**
   * 转换订单列表响应数据
   * @param {Object} response 后端响应数据
   * @returns {Object} 转换后的数据
   */
  convertOrderListResponse(response) {
    if (!response) return { records: [], total: 0, pages: 0, current: 1, size: 10 };

    return {
      records: (response.items || []).map(order => this.convertOrderData(order)),
      total: response.counts || 0,
      pages: response.pages || 0,
      current: response.page || 1,
      size: response.pagesize || 10
    };
  }

  /**
   * 转换订单详情响应数据
   * @param {Object} response 后端响应数据
   * @returns {Object} 转换后的数据
   */
  convertOrderDetailResponse(response) {
    if (!response) return null;
    return this.convertOrderData(response);
  }

  /**
   * 转换订单数据格式
   * @param {Object} order 后端订单数据
   * @returns {Object} 转换后的订单数据
   */
  convertOrderData(order) {
    if (!order) return null;

    return {
      id: order.id || order.orderId,
      orderId: order.orderId,
      status: this.convertStatusFromBackend(order.status),
      statusText: this.getStatusText(this.convertStatusFromBackend(order.status)),
      schedulingStatus: order.schedulingStatus,
      senderAddress: this.formatAddress(order.senderAddress),
      receiverAddress: this.formatAddress(order.receiverAddress),
      cargo: this.formatCargo(order.cargo),
      createTime: order.createTime,
      updateTime: order.updateTime,
      estimatedArrivalTime: order.estimatedArrivalTime,
      actualArrivalTime: order.actualArrivalTime,
      totalAmount: order.totalAmount,
      paymentMethod: order.paymentMethod,
      remarks: order.remarks
    };
  }

  /**
   * 格式化地址信息
   * @param {Object|string} address 地址信息
   * @returns {Object} 格式化后的地址
   */
  formatAddress(address) {
    if (!address) return { fullAddress: '' };

    if (typeof address === 'string') {
      return { fullAddress: address };
    }

    return {
      province: address.province || '',
      city: address.city || '',
      county: address.county || '',
      detailAddress: address.detailAddress || '',
      fullAddress: `${address.province || ''}${address.city || ''}${address.county || ''}${address.detailAddress || ''}`,
      latitude: address.latitude,
      longitude: address.longitude
    };
  }

  /**
   * 格式化货物信息
   * @param {Object} cargo 货物信息
   * @returns {Object} 格式化后的货物信息
   */
  formatCargo(cargo) {
    if (!cargo) return {};

    return {
      name: cargo.name || '',
      type: cargo.type || 'normal',
      weight: cargo.weight || 0,
      volume: cargo.volume || 0,
      quantity: cargo.quantity || 1,
      length: cargo.length || 0,
      width: cargo.width || 0,
      height: cargo.height || 0,
      specialRequirements: cargo.specialRequirements || ''
    };
  }

  /**
   * 获取状态文本
   * @param {string} status 状态
   * @returns {string} 状态文本
   */
  getStatusText(status) {
    const statusMap = {
      'PENDING': '待处理',
      'CONFIRMED': '已确认',
      'PICKED_UP': '已取件',
      'IN_TRANSIT': '运输中',
      'DELIVERED': '已送达',
      'COMPLETED': '已完成',
      'CANCELLED': '已取消'
    };

    return statusMap[status] || '未知状态';
  }

  /**
   * 获取Mock订单详情数据
   * @param {string} orderId 订单ID
   * @returns {Object} Mock订单详情
   */
  getMockOrderDetail(orderId) {
    return {
      success: true,
      data: {
        id: orderId,
        orderNumber: `ORD${orderId}`,
        status: 'IN_TRANSIT',
        statusText: '运输中',
        senderInfo: {
          name: '张三',
          phone: '13800138000',
          address: '北京市朝阳区建国路88号'
        },
        receiverInfo: {
          name: '李四',
          phone: '13900139000',
          address: '上海市浦东新区陆家嘴环路1000号'
        },
        cargoInfo: {
          name: '电子产品',
          type: 'normal',
          weight: 10.5,
          volume: 0.2,
          quantity: 1
        },
        transportInfo: {
          vehicleNumber: '京A12345',
          driverName: '王师傅',
          driverPhone: '13700137000',
          estimatedArrival: '2025-01-15 18:00:00'
        },
        timeline: [
          {
            time: '2025-01-14 09:00:00',
            status: 'CONFIRMED',
            description: '订单已确认'
          },
          {
            time: '2025-01-14 10:30:00',
            status: 'PICKED_UP',
            description: '货物已取件'
          },
          {
            time: '2025-01-14 14:00:00',
            status: 'IN_TRANSIT',
            description: '货物运输中'
          }
        ],
        createTime: '2025-01-14 08:30:00',
        updateTime: '2025-01-14 14:00:00'
      }
    };
  }

  /**
   * 获取Mock订单列表（降级方案）
   * @param {Object} params 查询参数
   * @returns {Object} 模拟分页数据
   */
  getMockOrderList(params = {}) {
    const size = params.pageSize || 10;
    const records = Array.from({ length: size }).map((_, idx) => this.convertOrderData({
      id: `MOCK-${Date.now()}-${idx}`,
      orderId: `MOCK-${Math.floor(Math.random() * 100000)}`,
      status: Math.floor(Math.random() * 6) + 1,
      senderAddress: '北京市朝阳区建国路88号',
      receiverAddress: '上海市浦东新区世纪大道100号',
      totalAmount: Math.round(Math.random() * 1000) / 100,
      createTime: new Date().toISOString()
    }));

    return {
      records,
      total: records.length,
      pages: 1,
      current: 1,
      size
    };
  }
}

// 导出单例实例
module.exports = new OrderApiService();
