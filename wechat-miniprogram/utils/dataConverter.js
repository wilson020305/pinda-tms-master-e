// utils/dataConverter.js

/**
 * 数据转换器
 * 处理具体的业务数据格式转换
 */

const ParamAdapter = require('./paramAdapter');

/**
 * 数据转换器类
 */
class DataConverter {
  
  /**
   * 转换订单数据（后端 -> 前端）
   * @param {Object} backendOrder 后端订单数据
   * @returns {Object} 前端订单数据
   */
  static convertOrderToFrontend(backendOrder) {
    if (!backendOrder) return null;
    
    return {
      id: backendOrder.id || backendOrder.orderId || '',
      orderId: backendOrder.orderId || backendOrder.orderNo || '',
      orderNo: backendOrder.orderNo || backendOrder.orderId || '',
      customerName: backendOrder.customerName || backendOrder.receiverName || '',
      customerPhone: backendOrder.customerPhone || backendOrder.receiverPhone || '',
      pickupAddress: backendOrder.pickupAddress || backendOrder.startAddress || '',
      deliveryAddress: backendOrder.deliveryAddress || backendOrder.endAddress || '',
      cargoType: backendOrder.cargoType || backendOrder.goodsType || '',
      cargoWeight: backendOrder.cargoWeight || backendOrder.weight || 0,
      cargoVolume: backendOrder.cargoWeight || backendOrder.volume || 0,
      status: ParamAdapter.convertOrderStatusToFrontend(backendOrder.status),
      statusText: DataConverter.getOrderStatusText(backendOrder.status),
      createTime: backendOrder.createTime || backendOrder.createDate || '',
      updateTime: backendOrder.updateTime || backendOrder.updateDate || '',
      amount: backendOrder.amount || backendOrder.totalAmount || 0,
      remark: backendOrder.remark || backendOrder.description || '',
      // 调度信息
      driverName: backendOrder.driverName || '',
      driverPhone: backendOrder.driverPhone || '',
      vehicleNo: backendOrder.vehicleNo || backendOrder.vehicleNumber || '',
      // 时间信息
      pickupTime: backendOrder.pickupTime || '',
      deliveryTime: backendOrder.deliveryTime || '',
      estimatedArrivalTime: backendOrder.estimatedArrivalTime || '',
      // 扩展信息
      priority: backendOrder.priority || 'normal',
      isUrgent: backendOrder.isUrgent || false,
      tags: backendOrder.tags || []
    };
  }

  /**
   * 转换订单数据（前端 -> 后端）
   * @param {Object} frontendOrder 前端订单数据
   * @returns {Object} 后端订单数据
   */
  static convertOrderToBackend(frontendOrder) {
    if (!frontendOrder) return null;
    
    return {
      id: frontendOrder.id,
      orderId: frontendOrder.orderId,
      orderNo: frontendOrder.orderNo,
      customerName: frontendOrder.customerName,
      customerPhone: frontendOrder.customerPhone,
      pickupAddress: frontendOrder.pickupAddress,
      deliveryAddress: frontendOrder.deliveryAddress,
      cargoType: frontendOrder.cargoType,
      cargoWeight: frontendOrder.cargoWeight,
      cargoVolume: frontendOrder.cargoVolume,
      status: ParamAdapter.convertOrderStatusToBackend(frontendOrder.status),
      createTime: frontendOrder.createTime,
      updateTime: frontendOrder.updateTime,
      amount: frontendOrder.amount,
      remark: frontendOrder.remark,
      // 调度信息
      driverName: frontendOrder.driverName,
      driverPhone: frontendOrder.driverPhone,
      vehicleNo: frontendOrder.vehicleNo,
      // 时间信息
      pickupTime: frontendOrder.pickupTime,
      deliveryTime: frontendOrder.deliveryTime,
      estimatedArrivalTime: frontendOrder.estimatedArrivalTime,
      // 扩展信息
      priority: frontendOrder.priority,
      isUrgent: frontendOrder.isUrgent,
      tags: frontendOrder.tags
    };
  }

  /**
   * 转换客户数据（后端 -> 前端）
   * @param {Object} backendCustomer 后端客户数据
   * @returns {Object} 前端客户数据
   */
  static convertCustomerToFrontend(backendCustomer) {
    if (!backendCustomer) return null;
    
    return {
      id: backendCustomer.id || backendCustomer.customerId || '',
      customerId: backendCustomer.customerId || backendCustomer.customerNo || '',
      customerNo: backendCustomer.customerNo || backendCustomer.customerId || '',
      name: backendCustomer.name || backendCustomer.customerName || '',
      company: backendCustomer.company || backendCustomer.companyName || '',
      type: ParamAdapter.convertCustomerTypeToFrontend(backendCustomer.type),
      typeText: DataConverter.getCustomerTypeText(backendCustomer.type),
      status: ParamAdapter.convertCustomerStatusToFrontend(backendCustomer.status),
      statusText: DataConverter.getCustomerStatusText(backendCustomer.status),
      phone: backendCustomer.phone || backendCustomer.telephone || '',
      email: backendCustomer.email || backendCustomer.emailAddress || '',
      address: backendCustomer.address || backendCustomer.fullAddress || '',
      contactPerson: backendCustomer.contactPerson || backendCustomer.contactName || '',
      createTime: backendCustomer.createTime || backendCustomer.createDate || '',
      updateTime: backendCustomer.updateTime || backendCustomer.updateDate || '',
      // 扩展信息
      creditLimit: backendCustomer.creditLimit || 0,
      balance: backendCustomer.balance || 0,
      remark: backendCustomer.remark || backendCustomer.description || '',
      tags: backendCustomer.tags || []
    };
  }

