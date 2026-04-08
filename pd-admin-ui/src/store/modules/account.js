import db from '@/utils/localstorage'
import { DEFAULT_PERMISSIONS, getRolePermissions } from '@/config/permissions'
import { normalizeRole } from '@/config/roles'
import { constRoutes } from '@/router'
import { filterRoutesByRole } from '@/utils/routeAccess'

// 临时路由数据，用于开发阶段显示菜单
const tempRoutes = [
  {
    path: '/order',
    name: 'OrderManagement',
    meta: { title: '订单管理', icon: 'el-icon-s-order' },
    children: [
      {
        path: 'list',
        name: 'OrderList',
        meta: { title: '订单列表', icon: 'el-icon-list' }
      },
      {
        path: 'create',
        name: 'CreateOrder',
        meta: { title: '创建订单', icon: 'el-icon-plus' },
        hidden: true
      }
    ]
  },
  {
    path: '/customer',
    name: 'CustomerManagement',
    meta: { title: '客户管理', icon: 'el-icon-user' },
    children: [
      {
        path: 'list',
        name: 'CustomerList',
        meta: { title: '客户列表', icon: 'el-icon-user-solid' }
      },
      {
        path: 'add',
        name: 'CustomerAdd',
        meta: { title: '添加客户', icon: 'el-icon-plus' }
      }
    ]
  },
  {
    path: '/partner',
    name: 'PartnerManagement',
    meta: { title: '合作伙伴管理', icon: 'el-icon-s-cooperation' },
    children: [
      {
        path: 'list',
        name: 'PartnerList',
        meta: { title: '合作伙伴列表', icon: 'el-icon-user-solid' }
      },
      {
        path: 'add',
        name: 'PartnerAdd',
        meta: { title: '新增合作伙伴', icon: 'el-icon-plus' },
        hidden: true
      },
      {
        path: 'edit/:id',
        name: 'PartnerEdit',
        meta: { title: '编辑合作伙伴', icon: 'el-icon-edit' },
        hidden: true
      },
      {
        path: 'view/:id',
        name: 'PartnerView',
        meta: { title: '合作伙伴详情', icon: 'el-icon-view' },
        hidden: true
      }
    ]
  },

  {
    path: '/transport',
    name: 'TransportManagement',
    meta: { title: '运输管理', icon: 'el-icon-truck' },
    children: [
      {
        path: 'dispatch',
        name: 'Dispatch',
        meta: { title: '调度管理', icon: 'el-icon-s-cooperation' }
      },
      {
        path: 'tracking',
        name: 'Tracking',
        meta: { title: '在途跟踪', icon: 'el-icon-location-information' }
      },
      {
        path: 'geofence',
        name: 'Geofence',
        meta: { title: '地理围栏', icon: 'el-icon-map-location' }
      }
    ]
  },
  {
    path: '/waybill',
    name: 'WaybillManagement',
    meta: { title: '运单管理', icon: 'el-icon-document' },
    children: [
      { path: 'list', name: 'WaybillList', meta: { title: '运单管理', icon: 'el-icon-document' } },
      { path: 'print/:id', name: 'WaybillPrint', meta: { title: '打印面单', icon: 'el-icon-printer' }, hidden: true }
    ]
  },
  {
    path: '/cargo',
    name: 'CargoManagement',
    meta: { title: '货物主数据管理', icon: 'el-icon-box' },
    children: [
      { path: 'list', name: 'CargoList', meta: { title: '货物列表', icon: 'el-icon-goods' } },
      { path: 'category', name: 'CargoCategoryList', meta: { title: '货物分类', icon: 'el-icon-menu' } },
      { path: 'add', name: 'CargoAdd', meta: { title: '新增货物', icon: 'el-icon-plus' }, hidden: true },
      { path: 'edit/:id', name: 'CargoEdit', meta: { title: '编辑货物', icon: 'el-icon-edit' }, hidden: true },
      { path: 'view/:id', name: 'CargoView', meta: { title: '货物详情', icon: 'el-icon-view' }, hidden: true }
    ]
  },
  {
    path: '/billing',
    name: 'BillingManagement',
    meta: { title: '计费管理', icon: 'el-icon-money' },
    children: [
      {
        path: 'calculation',
        name: 'Calculation',
        meta: { title: '费用计算', icon: 'el-icon-calculator' }
      },
      {
        path: 'reconciliation',
        name: 'Reconciliation',
        meta: { title: '对账管理', icon: 'el-icon-document-checked' }
      },
      {
        path: 'payable',
        name: 'PayableList',
        meta: { title: '应付账款', icon: 'el-icon-coin' }
      },
      {
        path: 'payable-approval',
        name: 'PayableApprovalList',
        meta: { title: '付款审批', icon: 'el-icon-success' }
      }
    ]
  },
  {
    path: '/report',
    name: 'ReportManagement',
    meta: { title: '报表管理', icon: 'el-icon-pie-chart' },
    children: [
      {
        path: 'performance',
        name: 'Performance',
        meta: { title: '绩效报表', icon: 'el-icon-data-analysis' }
      },
      {
        path: 'custom',
        name: 'Custom',
        meta: { title: '自定义报表', icon: 'el-icon-s-data' }
      }
    ]
  },
  {
    path: '/system',
    name: 'SystemManagement',
    meta: { title: '系统管理', icon: 'el-icon-setting' },
    children: [
      {
        path: 'user',
        name: 'UserManagement',
        meta: { title: '用户管理', icon: 'el-icon-user' }
      },
      {
        path: 'role',
        name: 'RoleManagement',
        meta: { title: '角色管理', icon: 'el-icon-s-check' }
      },
      {
        path: 'permission',
        name: 'PermissionManagement',
        meta: { title: '权限管理', icon: 'el-icon-key' }
      }
    ]
  }
]

