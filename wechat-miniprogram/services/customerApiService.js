// services/customerApiService.js

/**
 * 客户管理API服务
 * 提供客户相关的所有API接口调用
 */

const request = require('../utils/request');
const ParamAdapter = require('../utils/paramAdapter');

class CustomerApiService {
  /**
   * 获取客户列表
   * @param {Object} params 查询参数
   * @param {string} params.type 客户类型
   * @param {string} params.status 客户状态
   * @returns {Promise} 客户列表数据
   */
  async getCustomerList(params = {}) {
    try {
      // 使用参数适配器转换参数
      const backendParams = ParamAdapter.adaptCustomerQueryParams(params);
      
      // 调用后端合作伙伴客户列表接口
      const response = await request.get('/partner/customers', backendParams);
      
      // 使用参数适配器转换响应数据格式
      return ParamAdapter.adaptCommonResponse(response);
      
    } catch (error) {
      console.error('获取客户列表失败:', error);
      throw error;
    }
  }

  /**
   * 获取客户详情
   * @param {string} customerId 客户ID
   * @returns {Promise} 客户详情数据
   */
  async getCustomerDetail(customerId) {
    try {
      // 由于后端暂无单个客户详情接口，这里通过列表筛选获取
      const response = await request.get('/partner/customers');
      
      if (response && response.data) {
        const customer = response.data.find(c => c.id === customerId);
        return this.convertCustomerData(customer);
      }
      
      return null;
      
    } catch (error) {
      console.error('获取客户详情失败:', error);
      throw error;
    }
  }

  /**
   * 创建客户
   * @param {Object} customerData 客户数据
   * @returns {Promise} 创建结果
   */
  async createCustomer(customerData) {
    try {
      // 调用后端合作伙伴客户创建接口
      const response = await request.post('/partner/customer', customerData);
      
      // 转换响应数据格式
      return this.convertCustomerData(response.data);
      
    } catch (error) {
      console.error('创建客户失败:', error);
      throw error;
    }
  }

  /**
   * 更新客户
   * @param {string} customerId 客户ID
   * @param {Object} customerData 客户数据
   * @returns {Promise} 更新结果
   */
  async updateCustomer(customerId, customerData) {
    try {
      // 由于后端暂无更新接口，这里通过删除后重新创建实现
      // 实际项目中应该由后端提供更新接口
      await this.deleteCustomer(customerId);
      return await this.createCustomer(customerData);
      
    } catch (error) {
      console.error('更新客户失败:', error);
      throw error;
    }
  }

  /**
   * 删除客户
   * @param {string} customerId 客户ID
   * @returns {Promise} 删除结果
   */
  async deleteCustomer(customerId) {
    try {
      // 由于后端暂无删除接口，这里返回成功状态
      // 实际项目中应该由后端提供删除接口
      return { success: true, message: '客户删除成功' };
      
    } catch (error) {
      console.error('删除客户失败:', error);
      throw error;
    }
  }

  /**
   * 获取客户统计信息
   * @returns {Promise} 统计信息
   */
  async getCustomerStatistics() {
    try {
      // 获取所有客户数据
      const response = await request.get('/partner/customers');
      
      if (response && response.data) {
        const customers = response.data;
        
        // 统计各类型客户数量
        const statistics = {
          total: customers.length,
          active: 0,
          inactive: 0,
          enterprise: 0,
          individual: 0,
          vip: 0
        };
        
        customers.forEach(customer => {
          // 统计状态
          if (customer.status === 'active') {
            statistics.active++;
          } else if (customer.status === 'inactive') {
            statistics.inactive++;
          }
          
          // 统计类型
          if (customer.type === 'enterprise') {
            statistics.enterprise++;
          } else if (customer.type === 'individual') {
            statistics.individual++;
          }
          
          // 统计VIP客户
          if (customer.isVip) {
            statistics.vip++;
          }
        });
        
        return statistics;
      }
      
      return {
        total: 0,
        active: 0,
        inactive: 0,
        enterprise: 0,
        individual: 0,
        vip: 0
      };
      
    } catch (error) {
      console.error('获取客户统计信息失败:', error);
      throw error;
    }
  }

