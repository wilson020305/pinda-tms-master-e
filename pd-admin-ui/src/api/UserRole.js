import request from '@/utils/request'

const baseUrl = '/user-role'

export function getUserRolesByUserId(userId) {
  return request({
    url: baseUrl + '/user/' + userId,
    method: 'get'
  })
}

export function getUsersByRoleId(roleId) {
  return request({
    url: baseUrl + '/role/' + roleId,
    method: 'get'
  })
}

export function assignRolesToUser(userId, roleIds) {
  return request({
    url: baseUrl + '/assign/user',
    method: 'post',
    data: { userId, roleIds }
  })
}

export function assignUsersToRole(roleId, userIds) {
  return request({
    url: baseUrl + '/assign/role',
    method: 'post',
    data: { roleId, userIds }
  })
}

export function removeUserRole(userId, roleId) {
  return request({
    url: baseUrl + '/remove',
    method: 'delete',
    data: { userId, roleId }
  })
}

export function batchAssignRolesToUsers(userIds, roleIds) {
  return request({
    url: baseUrl + '/batch/assign',
    method: 'post',
    data: { userIds, roleIds }
  })
}
