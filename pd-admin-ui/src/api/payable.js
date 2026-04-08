import request from '@/utils/request'

// 查询应付账款记录
export function getPayableRecords(params) {
  return request({
    url: '/payable/records',
    method: 'get',
    params
  })
}

// 创建应付账款记录（如由结算产出，可隐藏此入口）
export function createPayableRecord(data) {
  return request({
    url: '/payable/record',
    method: 'post',
    data
  })
}

// 查询付款审批列表
export function getPaymentApprovals(params) {
  return request({
    url: '/payable/approvals',
    method: 'get',
    params
  })
}

// 发起付款审批
export function createPaymentApproval(data) {
  return request({
    url: '/payable/approval',
    method: 'post',
    data
  })
}

// 审批通过
export function approvePayment(approvalId, data) {
  return request({
    url: `/payable/approval/${approvalId}/approve`,
    method: 'post',
    data
  })
}

// 审批拒绝
export function rejectPayment(approvalId, data) {
  return request({
    url: `/payable/approval/${approvalId}/reject`,
    method: 'post',
    data
  })
}

export function confirmPayment(approvalId, data) {
  return request({
    url: `/payable/approval/${approvalId}/confirm`,
    method: 'post',
    data
  })
}
