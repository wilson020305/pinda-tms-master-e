import axiosApi from './AxiosApi.js'

function normalizePageParams(params = {}) {
  return {
    current: params.current || params.page || 1,
    size: params.size || params.pageSize || 10,
    ...params
  }
}

function normalizePermissionPayload(data = {}) {
  return {
    id: data.id,
    name: data.name,
    code: data.code,
    method: data.method,
    url: data.url,
    menuId: data.menuId || null,
    describe: data.describe || data.description || ''
  }
}

export function getPermissionList(params) {
  return axiosApi({
    url: `/authority/resource/page`,
    method: 'GET',
    formData: true,
    data: normalizePageParams(params)
  })
}

export function getPermissionTree() {
  return axiosApi({
    url: `/authority/menu/tree`,
    method: 'GET'
  })
}

export function getPermissionById(id) {
  return axiosApi({
    url: `/authority/resource/${id}`,
    method: 'GET'
  })
}

export function createPermission(data) {
  return axiosApi({
    url: `/authority/resource`,
    method: 'POST',
    data: normalizePermissionPayload(data)
  })
}

export function updatePermission(id, data) {
  const payload = normalizePermissionPayload(data)
  return axiosApi({
    url: `/authority/resource`,
    method: 'PUT',
    data: { ...payload, id }
  })
}

export function deletePermission(ids) {
  const idList = Array.isArray(ids) ? ids : [ids]
  return axiosApi({
    url: `/authority/resource`,
    method: 'DELETE',
    data: { ids: idList }
  })
}

export function batchDeletePermission(ids) {
  return axiosApi({
    url: `/authority/resource`,
    method: 'DELETE',
    data: { ids }
  })
}

export function getPermissionsByRoleId(roleId) {
  return axiosApi({
    url: `/role/authority/${roleId}`,
    method: 'GET'
  })
}

export function getPermissionsByUserId(userId) {
  return axiosApi({
    url: `/authority/resource`,
    method: 'GET',
    data: { userId }
  })
}

export function assignPermissionsToRole(roleId, permissionIds) {
  return axiosApi({
    url: `/role/authority`,
    method: 'POST',
    data: {
      roleId,
      authorityIdList: permissionIds
    }
  })
}