  /**
   * 转换客户数据（前端 -> 后端）
   * @param {Object} frontendCustomer 前端客户数据
   * @returns {Object} 后端客户数据
   */
  static convertCustomerToBackend(frontendCustomer) {
    if (!frontendCustomer) return null;
    
    return {
      id: frontendCustomer.id,
      customerId: frontendCustomer.customerId,
      customerNo: frontendCustomer.customerNo,
      name: frontendCustomer.name,
      company: frontendCustomer.company,
      type: ParamAdapter.convertCustomerTypeToBackend(frontendCustomer.type),
      status: ParamAdapter.convertCustomerStatusToBackend(frontendCustomer.status),
      phone: frontendCustomer.phone,
      email: frontendCustomer.email,
      address: frontendCustomer.address,
      contactPerson: frontendCustomer.contactPerson,
      createTime: frontendCustomer.createTime,
      updateTime: frontendCustomer.updateTime,
      // 扩展信息
      creditLimit: frontendCustomer.creditLimit,
      balance: frontendCustomer.balance,
      remark: frontendCustomer.remark,
      tags: frontendCustomer.tags
    };
  }

  /**
   * 转换用户数据（后端 -> 前端）
   * @param {Object} backendUser 后端用户数据
   * @returns {Object} 前端用户数据
   */
  static convertUserToFrontend(backendUser) {
    if (!backendUser) return null;
    
    return {
      id: backendUser.id || backendUser.userId || '',
      userId: backendUser.userId || backendUser.userNo || '',
      userNo: backendUser.userNo || backendUser.userId || '',
      username: backendUser.username || backendUser.account || '',
      account: backendUser.account || backendUser.username || '',
      name: backendUser.name || backendUser.realName || backendUser.nickname || '',
      realName: backendUser.realName || backendUser.name || '',
      phone: backendUser.phone || backendUser.telephone || backendUser.mobile || '',
      email: backendUser.email || backendUser.emailAddress || '',
      avatar: backendUser.avatar || backendUser.headImage || '',
      status: backendUser.status || 'active',
      statusText: DataConverter.getUserStatusText(backendUser.status),
      role: backendUser.role || backendUser.roleName || '',
      department: backendUser.department || backendUser.deptName || '',
      createTime: backendUser.createTime || backendUser.createDate || '',
      updateTime: backendUser.updateTime || backendUser.updateDate || '',
      lastLoginTime: backendUser.lastLoginTime || backendUser.lastLoginDate || '',
      // 扩展信息
      permissions: backendUser.permissions || [],
      remark: backendUser.remark || backendUser.description || ''
    };
  }

  /**
   * 转换用户数据（前端 -> 后端）
   * @param {Object} frontendUser 前端用户数据
   * @returns {Object} 后端用户数据
   */
  static convertUserToBackend(frontendUser) {
    if (!frontendUser) return null;
    
    return {
      id: frontendUser.id,
      userId: frontendUser.userId,
      userNo: frontendUser.userNo,
      username: frontendUser.username,
      account: frontendUser.account,
      name: frontendUser.name,
      realName: frontendUser.realName,
      phone: frontendUser.phone,
      email: frontendUser.email,
      avatar: frontendUser.avatar,
      status: frontendUser.status,
      role: frontendUser.role,
      department: frontendUser.department,
      createTime: frontendUser.createTime,
      updateTime: frontendUser.updateTime,
      lastLoginTime: frontendUser.lastLoginTime,
      // 扩展信息
      permissions: frontendUser.permissions,
      remark: frontendUser.remark
    };
  }

  /**
   * 获取订单状态文本
   * @param {number} status 状态码
   * @returns {string} 状态文本
   */
  static getOrderStatusText(status) {
    const statusMap = {
      1: '待确认',
      2: '已装车',
      3: '到达',
      4: '到达终端网点',
      5: '已送达',
      6: '已完成',
      7: '已取消'
    };
    return statusMap[status] || '未知状态';
  }

  /**
   * 获取客户类型文本
   * @param {string} type 类型码
   * @returns {string} 类型文本
   */
  static getCustomerTypeText(type) {
    const typeMap = {
      'ENTERPRISE': '企业客户',
      'INDIVIDUAL': '个人客户',
      'VIP': 'VIP客户',
      'WHOLESALE': '批发客户',
      'RETAIL': '零售客户'
    };
    return typeMap[type] || '未知类型';
  }

