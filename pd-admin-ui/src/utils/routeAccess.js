import store from '@/store'
import { normalizeRole, normalizeRoleList, ROLE_CODES } from '@/config/roles'
import { hasAnyPermission, getRolePermissions } from '@/config/permissions'

export const getCurrentRole = () => {
  const user = store?.state?.account?.user || {}
  const role = user.role || user.roleCode || user.roleName || localStorage.getItem('USER_ROLE') || localStorage.getItem('userRole') || ''
  return normalizeRole(role)
}

export const getCurrentPermissions = () => {
  const role = getCurrentRole()
  const perms = store?.state?.account?.permissions
  if (Array.isArray(perms) && perms.length > 0) {
    return perms
  }
  return getRolePermissions(role)
}

export const canAccessRoute = (route, role, permissions) => {
  if (!route) return false
  const meta = route.meta || {}
  const currentRole = normalizeRole(role)
  if (Array.isArray(meta.roles) && meta.roles.length > 0) {
    const allowedRoles = normalizeRoleList(meta.roles)
    if (!allowedRoles.includes(currentRole)) return false
  }
  if (Array.isArray(meta.permissions) && meta.permissions.length > 0) {
    if (!hasAnyPermission(permissions, meta.permissions)) return false
  }
  return true
}

export const filterRoutesByRole = (routes, role, permissions) => {
  if (!Array.isArray(routes)) return []
  const currentRole = normalizeRole(role) || ROLE_CODES.ROLE_OPS
  return routes.reduce((acc, route) => {
    const current = { ...route }
    if (current.children && current.children.length > 0) {
      current.children = filterRoutesByRole(current.children, currentRole, permissions)
    }
    const allowed = canAccessRoute(current, currentRole, permissions)
    if (!allowed) return acc
    if (current.children && current.children.length === 0 && route.children && route.children.length > 0) {
      return acc
    }
    acc.push(current)
    return acc
  }, [])
}
