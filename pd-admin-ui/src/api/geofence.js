import request from '@/utils/request'

/**
 * 地理围栏 API
 */

// 创建围栏
export function createGeofence(data) {
  return request({
    url: '/geofence-api/geofence',
    method: 'post',
    data
  })
}

// 可按需补充：分页、详情、删除、启用/禁用...
export function getGeofencePage(params) {
  return request({
    url: '/geofence-api/geofence/page',
    method: 'get',
    params
  })
}