export default {
  namespaced: true,
  state: {
    accessToken: db.get('ACCESS_TOKEN', ''),
    refreshToken: db.get('REFRESH_TOKEN', ''),
    token: db.get('TOKEN', ''),
    tenant: db.get('TENANT', ''),
    expireTime: db.get('EXPIRE_TIME', 0),
    user: db.get('USER', {}),
    userRole: normalizeRole(db.get('USER_ROLE', '') || db.get('userRole', '')),
    permissions: (() => {
      const cachedPermissions = db.get('PERMISSIONS', [])
      if (Array.isArray(cachedPermissions) && cachedPermissions.length > 0) {
        return cachedPermissions
      }
      return getRolePermissions(normalizeRole(db.get('USER_ROLE', '') || db.get('userRole', '')))
    })(),
    routes: (() => {
      const cachedRoutes = db.get('USER_ROUTER', [])
      if (Array.isArray(cachedRoutes) && cachedRoutes.length > 0) {
        return cachedRoutes
      }
      return []
    })()
  },
  mutations: {
    setTenant (state, val) {
      db.save('TENANT', val)
      state.accessToken = val
    },
    setAccessToken (state, val) {
      db.save('ACCESS_TOKEN', val)
      state.accessToken = val
    },
    setRefreshToken (state, val) {
      db.save('REFRESH_TOKEN', val)
      state.refreshToken = val
    },
    setToken (state, val) {
      db.save('TOKEN', val)
      state.token = val
    },
    setExpireTime (state, val) {
      db.save('EXPIRE_TIME', val)
      state.expireTime = val
    },
    setUser (state, val) {
      db.save('USER', val)
      state.user = val
    },
    setUserRole (state, val) {
      const role = normalizeRole(val)
      db.save('USER_ROLE', role)
      state.userRole = role
    },
    setPermissions (state, val) {
      db.save('PERMISSIONS', val)
      state.permissions = val
    },
    setRoutes (state, val) {
      db.save('USER_ROUTER', val)
      state.routes = val
    }
  },
  actions: {
    syncAccessByRole({ state, commit }, payload = {}) {
      const role = normalizeRole(payload.role || state.user?.role || state.user?.roleCode || state.user?.roleName || state.userRole)
      const permissions = Array.isArray(payload.permissions) && payload.permissions.length > 0
        ? payload.permissions
        : (getRolePermissions(role) || DEFAULT_PERMISSIONS)
      commit('setUserRole', role)
      commit('setPermissions', permissions)
      const routes = filterRoutesByRole(constRoutes, role, permissions)
      commit('setRoutes', routes)
      return { role, permissions, routes }
    }
  }
}
