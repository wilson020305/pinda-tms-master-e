import request from '@/utils/request'

export const AgreementApi = {
  page(partnerId, params = {}) {
    return request({
      url: `/partner/${partnerId}/agreements/page`,
      method: 'get',
      params
    })
  },
  create(partnerId, data) {
    return request({ url: `/partner/${partnerId}/agreements`, method: 'post', data })
  },
  update(partnerId, id, data) {
    return request({ url: `/partner/${partnerId}/agreements/${id}`, method: 'put', data })
  },
  remove(partnerId, id) {
    return request({ url: `/partner/${partnerId}/agreements/${id}`, method: 'delete' })
  },
  changeStatus(id, status) {
    return request({ url: `/partner/0/agreements/${id}/status`, method: 'put', params: { status } })
  }
}

export default AgreementApi

