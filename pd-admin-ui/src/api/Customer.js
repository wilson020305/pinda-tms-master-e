import request from '@/utils/request'

// 客户管理API
export const CustomerApi = {
  // 获取客户列表
  getCustomerList(params) {
    return request({
      url: '/customer/page',
      method: 'get',
      params
    })
  },

  // 获取客户详情
  getCustomerDetail(id) {
    return request({
      url: `/customer/${id}`,
      method: 'get'
    })
  },

  // 新增客户
  createCustomer(data) {
    return request({
      url: '/customer',
      method: 'post',
      data
    })
  },

  // 更新客户
  updateCustomer(id, data) {
    return request({
      url: `/customer/${id}`,
      method: 'put',
      data
    })
  },

  // 删除客户
  deleteCustomer(id) {
    return request({
      url: `/customer/${id}`,
      method: 'delete'
    })
  },

  // 批量删除客户
  batchDeleteCustomer(ids) {
    return request({
      url: '/customer/batch',
      method: 'delete',
      data: { ids }
    })
  },

  // 导出客户数据
  exportCustomer(params) {
    return request({
      url: '/customer/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // 获取客户标签列表
  getCustomerTags() {
    return request({
      url: '/customer/tags',
      method: 'get'
    })
  },

  // 获取客户地址列表
  getCustomerAddresses(customerId) {
    return request({
      url: `/customer/${customerId}/addresses`,
      method: 'get'
    })
  },

  // 获取客户联系人列表
  getCustomerContacts(customerId) {
    return request({
      url: `/customer/${customerId}/contacts`,
      method: 'get'
    })
  },

  // 更新客户状态
  updateCustomerStatus(id, status) {
    return request({
      url: `/customer/${id}/status`,
      method: 'put',
      data: { status }
    })
  },

  updateReviewStatus(id, reviewStatus) {
    return request({
      url: `/customer/${id}/review-status`,
      method: 'put',
      data: { reviewStatus }
    })
  }
}

export default CustomerApi
