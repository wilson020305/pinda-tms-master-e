import store from '@/store'
import { ROLE_KEYS, normalizeRole } from '@/config/roles'

const getUserContext = () => {
  const user = store?.state?.account?.user || {}
  const role = normalizeRole(user.role || user.roleCode || user.roleName || localStorage.getItem('USER_ROLE') || localStorage.getItem('userRole'))
  const userId = user.id || user.userId || localStorage.getItem('userId') || localStorage.getItem('memberId') || ''
  const orgId = user.orgId || user.organizationId || localStorage.getItem('orgId') || ''
  return { role, userId, orgId }
}

const matchOwner = (row, userId, ownerKeys) => {
  if (!userId) return true
  const keys = ownerKeys && ownerKeys.length > 0 ? ownerKeys : [
    'createUser',
    'create_user',
    'creatorId',
    'creator_id',
    'ownerId',
    'owner_id',
    'userId',
    'user_id',
    'memberId',
    'member_id',
    'assigneeId',
    'assignee_id',
    'executorId',
    'executor_id'
  ]
  return keys.some(key => {
    const val = row && row[key]
    return val !== undefined && val !== null && String(val) === String(userId)
  })
}

const matchOrg = (row, orgId, orgKeys) => {
  if (!orgId) return true
  const keys = orgKeys && orgKeys.length > 0 ? orgKeys : [
    'orgId',
    'org_id',
    'organizationId',
    'organization_id',
    'deptId',
    'dept_id',
    'tenantOrgId',
    'currentAgencyId',
    'current_agency_id'
  ]
  return keys.some(key => {
    const val = row && row[key]
    return val !== undefined && val !== null && String(val) === String(orgId)
  })
}

export const filterListByRole = (list, options = {}) => {
  if (!Array.isArray(list)) return list
  // 暂时移除权限过滤，返回全部数据，方便联调
  return list
  /*
  const { role, userId, orgId } = getUserContext()
  if (role === ROLE_KEYS.SYSTEM_ADMIN) return list
  if (role === ROLE_KEYS.BUSINESS_ADMIN) {
    return list.filter(row => matchOrg(row, orgId, options.orgKeys))
  }
  return list.filter(row => matchOwner(row, userId, options.ownerKeys))
  */
}

export const guardActionByRole = (allowedRoles) => {
  const { role } = getUserContext()
  if (!allowedRoles || allowedRoles.length === 0) return true
  return allowedRoles.includes(role)
}
