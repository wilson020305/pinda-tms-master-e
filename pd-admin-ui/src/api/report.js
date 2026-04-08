import request from '@/utils/request'

// 获取绩效报表数据
export function getPerformanceReport(params) {
  return request({
    url: '/report/performance',
    method: 'get',
    params
  })
}

// 获取区域统计数据
export function getRegionStats(params) {
  return request({
    url: '/report/region-stats',
    method: 'get',
    params
  })
}

// 获取收入分析数据
export function getRevenueAnalysis(params) {
  return request({
    url: '/report/revenue-analysis',
    method: 'get',
    params
  })
}

// 获取订单趋势数据
export function getOrderTrends(params) {
  return request({
    url: '/report/order-trends',
    method: 'get',
    params
  })
}

// 创建自定义报表
export function createReport(data) {
  return request({
    url: '/report',
    method: 'post',
    data
  })
}
