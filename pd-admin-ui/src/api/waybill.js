import request from '@/utils/request'

// 运单分页查询（管理端聚合）
export function findWaybillPage(data) {
  return request({
    url: '/transport-order-manager/page',
    method: 'post',
    data
  })
}

// 运单详情（管理端聚合）
export function getWaybillDetail(id) {
  return request({
    url: `/transport-order-manager/${id}`,
    method: 'get'
  })
}

// 新建运单（工作服务直连，若网关未配置请隐藏入口）
export function createWaybill(data) {
  return request({
    url: '/transport-order-manager',
    method: 'post',
    data
  })
}

// 更新运单（可选）
export function updateWaybill(id, data) {
  return request({
    url: `/transport-order-manager/${id}`,
    method: 'put',
    data
  })
}

export function deleteWaybill(id) {
  return request({
    url: `/transport-order-manager/${id}`,
    method: 'delete'
  })
}
