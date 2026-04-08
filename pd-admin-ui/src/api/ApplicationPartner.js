import request from '@/utils/request'

export const ApplicationPartnerApi = {
  page(params = {}) {
    return request({ url: '/partner/application/page', method: 'get', params })
  },
  submit(data) {
    return request({ url: '/partner/application', method: 'post', data })
  },
  review(id, decision, comment) {
    return request({ url: `/partner/application/${id}/review`, method: 'post', params: { decision, comment } })
  }
}

export default ApplicationPartnerApi

