import axiosApi from './AxiosApi.js'

function normalizePageParams(params = {}) {
  return {
    current: params.current || params.page || 1,
    size: params.size || params.pageSize || 10,
    ...params
  }
}

function normalizeRolePayload(data = {}) {
  const rawDsType = data.dsType
  let dsType = { code: 'SELF' }
  if (rawDsType && typeof rawDsType === 'object' && rawDsType.code) {
    dsType = { code: rawDsType.code }
  } else if (typeof rawDsType === 'string' && rawDsType) {
    dsType = { code: rawDsType }
  }
  return {
    id: data.id,
    name: data.name,
    code: data.code,
    describe: data.describe || data.description,
    dsType,
    status: data.status
  }
}

const apiList = {
  page: {
    url: `/authority/role/page`,
    method: 'GET'
  },
  save: {
    url: `/authority/role`,
    method: 'POST'
  },
  update: {
    url: `/authority/role`,
    method: 'PUT'
  },
  delete: {
    url: `/authority/role`,
    method: 'DELETE'
  },
  saveUserRole: {
    url: `/authority/role/user`,
    method: 'PUT'
  },
  saveRoleAuthority: {
    url: `/authority/role/authority`,
    method: 'POST'
  }

}

// 新增的API函数，与前端页面导入保持一致
export function getRoleList(params) {
  return axiosApi({
    url: `/authority/role/page`,
    method: 'GET',
    formData: true,
    data: normalizePageParams(params)
  })
}

export function createRole(data) {
  const payload = normalizeRolePayload(data)
  return axiosApi({
    url: `/authority/role`,
    method: 'POST',
    data: payload
  })
}

export function updateRole(id, data) {
  const payload = normalizeRolePayload(data)
  return axiosApi({
    url: `/authority/role`,
    method: 'PUT',
    data: { ...payload, id }
  })
}

export function deleteRole(ids) {
  const idList = Array.isArray(ids) ? ids : [ids]
  return axiosApi({
    url: `/authority/role`,
    method: 'DELETE',
    data: { ids: idList }
  })
}

export function batchDeleteRole(ids) {
  return axiosApi({
    url: `/authority/role`,
    method: 'DELETE',
    data: { ids }
  })
}

export function getPermissionsByRoleId(roleId) {
  return axiosApi({
    url: `/authority/role/authority/${roleId}`,
    method: 'GET'
  })
}

export function assignPermissionsToRole(roleId, permissions) {
  const menuIdList = permissions?.menuIdList || []
  const resourceIdList = permissions?.resourceIdList || []
  return axiosApi({
    url: `/authority/role/authority`,
    method: 'POST',
    data: {
      roleId,
      menuIdList,
      resourceIdList
    }
  })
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
      data: normalizeRolePayload(data)
    })
  },
  update (data) {
    return axiosApi({
      ...apiList.update,
      data: normalizeRolePayload(data)
    })
  },
  delete (data) {
    const ids = Array.isArray(data) ? data : (data && data.ids) ? data.ids : [data]
    return axiosApi({
      ...apiList.delete,
      data: { ids }
    })
  },
  get (id) {
    return axiosApi({
      url: `/authority/role/${id}`,
      method: 'GET'
    })
  },
  check (code) {
    return axiosApi({
      url: `/authority/role/check/${code}`,
      method: 'GET'
    })
  },
  saveUserRole (data) {
    return axiosApi({
      ...apiList.saveUserRole,
      data
    })
  },
  findUserIdByRoleId (roleId) {
    return axiosApi({
      url: `/authority/role/user/${roleId}`,
      method: 'GET'
    })
  },
  findAuthorityIdByRoleId (roleId) {
    return axiosApi({
      url: `/authority/role/authority/${roleId}`,
      method: 'GET'
    })
  },
  saveRoleAuthority (data) {
    return axiosApi({
      ...apiList.saveRoleAuthority,
      data
    })
  }
}
