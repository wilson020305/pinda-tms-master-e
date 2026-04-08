import request from '@/utils/request'

// 地点管理API

/**
 * 获取地点列表
 * @param {Object} params 查询参数
 */
export function getLocationList(params) {
  return request({
    url: '/location-api/locations/page',
    method: 'get',
    params
  })
}

/**
 * 获取地点详情
 * @param {String} id 地点ID
 */
export function getLocationDetail(id) {
  return request({
    url: `/location-api/locations/${id}`,
    method: 'get'
  })
}

/**
 * 创建地点
 * @param {Object} data 地点数据
 */
export function createLocation(data) {
  return request({
    url: '/location-api/locations',
    method: 'post',
    data
  })
}

/**
 * 更新地点
 * @param {String} id 地点ID
 * @param {Object} data 更新数据
 */
export function updateLocation(id, data) {
  return request({
    url: `/location-api/locations/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除地点
 * @param {String} id 地点ID
 */
export function deleteLocation(id) {
  return request({
    url: `/location-api/locations/${id}`,
    method: 'delete'
  })
}

/**
 * 查询附近地点
 * @param {Object} params 查询参数
 * @param {Number} params.longitude 经度
 * @param {Number} params.latitude 纬度
 * @param {Number} params.radiusKm 搜索半径（公里）
 * @param {String} params.type 地点类型（可选）
 * @param {Number} params.limit 返回数量限制（可选）
 */
export function getNearbyLocations(params) {
  return request({
    url: '/location-api/locations/nearby',
    method: 'get',
    params
  })
}

/**
 * 范围查询地点
 * @param {Object} params 查询参数
 * @param {Number} params.minLongitude 最小经度
 * @param {Number} params.maxLongitude 最大经度
 * @param {Number} params.minLatitude 最小纬度
 * @param {Number} params.maxLatitude 最大纬度
 * @param {String} params.type 地点类型（可选）
 */
export function getLocationsByRange(params) {
  return request({
    url: '/location-api/locations/range',
    method: 'get',
    params
  })
}

/**
 * 获取地点统计信息
 * @param {Object} params 查询参数
 */
export function getLocationStatistics(params) {
  return request({
    url: '/location-api/locations/statistics',
    method: 'get',
    params
  })
}

/**
 * 批量导入地点
 * @param {File} file 导入文件
 */
export function importLocations(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/location-api/locations/import',
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

/**
 * 导出地点数据
 * @param {Object} params 导出参数
 */
export function exportLocations(params) {
  return request({
    url: '/location-api/locations/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}

/**
 * 地理编码 - 根据地址获取坐标
 * @param {String} address 地址
 */
export function geocodeAddress(address) {
  return request({
    url: '/location-api/locations/geocode',
    method: 'get',
    params: { address }
  })
}

/**
 * 逆地理编码 - 根据坐标获取地址
 * @param {Number} longitude 经度
 * @param {Number} latitude 纬度
 */
export function reverseGeocode(longitude, latitude) {
  return request({
    url: '/location-api/locations/reverse-geocode',
    method: 'get',
    params: { longitude, latitude }
  })
}

/**
 * 计算两点间距离
 * @param {Object} params 计算参数
 * @param {Number} params.fromLongitude 起点经度
 * @param {Number} params.fromLatitude 起点纬度
 * @param {Number} params.toLongitude 终点经度
 * @param {Number} params.toLatitude 终点纬度
 */
export function calculateDistance(params) {
  return request({
    url: '/location-api/locations/distance',
    method: 'get',
    params
  })
}

/**
 * 获取路径规划
 * @param {Object} params 路径参数
 * @param {Array} params.waypoints 途经点数组 [{longitude, latitude, name}]
 * @param {String} params.strategy 路径策略 (shortest/fastest)
 */
export function getRoutePlanning(params) {
  return request({
    url: '/location-api/locations/route',
    method: 'post',
    data: params
  })
}

/**
 * 验证地点信息
 * @param {Object} data 地点数据
 */
export function validateLocation(data) {
  return request({
    url: '/location-api/locations/validate',
    method: 'post',
    data
  })
}

/**
 * 获取地点类型选项
 */
export function getLocationTypes() {
  return request({
    url: '/location-api/locations/types',
    method: 'get'
  })
}

/**
 * 获取省市区数据
 * @param {String} parentId 父级ID（可选）
 */
export function getRegions(parentId) {
  return request({
    url: '/location-api/locations/regions',
    method: 'get',
    params: { parentId }
  })
}

/**
 * 搜索地点建议
 * @param {String} keyword 搜索关键词
 * @param {String} city 城市（可选）
 */
export function searchLocationSuggestions(keyword, city) {
  return request({
    url: '/location-api/locations/suggestions',
    method: 'get',
    params: { keyword, city }
  })
}
