import axiosApi from './AxiosApi.js'

function normalizePageParams(params = {}) {
  return {
    current: params.current || params.page || 1,
    size: params.size || params.pageSize || 10,
    ...params
  }
}

function normalizeUserPayload(data = {}) {
  return {
    id: data.id,
    account: data.account || data.username,
    name: data.name || data.realName,
    mobile: data.mobile || data.phone,
    email: data.email,
    orgId: data.orgId || 1,
    stationId: data.stationId || 1,
    status: data.status
  }
}

// 新增的API函数，与前端页面导入保持一致
export function getUserList(params) {
  return axiosApi({
    url: `/authority/user/page`,
    method: 'GET',
    formData: true,
    data: normalizePageParams(params)
  })
}

export function createUser(data) {
  const payload = normalizeUserPayload(data)
  return axiosApi({
    url: `/authority/user`,
    method: 'POST',
    data: {
      ...payload,
      password: data.password || '123456'
    }
  })
}

export function updateUser(data) {
  const payload = normalizeUserPayload(data)
  return axiosApi({
    url: `/authority/user`,
    method: 'PUT',
    data: payload
  })
}

export function deleteUser(ids) {
  const idList = Array.isArray(ids) ? ids : [ids]
  return axiosApi({
    url: `/authority/user`,
    method: 'DELETE',
    data: { ids: idList }
  })
}

const apiList = {
  page: {
    method: 'GET',
    url: `/authority/user/page`
  },
  save: {
    method: 'POST',
    url: `/authority/user`
  },
  update: {
    method: 'PUT',
    url: `/authority/user`
  },
  avatar: {
    method: 'PUT',
    url: `/authority/user/avatar`
  },
  delete: {
    method: 'DELETE',
    url: `/authority/user`
  },
  reset: {
    method: 'GET',
    url: `/authority/user/reset`
  },
  updatePassword: {
    method: 'PUT',
    url: `/authority/user/password`
  }
}

export default {
  page (data) {
    return axiosApi({
      ...apiList.page,
      formData: true,
      data: normalizePageParams(data)
    })
  },
  save (data) {
    return axiosApi({
      ...apiList.save,
      data: {
        ...normalizeUserPayload(data),
        password: data.password || '123456'
      }
    })
  },
  update (data) {
    return axiosApi({
      ...apiList.update,
      data: normalizeUserPayload(data)
    })
  },
  updatePassword (data) {
    return axiosApi({
      ...apiList.updatePassword,
      data
    })
  },
  delete (data) {
    const ids = Array.isArray(data) ? data : (data && data.ids) ? data.ids : [data]
    return axiosApi({
      ...apiList.delete,
      data: { ids }
    })
  },
  reset (data) {
    return axiosApi({
      ...apiList.reset,
      data
    })
  },
  avatar (data) {
    return axiosApi({
      ...apiList.avatar,
      data
    })
  }
}
