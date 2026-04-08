import request from '@/utils/request'

export const PerformanceApi = {
  page(partnerId, params = {}) {
    return request({ url: `/partner/${partnerId}/performances/page`, method: 'get', params })
  },
  create(partnerId, data) {
    return request({ url: `/partner/${partnerId}/performances`, method: 'post', data })
  },
  update(partnerId, id, data) {
    return request({ url: `/partner/${partnerId}/performances/${id}`, method: 'put', data })
  },
  remove(partnerId, id) {
    return request({ url: `/partner/${partnerId}/performances/${id}`, method: 'delete' })
  }
}

export default PerformanceApi

