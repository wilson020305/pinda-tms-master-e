import { ROLE_CODES } from '@/config/roles'
import { PERMISSIONS, getRolePermissions, hasAnyPermission } from '@/config/permissions'

export const ACTION_KEYS = {
  PAGE_DASHBOARD_VIEW: 'page.dashboard.view',
  ORDER_CREATE: 'order.create',
  ORDER_EDIT: 'order.edit',
  ORDER_BATCH_CONFIRM: 'order.batch.confirm',
  ORDER_BATCH_DISPATCH: 'order.batch.dispatch',
  ORDER_EXPORT: 'order.export',
  ORDER_LIFECYCLE: 'order.lifecycle',
  SYSTEM_USER_CREATE: 'system.user.create',
  SYSTEM_USER_EDIT: 'system.user.edit',
  SYSTEM_USER_DELETE: 'system.user.delete',
  SYSTEM_ROLE_CREATE: 'system.role.create',
  SYSTEM_ROLE_EDIT: 'system.role.edit',
  SYSTEM_ROLE_PERMISSION: 'system.role.permission',
  SYSTEM_ROLE_DELETE: 'system.role.delete',
  SYSTEM_PERMISSION_CREATE: 'system.permission.create',
  SYSTEM_PERMISSION_EDIT: 'system.permission.edit',
  SYSTEM_PERMISSION_DELETE: 'system.permission.delete'
}

export const ACTION_PERMISSION_MAP = {
  [ACTION_KEYS.PAGE_DASHBOARD_VIEW]: [PERMISSIONS.ORDER.VIEW],
  [ACTION_KEYS.ORDER_CREATE]: [PERMISSIONS.ORDER.CREATE],
  [ACTION_KEYS.ORDER_EDIT]: [PERMISSIONS.ORDER.UPDATE],
  [ACTION_KEYS.ORDER_BATCH_CONFIRM]: [PERMISSIONS.ORDER.DISPATCH_CONFIRM],
  [ACTION_KEYS.ORDER_BATCH_DISPATCH]: [PERMISSIONS.ORDER.ASSIGN],
  [ACTION_KEYS.ORDER_EXPORT]: [PERMISSIONS.REPORT.EXPORT],
  [ACTION_KEYS.ORDER_LIFECYCLE]: [PERMISSIONS.ORDER.RECEIPT_REGISTER],
  [ACTION_KEYS.SYSTEM_USER_CREATE]: [PERMISSIONS.SYSTEM.USER],
  [ACTION_KEYS.SYSTEM_USER_EDIT]: [PERMISSIONS.SYSTEM.USER],
  [ACTION_KEYS.SYSTEM_USER_DELETE]: [PERMISSIONS.SYSTEM.USER],
  [ACTION_KEYS.SYSTEM_ROLE_CREATE]: [PERMISSIONS.SYSTEM.ROLE],
  [ACTION_KEYS.SYSTEM_ROLE_EDIT]: [PERMISSIONS.SYSTEM.ROLE],
  [ACTION_KEYS.SYSTEM_ROLE_PERMISSION]: [PERMISSIONS.SYSTEM.ROLE],
  [ACTION_KEYS.SYSTEM_ROLE_DELETE]: [PERMISSIONS.SYSTEM.ROLE],
  [ACTION_KEYS.SYSTEM_PERMISSION_CREATE]: [PERMISSIONS.SYSTEM.PERMISSION],
  [ACTION_KEYS.SYSTEM_PERMISSION_EDIT]: [PERMISSIONS.SYSTEM.PERMISSION],
  [ACTION_KEYS.SYSTEM_PERMISSION_DELETE]: [PERMISSIONS.SYSTEM.PERMISSION]
}

const parsePermissionFromAction = (action) => {
  if (!action || typeof action !== 'string') return ''
  if (action.includes(':')) return action
  if (action.includes('.')) return action.split('.').join(':')
  return ''
}

export const canRoleAccessAction = (role, action, permissions = []) => {
  const explicitPermission = parsePermissionFromAction(action)
  const actionPermissions = ACTION_PERMISSION_MAP[action] || (explicitPermission ? [explicitPermission] : [])
  if (actionPermissions.length === 0) {
    return role === ROLE_CODES.ROLE_SYS_ADMIN
  }
  const rolePermissions = Array.isArray(permissions) && permissions.length > 0
    ? permissions
    : getRolePermissions(role)
  return hasAnyPermission(rolePermissions, actionPermissions)
}

export const buildRoleActionTable = () => {
  const roles = [
    ROLE_CODES.ROLE_FLEET_DISPATCHER,
    ROLE_CODES.ROLE_RECON_SETTLEMENT,
    ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS,
    ROLE_CODES.ROLE_MASTERDATA_ADMIN,
    ROLE_CODES.ROLE_OPS_ANALYST,
    ROLE_CODES.ROLE_IAM_ADMIN,
    ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN
  ]
  return Object.values(ACTION_KEYS).map((action) => {
    const row = { action }
    roles.forEach((role) => {
      row[role] = canRoleAccessAction(role, action)
    })
    return row
  }).filter((row) => roles.some(role => row[role]))
}