  /**
   * 获取客户状态文本
   * @param {string} status 状态码
   * @returns {string} 状态文本
   */
  static getCustomerStatusText(status) {
    const statusMap = {
      'ACTIVE': '活跃',
      'INACTIVE': '非活跃',
      'SUSPENDED': '暂停',
      'BLACKLISTED': '黑名单',
      'PENDING': '待审核'
    };
    return statusMap[status] || '未知状态';
  }

  /**
   * 获取用户状态文本
   * @param {string} status 状态码
   * @returns {string} 状态文本
   */
  static getUserStatusText(status) {
    const statusMap = {
      'active': '正常',
      'inactive': '禁用',
      'locked': '锁定',
      'pending': '待激活'
    };
    return statusMap[status] || '未知状态';
  }

  /**
   * 转换分页参数（前端 -> 后端）
   * @param {Object} frontendPagination 前端分页参数
   * @returns {Object} 后端分页参数
   */
  static convertPaginationToBackend(frontendPagination) {
    if (!frontendPagination) return {};
    
    return {
      current: frontendPagination.current || 1,
      size: frontendPagination.size || 10,
      page: frontendPagination.current || 1,
      pageSize: frontendPagination.size || 10
    };
  }

  /**
   * 转换分页响应（后端 -> 前端）
   * @param {Object} backendPagination 后端分页响应
   * @returns {Object} 前端分页响应
   */
  static convertPaginationToFrontend(backendPagination) {
    if (!backendPagination) {
      return {
        current: 1,
        size: 10,
        total: 0,
        pages: 0,
        records: []
      };
    }
    
    return {
      current: backendPagination.current || backendPagination.page || 1,
      size: backendPagination.size || backendPagination.pageSize || 10,
      total: backendPagination.total || backendPagination.counts || 0,
      pages: backendPagination.pages || Math.ceil((backendPagination.total || backendPagination.counts || 0) / (backendPagination.size || backendPagination.pageSize || 10)),
      records: backendPagination.records || backendPagination.items || []
    };
  }

  /**
   * 转换时间格式
   * @param {string} timeString 时间字符串
   * @param {string} format 目标格式
   * @returns {string} 格式化后的时间
   */
  static convertTimeFormat(timeString, format = 'YYYY-MM-DD HH:mm:ss') {
    if (!timeString) return '';
    
    try {
      const date = new Date(timeString);
      if (isNaN(date.getTime())) return timeString;
      
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      const hours = String(date.getHours()).padStart(2, '0');
      const minutes = String(date.getMinutes()).padStart(2, '0');
      const seconds = String(date.getSeconds()).padStart(2, '0');
      
      return format
        .replace('YYYY', year)
        .replace('MM', month)
        .replace('DD', day)
        .replace('HH', hours)
        .replace('mm', minutes)
        .replace('ss', seconds);
    } catch (error) {
      return timeString;
    }
  }

  /**
   * 转换金额格式
   * @param {number} amount 金额
   * @param {number} decimals 小数位数
   * @returns {string} 格式化后的金额
   */
  static convertAmountFormat(amount, decimals = 2) {
    if (amount === null || amount === undefined) return '0.00';
    
    const num = Number(amount);
    if (isNaN(num)) return '0.00';
    
    return num.toFixed(decimals);
  }

  /**
   * 转换文件大小格式
   * @param {number} bytes 字节数
   * @returns {string} 格式化后的文件大小
   */
  static convertFileSizeFormat(bytes) {
    if (bytes === null || bytes === undefined) return '0 B';
    
    const num = Number(bytes);
    if (isNaN(num)) return '0 B';
    
    const units = ['B', 'KB', 'MB', 'GB', 'TB'];
    let size = num;
    let unitIndex = 0;
    
    while (size >= 1024 && unitIndex < units.length - 1) {
      size /= 1024;
      unitIndex++;
    }
    
    return `${size.toFixed(2)} ${units[unitIndex]}`;
  }

  /**
   * 清理空值
   * @param {Object} obj 对象
   * @returns {Object} 清理后的对象
   */
  static cleanEmptyValues(obj) {
    if (!obj || typeof obj !== 'object') return obj;
    
    const cleaned = {};
    for (const [key, value] of Object.entries(obj)) {
      if (value !== null && value !== undefined && value !== '') {
        if (typeof value === 'object' && !Array.isArray(value)) {
          const cleanedValue = DataConverter.cleanEmptyValues(value);
          if (Object.keys(cleanedValue).length > 0) {
            cleaned[key] = cleanedValue;
          }
        } else {
          cleaned[key] = value;
        }
      }
    }
    
    return cleaned;
  }

  /**
   * 深度合并对象
   * @param {Object} target 目标对象
   * @param {Object} source 源对象
   * @returns {Object} 合并后的对象
   */
  static deepMerge(target, source) {
    if (!target || typeof target !== 'object') return source;
    if (!source || typeof source !== 'object') return target;
    
    const result = { ...target };
    
    for (const [key, value] of Object.entries(source)) {
      if (value && typeof value === 'object' && !Array.isArray(value)) {
        result[key] = DataConverter.deepMerge(result[key] || {}, value);
      } else {
        result[key] = value;
      }
    }
    
    return result;
  }
}

module.exports = DataConverter;
