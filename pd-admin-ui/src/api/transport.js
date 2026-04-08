import request from '@/utils/request'

// 获取调度列表
export function getDispatchList(params) {
  return request({
    url: '/transport-api/dispatch',
    method: 'get',
    params
  })
}

// 创建调度
export function createDispatch(data) {
  return request({
    url: '/transport-api/dispatch',
    method: 'post',
    data
  })
}

// 更新调度
export function updateDispatch(id, data) {
  return request({
    url: `/transport-api/dispatch/${id}`,
    method: 'put',
    data
  })
}

// 获取可用订单
export function getAvailableOrders(params) {
  return request({
    url: '/transport-api/available-orders',
    method: 'get',
    params
  })
}

// 获取可用司机
export function getAvailableDrivers(params) {
  return request({
    url: '/transport-api/available-drivers',
    method: 'get',
    params
  })
}

// 获取可用车辆
export function getAvailableVehicles(params) {
  return request({
    url: '/transport-api/available-vehicles',
    method: 'get',
    params
  })
}

// 删除调度
export function deleteDispatch(id) {
  return request({
    url: `/transport-api/dispatch/${id}`,
    method: 'delete'
  })
}

// 获取运单轨迹
export function getOrderLocus(orderId) {
  return request({
    url: `/dispatch-api/orderLocus/point/${orderId}`,
    method: 'get'
  })
}
