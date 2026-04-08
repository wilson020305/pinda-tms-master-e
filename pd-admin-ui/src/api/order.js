import request from '@/utils/request'

// 获取订单列表 - 修复路径匹配后端Controller
export function getOrderList(data) {
  return request({
    url: '/order/page',
    method: 'post',
    data
  })
}

// 获取订单详情
export function getOrderDetail(id) {
  return request({
    url: `/order/${id}`,
    method: 'get'
  })
}

// 创建订单（通过 Query 传递 memberId）
export function createOrder(data, memberId) {
  return request({
    url: '/order/create',
    method: 'post',
    params: { memberId },
    data
  })
}

// 更新订单
export function updateOrder(id, data) {
  return request({
    url: `/order/${id}`,
    method: 'put',
    data
  })
}

// 更新订单状态（匹配后端接口）
export function updateOrderStatus(id, data) {
  return request({
    url: `/order/${id}/status`,
    method: 'put',
    params: {
      status: data.status,
      trackingNumber: data.trackingNumber
    }
  })
}

// 分配订单（调用更新状态接口）
export function assignOrder(id, data) {
  return request({
    url: `/order/${id}/status`,
    method: 'put',
    params: {
      status: 2, // 已分配状态
      ...data
    }
  })
}

// 删除订单
export function deleteOrder(id) {
  return request({
    url: `/order/${id}`,
    method: 'delete'
  })
}

// 导出订单数据
export function exportOrderData(params) {
  return request({
    url: '/order/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}

// 根据用户角色获取订单
export function getOrdersByUserRole(params) {
  return request({
    url: '/order/user',
    method: 'get',
    params
  })
}

// 订单统计信息
export function getOrderStatistics() {
  return request({
    url: '/order/statistics',
    method: 'get'
  })
}
