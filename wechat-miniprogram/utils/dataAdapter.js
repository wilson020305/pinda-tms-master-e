// utils/dataAdapter.js

/**
 * 数据适配器
 * 处理前后端数据格式转换
 */
class DataAdapter {
  
  /**
   * 适配订单列表响应数据
   * @param {Object} response 后端响应数据
   * @returns {Object} 适配后的数据
   */
  static adaptOrderListResponse(response) {
    if (!response) {
      return { records: [], total: 0, pages: 0, current: 1, size: 10 };
    }

    // 处理不同的响应格式
    let data = response.data || response;
    
    // 如果是分页数据
    if (data.records || data.items || data.list) {
      const records = data.records || data.items || data.list || [];
      return {
        records: records.map(order => this.adaptOrderData(order)),
        total: data.total || data.totalCount || records.length,
        pages: data.pages || Math.ceil((data.total || records.length) / (data.size || 10)),
        current: data.current || data.page || 1,
        size: data.size || data.pageSize || 10
      };
    }
    
    // 如果是数组数据
    if (Array.isArray(data)) {
      return {
        records: data.map(order => this.adaptOrderData(order)),
        total: data.length,
        pages: 1,
        current: 1,
        size: data.length
      };
    }

    return { records: [], total: 0, pages: 0, current: 1, size: 10 };
  }

  /**
   * 适配订单数据
   * @param {Object} order 后端订单数据
   * @returns {Object} 适配后的订单数据
   */
  static adaptOrderData(order) {
    if (!order) return null;

    return {
      id: order.id || order.orderId,
      orderNo: order.orderNo || order.order_no || order.orderNumber,
      status: this.adaptOrderStatus(order.status || order.orderStatus),
      statusText: this.getOrderStatusText(order.status || order.orderStatus),
      
      // 发货人信息
      senderName: order.senderName || order.sender_name,
      senderPhone: order.senderPhone || order.sender_phone,
      senderAddress: this.adaptAddress(order.senderAddress || order.sender_address),
      
      // 收货人信息
      receiverName: order.receiverName || order.receiver_name,
      receiverPhone: order.receiverPhone || order.receiver_phone,
      receiverAddress: this.adaptAddress(order.receiverAddress || order.receiver_address),
      
      // 货物信息
      cargo: this.adaptCargoData(order.cargo || order.goods),
      cargoList: this.adaptCargoList(order.cargoList || order.goodsList || [order.cargo || order.goods].filter(Boolean)),
      
      // 价格信息
      totalAmount: order.totalAmount || order.total_amount || order.freight || 0,
      paymentMethod: order.paymentMethod || order.payment_method,
      paymentStatus: order.paymentStatus || order.payment_status,
      
      // 时间信息
      createTime: order.createTime || order.create_time,
      updateTime: order.updateTime || order.update_time,
      estimatedArrivalTime: order.estimatedArrivalTime || order.estimated_arrival_time,
      actualArrivalTime: order.actualArrivalTime || order.actual_arrival_time,
      
      // 其他信息
      trackingNo: order.trackingNo || order.tracking_no || order.waybillNo,
      remarks: order.remarks || order.remark || order.description,
      userId: order.userId || order.user_id || order.customerId || order.customer_id
    };
  }

  /**
   * 适配地址数据
   * @param {Object|string} address 地址数据
   * @returns {Object} 适配后的地址数据
   */
  static adaptAddress(address) {
    if (!address) return { fullAddress: '' };
    
    if (typeof address === 'string') {
      return { fullAddress: address };
    }
    
    return {
      province: address.province || address.provinceName,
      city: address.city || address.cityName,
      county: address.county || address.countyName || address.district,
      detailAddress: address.detailAddress || address.detail_address || address.address,
      fullAddress: address.fullAddress || 
        `${address.province || ''}${address.city || ''}${address.county || address.district || ''}${address.detailAddress || address.detail_address || address.address || ''}`,
      latitude: address.latitude || address.lat,
      longitude: address.longitude || address.lng || address.lon
    };
  }

  /**
   * 适配货物数据
   * @param {Object} cargo 货物数据
   * @returns {Object} 适配后的货物数据
   */
  static adaptCargoData(cargo) {
    if (!cargo) return {};
    
    return {
      name: cargo.name || cargo.goodsName || cargo.goods_name,
      type: cargo.type || cargo.goodsType || cargo.goods_type || 'normal',
      weight: parseFloat(cargo.weight || cargo.goodsWeight || cargo.goods_weight || 0),
      volume: parseFloat(cargo.volume || cargo.goodsVolume || cargo.goods_volume || 0),
      quantity: parseInt(cargo.quantity || cargo.goodsQuantity || cargo.goods_quantity || 1),
      length: parseFloat(cargo.length || 0),
      width: parseFloat(cargo.width || 0),
      height: parseFloat(cargo.height || 0),
      value: parseFloat(cargo.value || cargo.goodsValue || cargo.goods_value || 0),
      specialRequirements: cargo.specialRequirements || cargo.special_requirements || cargo.remark
    };
  }