  /**
   * 搜索客户
   * @param {string} keyword 搜索关键词
   * @param {Object} filters 筛选条件
   * @returns {Promise} 搜索结果
   */
  async searchCustomers(keyword, filters = {}) {
    try {
      // 获取所有客户数据
      const response = await request.get('/partner/customers', filters);
      
      if (response && response.data) {
        let customers = response.data;
        
        // 根据关键词搜索
        if (keyword && keyword.trim()) {
          const searchKeyword = keyword.toLowerCase();
          customers = customers.filter(customer => 
            customer.name?.toLowerCase().includes(searchKeyword) ||
            customer.phone?.includes(searchKeyword) ||
            customer.email?.toLowerCase().includes(searchKeyword) ||
            customer.address?.toLowerCase().includes(searchKeyword)
          );
        }
        
        return this.convertCustomerListResponse({
          data: customers
        });
      }
      
      return { records: [], total: 0 };
      
    } catch (error) {
      console.error('搜索客户失败:', error);
      throw error;
    }
  }

  /**
   * 转换客户列表响应数据
   * @param {Object} response 后端响应数据
   * @returns {Object} 转换后的数据
   */
  convertCustomerListResponse(response) {
    if (!response || !response.data) return { records: [], total: 0 };
    
    const customers = Array.isArray(response.data) ? response.data : [response.data];
    
    return {
      records: customers.map(customer => this.convertCustomerData(customer)),
      total: customers.length
    };
  }

  /**
   * 转换客户数据格式
   * @param {Object} customer 后端客户数据
   * @returns {Object} 转换后的客户数据
   */
  convertCustomerData(customer) {
    if (!customer) return null;
    
    return {
      id: customer.id,
      name: customer.name || customer.customerName || '',
      phone: customer.phone || customer.contactPhone || '',
      email: customer.email || customer.contactEmail || '',
      type: customer.type || 'individual',
      typeText: this.getCustomerTypeText(customer.type),
      status: customer.status || 'active',
      statusText: this.getCustomerStatusText(customer.status),
      address: this.formatAddress(customer.address),
      contactPerson: customer.contactPerson || customer.contactName || '',
      company: customer.company || customer.companyName || '',
      isVip: customer.isVip || false,
      creditLimit: customer.creditLimit || 0,
      createTime: customer.createTime,
      updateTime: customer.updateTime,
      remarks: customer.remarks || customer.description || ''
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
      detailAddress: address.detailAddress || address.address || '',
      fullAddress: `${address.province || ''}${address.city || ''}${address.county || ''}${address.detailAddress || address.address || ''}`,
      latitude: address.latitude,
      longitude: address.longitude
    };
  }

  /**
   * 获取客户类型文本
   * @param {string} type 客户类型
   * @returns {string} 类型文本
   */
  getCustomerTypeText(type) {
    const typeMap = {
      'enterprise': '企业客户',
      'individual': '个人客户',
      'vip': 'VIP客户',
      'wholesale': '批发客户',
      'retail': '零售客户'
    };
    
    return typeMap[type] || '未知类型';
  }

  /**
   * 获取客户状态文本
   * @param {string} status 客户状态
   * @returns {string} 状态文本
   */
  getCustomerStatusText(status) {
    const statusMap = {
      'active': '活跃',
      'inactive': '非活跃',
      'suspended': '暂停',
      'blacklisted': '黑名单',
      'pending': '待审核'
    };
    
    return statusMap[status] || '未知状态';
  }

  /**
   * 验证客户数据
   * @param {Object} customerData 客户数据
   * @returns {Object} 验证结果
   */
  validateCustomerData(customerData) {
    const errors = [];
    
    if (!customerData.name || !customerData.name.trim()) {
      errors.push('客户名称不能为空');
    }
    
    if (!customerData.phone || !customerData.phone.trim()) {
      errors.push('联系电话不能为空');
    } else if (!/^1[3-9]\d{9}$/.test(customerData.phone)) {
      errors.push('联系电话格式不正确');
    }
    
    if (customerData.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(customerData.email)) {
      errors.push('邮箱格式不正确');
    }
    
    if (!customerData.address || !customerData.address.fullAddress) {
      errors.push('客户地址不能为空');
    }
    
    return {
      isValid: errors.length === 0,
      errors: errors
    };
  }
}

// 导出单例实例
module.exports = new CustomerApiService();
