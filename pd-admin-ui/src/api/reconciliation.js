import request from '@/utils/request'

// 获取对账列表
export function getReconciliationList(params) {
  return request({
    url: '/reconciliation/list',
    method: 'get',
    params
  })
}

// 创建对账记录
export function createReconciliation(data) {
  return request({
    url: '/reconciliation/create',
    method: 'post',
    data
  })
}

// 更新对账状态
export function updateReconciliationStatus(id, data) {
  return request({
    url: `/reconciliation/${id}/status`,
    method: 'put',
    data
  })
}

// 获取对账详情
export function getReconciliationDetail(id) {
  return request({
    url: `/reconciliation/${id}`,
    method: 'get'
  })
}

// 导出对账数据
export function exportReconciliationData(params) {
  return request({
    url: '/reconciliation/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}