  /**
   * 适配货物列表
   * @param {Array} cargoList 货物列表
   * @returns {Array} 适配后的货物列表
   */
  static adaptCargoList(cargoList) {
    if (!Array.isArray(cargoList)) return [];
    return cargoList.map(cargo => this.adaptCargoData(cargo));
  }

  /**
   * 适配订单状态
   * @param {number|string} status 后端状态
   * @returns {string} 前端状态
   */
  static adaptOrderStatus(status) {
    // 数字状态映射
    const numberStatusMap = {
      1: 'PENDING',      // 待取件
      2: 'CONFIRMED',    // 已确认/运输中
      3: 'IN_TRANSIT',   // 派送中
      4: 'DELIVERED',    // 已送达
      5: 'EXCEPTION',    // 异常
      6: 'CANCELLED'     // 已取消
    };
    
    // 字符串状态映射
    const stringStatusMap = {
      'PENDING': 'PENDING',
      'CONFIRMED': 'CONFIRMED',
      'PICKED_UP': 'CONFIRMED',
      'IN_TRANSIT': 'IN_TRANSIT',
      'SHIPPED': 'IN_TRANSIT',
      'DELIVERING': 'IN_TRANSIT',
      'DELIVERED': 'DELIVERED',
      'COMPLETED': 'DELIVERED',
      'EXCEPTION': 'EXCEPTION',
      'CANCELLED': 'CANCELLED'
    };
    
    if (typeof status === 'number') {
      return numberStatusMap[status] || 'PENDING';
    }
    
    return stringStatusMap[status] || 'PENDING';
  }

  /**
   * 获取订单状态文本
   * @param {number|string} status 状态
   * @returns {string} 状态文本
   */
  static getOrderStatusText(status) {
    const adaptedStatus = this.adaptOrderStatus(status);
    const statusTextMap = {
      'PENDING': '待处理',
      'CONFIRMED': '已确认',
      'IN_TRANSIT': '运输中',
      'DELIVERED': '已送达',
      'EXCEPTION': '异常',
      'CANCELLED': '已取消'
    };
    
    return statusTextMap[adaptedStatus] || '未知状态';
  }

  /**
   * 适配创建订单请求数据
   * @param {Object} orderData 前端订单数据
   * @returns {Object} 后端接口格式的订单数据
   */
  static adaptCreateOrderRequest(orderData) {
    // 支持新的扁平化数据结构和旧的嵌套结构
    return {
      // 发货人信息
      senderName: orderData.senderName,
      senderPhone: orderData.senderPhone,
      senderAddress: orderData.senderAddress ||
                    (orderData.senderAddress?.detailAddress || orderData.senderAddress?.fullAddress),
      senderProvinceId: orderData.senderProvinceId,
      senderCityId: orderData.senderCityId,
      senderCountyId: orderData.senderCountyId,

      // 收货人信息
      receiverName: orderData.receiverName,
      receiverPhone: orderData.receiverPhone,
      receiverAddress: orderData.receiverAddress ||
                      (orderData.receiverAddress?.detailAddress || orderData.receiverAddress?.fullAddress),
      receiverProvinceId: orderData.receiverProvinceId,
      receiverCityId: orderData.receiverCityId,
      receiverCountyId: orderData.receiverCountyId,

      // 货物信息 - 支持新的扁平化结构
      cargoType: orderData.cargoType || orderData.cargo?.type || '普通货物',
      weight: orderData.weight || orderData.cargo?.weight ||
              orderData.cargoList?.reduce((sum, c) => sum + (c.weight || 0), 0),
      volume: orderData.volume || orderData.cargo?.volume ||
              orderData.cargoList?.reduce((sum, c) => sum + (c.volume || 0), 0),
      quantity: orderData.quantity || orderData.cargo?.quantity ||
                orderData.cargoList?.reduce((sum, c) => sum + (c.quantity || 0), 0) || 1,

      // 订单信息
      orderType: orderData.orderType || 2, // 默认城际订单
      pickupType: orderData.pickupType || 2, // 默认上门取件
      paymentMethod: orderData.paymentMethod || 1, // 默认预结
      memberId: orderData.memberId || orderData.userId || 'test_user_001',

      // 其他信息
      remarks: orderData.remarks,
      amount: orderData.amount || orderData.totalAmount
    };
  }

  /**
   * 适配价格计算请求数据
   * @param {Object} params 计算参数
   * @returns {Object} 后端接口格式的计算参数
   */
  static adaptPriceCalculationRequest(params) {
    return {
      senderProvince: params.senderAddress?.province,
      senderCity: params.senderAddress?.city,
      receiverProvince: params.receiverAddress?.province,
      receiverCity: params.receiverAddress?.city,
      goodsWeight: params.cargo?.weight || params.cargoList?.reduce((sum, c) => sum + (c.weight || 0), 0),
      goodsVolume: params.cargo?.volume || params.cargoList?.reduce((sum, c) => sum + (c.volume || 0), 0),
      goodsValue: params.cargo?.value || params.cargoList?.reduce((sum, c) => sum + (c.value || 0), 0),
      goodsType: params.cargo?.type,
      paymentMethod: params.paymentMethod || 1
    };
  }
}

module.exports = DataAdapter;
