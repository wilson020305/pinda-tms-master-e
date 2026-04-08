import Vue from 'vue'
import Router from 'vue-router'
import Layout from '@/layout'
import db from '@/utils/localstorage'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import { trackPageView } from '@/utils/analytics'
import { PERMISSIONS } from '@/config/permissions'
import { ROLE_CODES } from '@/config/roles'
Vue.use(Router)

const ROLE_OPS = ROLE_CODES.ROLE_OPS
const ROLE_BUSI_ADMIN = ROLE_CODES.ROLE_BUSI_ADMIN
const ROLE_SYS_ADMIN = ROLE_CODES.ROLE_SYS_ADMIN
const ROLE_CUSTOMER = ROLE_CODES.ROLE_CUSTOMER
const ROLE_FLEET_DISPATCHER = ROLE_CODES.ROLE_FLEET_DISPATCHER
const ROLE_RECON_SETTLEMENT = ROLE_CODES.ROLE_RECON_SETTLEMENT
const ROLE_CUSTOMER_PARTNER_OPS = ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS
const ROLE_MASTERDATA_ADMIN = ROLE_CODES.ROLE_MASTERDATA_ADMIN
const ROLE_OPS_ANALYST = ROLE_CODES.ROLE_OPS_ANALYST
const ROLE_IAM_ADMIN = ROLE_CODES.ROLE_IAM_ADMIN
const ROLE_PLATFORM_SUPER_ADMIN = ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN

export const constRoutes = [
  {
    path: '/redirect',
    component: Layout,
    redirect: '/redirect',
    hidden: true,
    children: [
      {
        path: '/redirect/:path*',
        component: () => import('@/views/redirect/index')
      }
    ]
  },
  {
    path: '/404',
    component: () => import('@/views/error-page/404'),
    hidden: true
  },
  {
    path: '/401',
    component: () => import('@/views/error-page/401'),
    hidden: true
  },
  {
    path: '/login',
    name: '登录页',
    component: () => import('@/views/login1/index')
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        component: () => import('@/views/dashboard/index'),
        name: 'Dashboard',
        meta: { title: '首页', icon: 'dashboard', affix: true, roles: [ROLE_FLEET_DISPATCHER, ROLE_RECON_SETTLEMENT, ROLE_CUSTOMER_PARTNER_OPS, ROLE_MASTERDATA_ADMIN, ROLE_OPS_ANALYST, ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [] }
      }
    ]
  },
  {
    path: '/base',
    component: Layout,
    redirect: '/base/driver',
    name: 'BaseManagement',
    meta: { title: '基础管理', icon: 'el-icon-truck', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.ORDER.ASSIGN] },
    children: [
      {
        path: 'driver',
        component: () => import('@/views/pinda/base/driver/Index'),
        name: 'DriverList',
        meta: { title: '司机管理', icon: 'el-icon-user', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.ORDER.ASSIGN] }
      },
      {
        path: 'vehicle',
        component: () => import('@/views/pinda/base/vehicle/Index'),
        name: 'VehicleList',
        meta: { title: '车辆管理', icon: 'el-icon-truck', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.ORDER.ASSIGN] }
      }
    ]
  },
  // TMS功能模块路由
  {
    path: '/order',
    component: Layout,
    redirect: '/order/list',
    name: 'OrderManagement',
    meta: { title: '订单管理', icon: 'el-icon-s-order', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN, ROLE_CUSTOMER], permissions: [PERMISSIONS.ORDER.VIEW] },
    children: [
      {
        path: 'list',
        component: () => import('@/views/order/index'),
        name: 'OrderList',
        meta: { title: '订单管理', icon: 'el-icon-list', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN, ROLE_CUSTOMER], permissions: [PERMISSIONS.ORDER.VIEW] }
      },
      {
        path: 'create',
        component: () => import('@/views/order/CreateOrder'),
        name: 'CreateOrder',
        meta: { title: '创建订单', icon: 'el-icon-plus', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN, ROLE_CUSTOMER], permissions: [PERMISSIONS.ORDER.CREATE] },
        hidden: true
      },
      {
        path: 'detail/:id',
        component: () => import('@/views/order/OrderDetail'),
        name: 'OrderDetail',
        meta: { title: '订单详情', icon: 'el-icon-view', noCache: true, roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN, ROLE_CUSTOMER], permissions: [PERMISSIONS.ORDER.VIEW] },
        hidden: true
      },
      {
        path: 'tracking/:id',
        component: () => import('@/views/order/OrderTracking'),
        name: 'OrderTracking',
        meta: { title: '订单轨迹', icon: 'el-icon-location', noCache: true, roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN, ROLE_CUSTOMER], permissions: [PERMISSIONS.ORDER.VIEW] },
        hidden: true
      }
    ]
  },
  {
    path: '/customer',
    component: Layout,
    redirect: '/customer/list',
    name: 'CustomerManagement',
    meta: { title: '客户管理', icon: 'el-icon-user', roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.VIEW] },
    children: [
      {
        path: 'list',
        component: () => import('@/views/customer/CustomerList'),
        name: 'CustomerList',
        meta: { title: '客户列表', icon: 'el-icon-user-solid', roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.VIEW] }
      },
      {
        path: 'add',
        component: () => import('@/views/customer/CustomerAdd'),
        name: 'CustomerAdd',
        meta: { title: '添加客户', icon: 'el-icon-plus', roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.CREATE] }
      },
      {
        path: 'edit/:id',
        component: () => import('@/views/customer/CustomerEdit'),
        name: 'CustomerEdit',
        meta: { title: '编辑客户', icon: 'el-icon-edit', noCache: true, roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.UPDATE] },
        hidden: true
      },
      {
        path: 'view/:id',
        component: () => import('@/views/customer/CustomerDetail'),
        name: 'CustomerView',
        meta: { title: '客户详情', icon: 'el-icon-view', noCache: true, roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.VIEW] },
        hidden: true
      }
    ]
  },
  {
    path: '/transport',
    component: Layout,
    redirect: '/transport/dispatch',
    name: 'TransportManagement',
    meta: { title: '运输管理', icon: 'el-icon-truck', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.TRANSPORT.DISPATCH] },
    children: [
      {
        path: 'dispatch',
        component: () => import('@/views/transport/Dispatch'),
        name: 'Dispatch',
        meta: { title: '调度管理', icon: 'el-icon-s-cooperation', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.TRANSPORT.DISPATCH] }
      },
      {
        path: 'tracking',
        component: () => import('@/views/transport/Tracking'),
        name: 'Tracking',
        meta: { title: '在途跟踪', icon: 'el-icon-location-information', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.TRANSPORT.TRACKING] }
      },
      {
        path: 'geofence',
        component: () => import('@/views/transport/Geofence'),
        name: 'Geofence',
        meta: { title: '地理围栏', icon: 'el-icon-map-location', roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.TRANSPORT.EXCEPTION_HANDLE] }
      }
    ]
  },
  {
    path: '/billing',
    component: Layout,
    redirect: '/billing/calculation',
    name: 'BillingManagement',
    meta: { title: '计费管理', icon: 'el-icon-money', roles: [ROLE_RECON_SETTLEMENT, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.BILLING.CALCULATION] },
    children: [
      {
        path: 'calculation',
        component: () => import('@/views/billing/Calculation'),
        name: 'Calculation',
        meta: { title: '费用计算', icon: 'el-icon-calculator', roles: [ROLE_RECON_SETTLEMENT, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.BILLING.CALCULATION] }
      },
      {
        path: 'reconciliation',
        component: () => import('@/views/billing/Reconciliation'),
        name: 'Reconciliation',
        meta: { title: '对账管理', icon: 'el-icon-document-checked', roles: [ROLE_RECON_SETTLEMENT, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.BILLING.RECONCILIATION] }
      },
      {
        path: 'payable',
        component: () => import('@/views/billing/PayableList'),
        name: 'PayableList',
        meta: { title: '应付账款', icon: 'el-icon-coin', roles: [ROLE_RECON_SETTLEMENT, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.BILLING.PAYABLE] }
      },
      {
        path: 'payable-approval',
        component: () => import('@/views/billing/PayableApprovalList'),
        name: 'PayableApprovalList',
        meta: { title: '付款审批', icon: 'el-icon-success', roles: [ROLE_RECON_SETTLEMENT, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.BILLING.PAYABLE_APPROVAL] }
      }
    ]
  },
  {
    path: '/report',
    component: Layout,
    redirect: '/report/performance',
    name: 'ReportManagement',
    meta: { title: '报表管理', icon: 'el-icon-pie-chart', roles: [ROLE_OPS_ANALYST, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.REPORT.VIEW] },
    children: [
      {
        path: 'performance',
        component: () => import('@/views/report/Performance'),
        name: 'Performance',
        meta: { title: '绩效报表', icon: 'el-icon-data-analysis', roles: [ROLE_OPS_ANALYST, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.REPORT.VIEW] }
      },
      {
        path: 'custom',
        component: () => import('@/views/report/Custom'),
        name: 'Custom',
        meta: { title: '自定义报表', icon: 'el-icon-s-data', roles: [ROLE_OPS_ANALYST, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.REPORT.VIEW] }
      }
    ]
  },
  // 运单管理
  {
    path: '/waybill',
    component: Layout,
    redirect: '/waybill/list',
    name: 'WaybillManagement',
    meta: { title: '运单管理', icon: 'el-icon-document', roles: [ROLE_FLEET_DISPATCHER, ROLE_RECON_SETTLEMENT, ROLE_OPS_ANALYST, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.WAYBILL.VIEW] },
    children: [
      {
        path: 'list',
        component: () => import('@/views/waybill/Index'),
        name: 'WaybillList',
        meta: { title: '运单管理', icon: 'el-icon-document', roles: [ROLE_FLEET_DISPATCHER, ROLE_RECON_SETTLEMENT, ROLE_OPS_ANALYST, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.WAYBILL.VIEW] }
      },
      {
        path: 'print/:id',
        component: () => import('@/views/waybill/Print'),
        name: 'WaybillPrint',
        meta: { title: '打印面单', icon: 'el-icon-printer', noCache: true, roles: [ROLE_FLEET_DISPATCHER, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.WAYBILL.PRINT] },
        hidden: true
      }
    ]
  },
  {
    path: '/partner',
    component: Layout,
    redirect: '/partner/list',
    name: 'PartnerManagement',
    meta: { title: '合作伙伴管理', icon: 'el-icon-s-cooperation', roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.VIEW] },
    children: [
      {
        path: 'list',
        component: () => import('@/views/partner/PartnerList'),
        name: 'PartnerList',
        meta: { title: '合作伙伴列表', icon: 'el-icon-user-solid', roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.VIEW] }
      },
      {
        path: 'add',
        component: () => import('@/views/partner/PartnerAdd'),
        name: 'PartnerAdd',
        meta: { title: '新增合作伙伴', icon: 'el-icon-plus', roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.CREATE] },
        hidden: true
      },
      {
        path: 'edit/:id',
        component: () => import('@/views/partner/PartnerEdit'),
        name: 'PartnerEdit',
        meta: { title: '编辑合作伙伴', icon: 'el-icon-edit', noCache: true, roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.UPDATE] },
        hidden: true
      },
      {
        path: 'view/:id',
        component: () => import('@/views/partner/PartnerView'),
        name: 'PartnerView',
        meta: { title: '合作伙伴详情', icon: 'el-icon-view', noCache: true, roles: [ROLE_CUSTOMER_PARTNER_OPS, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CUSTOMER.VIEW] },
        hidden: true
      }
    ]
  },
  {
    path: '/cargo',
    component: Layout,
    redirect: '/cargo/list',
    name: 'CargoManagement',
    meta: { title: '货物主数据管理', icon: 'el-icon-box', roles: [ROLE_MASTERDATA_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.PRICING.CARGO_TEMPLATE_MANAGE] },
    children: [
      {
        path: 'list',
        component: () => import('@/views/cargo/CargoList'),
        name: 'CargoList',
        meta: { title: '货物列表', icon: 'el-icon-goods', roles: [ROLE_MASTERDATA_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CARGO.VIEW] }
      },
      {
        path: 'category',
        component: () => import('@/views/cargo/CargoCategoryList'),
        name: 'CargoCategoryList',
        meta: { title: '货物分类维护', icon: 'el-icon-menu', roles: [ROLE_MASTERDATA_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.PRICING.CARGO_TEMPLATE_MANAGE] }
      },
      {
        path: 'add',
        component: () => import('@/views/cargo/CargoAdd'),
        name: 'CargoAdd',
        meta: { title: '新增货物', icon: 'el-icon-plus', roles: [ROLE_MASTERDATA_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CARGO.CREATE] },
        hidden: true
      },
      {
        path: 'edit/:id',
        component: () => import('@/views/cargo/CargoEdit'),
        name: 'CargoEdit',
        meta: { title: '编辑货物', icon: 'el-icon-edit', noCache: true, roles: [ROLE_MASTERDATA_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CARGO.UPDATE] },
        hidden: true
      },
      {
        path: 'view/:id',
        component: () => import('@/views/cargo/CargoView'),
        name: 'CargoView',
        meta: { title: '货物详情', icon: 'el-icon-view', noCache: true, roles: [ROLE_MASTERDATA_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.CARGO.VIEW] },
        hidden: true
      }
    ]
  },
  {
    path: '/system',
    component: Layout,
    redirect: '/system/user',
    name: 'SystemManagement',
    meta: { title: '系统管理', icon: 'el-icon-setting', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.USER] },
    children: [
      {
        path: 'user',
        component: () => import('@/views/system/UserManagement'),
        name: 'UserManagement',
        meta: { title: '用户管理', icon: 'el-icon-user', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.USER] }
      },
      {
        path: 'role',
        component: () => import('@/views/system/RoleManagement'),
        name: 'RoleManagement',
        meta: { title: '角色管理', icon: 'el-icon-s-check', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.ROLE] }
      },
      {
        path: 'permission',
        component: () => import('@/views/system/PermissionManagement'),
        name: 'PermissionManagement',
        meta: { title: '权限管理', icon: 'el-icon-key', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.PERMISSION] }
      },
      {
        path: 'log',
        component: () => import('@/views/febs/monitor/systemlog/Index'),
        name: 'SystemLog',
        meta: { title: '日志审计', icon: 'el-icon-document', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.LOG] }
      },
      {
        path: 'dict',
        component: () => import('@/views/pinda/base/dict/Index'),
        name: 'SystemDict',
        hidden: true,
        meta: { title: '字典维护', icon: 'el-icon-collection', roles: [ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.DICT] }
      }
    ]
  },
  {
    path: '/profile',
    component: Layout,
    redirect: '/profile/index',
    hidden: true,
    children: [
      {
        path: 'index',
        component: () => import('@/views/profile/index'),
        name: 'Profile',
        meta: { title: 'profile', icon: 'user', noCache: true }
      },
      {
        hidden: true,
        path: '/sms/manage/edit',
        component: () => import('@/views/pinda/sms/manage/Edit'),
        name: 'smsEdit',
        meta: {
          title: '发送短信', icon: '', noCache: true
        }
      }
    ]
  },
  {
    path: '/error',
    component: Layout,
    redirect: 'noRedirect',
    name: 'ErrorPages',
    meta: {
      title: 'errorPages',
      icon: '404'
    },
    hidden: true,
    children: [
      {
        path: '404',
        component: () => import('@/views/error-page/404'),
        name: 'Page404',
        meta: { title: 'page404', noCache: true }
      }
    ]
  },
  {
    path: '/myiframe',
    component: Layout,
    redirect: '/myiframe',
    hidden: true,
    children: [{
      path: ":routerPath",
      name: 'iframe',
      component: () => import('@/views/iframe/index'),
      props: true
    }]
  },
  // 权限管理模块路由
  {
    path: '/auth',
    component: Layout,
    redirect: '/auth/index',
    name: 'Auth',
    hidden: true,
    meta: { title: '权限管理', icon: 'el-icon-lock', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.PERMISSION] },
    children: [
      {
        path: 'index',
        component: () => import('@/views/pinda/auth/index'),
        name: 'AuthIndex',
        meta: { title: '权限概览', icon: 'el-icon-dashboard', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.PERMISSION] }
      },
      {
        path: 'role',
        component: () => import('@/views/pinda/auth/role/Index'),
        name: 'Role',
        meta: { title: '角色管理', icon: 'el-icon-s-check', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.ROLE] }
      },
      {
        path: 'permission',
        component: () => import('@/views/pinda/auth/permission/Index'),
        name: 'Permission',
        meta: { title: '权限管理', icon: 'el-icon-lock', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.PERMISSION] }
      },
      {
        path: 'user-role',
        component: () => import('@/views/pinda/auth/user-role/Index'),
        name: 'UserRole',
        meta: { title: '用户角色分配', icon: 'el-icon-connection', roles: [ROLE_IAM_ADMIN, ROLE_PLATFORM_SUPER_ADMIN], permissions: [PERMISSIONS.SYSTEM.USER] }
      }
    ]
  },
  // 添加通配符路由，处理未匹配的路径
  {
    path: '*',
    redirect: '/404',
    hidden: true
  }
]

const router = new Router({
  scrollBehavior: () => ({ y: 0 }),
  routes: constRoutes
})

const whiteList = ['/login']

// 修复的路由守卫 - 确保未登录用户被重定向到登录页
router.beforeEach((to, from, next) => {
  NProgress.start()
  
  console.log('[路由守卫] 当前路径:', to.path)
  console.log('[路由守卫] 来源路径:', from.path)
  
  // 白名单直接通过
  if (whiteList.indexOf(to.path) !== -1) {
    console.log('[路由守卫] 白名单路径，直接通过')
    next()
    return
  }
  
  // 检查是否已登录
  const token = db.get('TOKEN')
  console.log('[路由守卫] TOKEN检查:', token)
  
  if (!token || token === '{}' || token === 'null' || token === 'undefined') {
    console.log('[路由守卫] 未登录，重定向到登录页')
    // 未登录，跳转到登录页
    next('/login')
    return
  }
  
  console.log('[路由守卫] 已登录，允许访问')
  // 已登录，直接通过
  next()
})

router.afterEach((to, from) => {
  NProgress.done()
  trackPageView(to, from)
})

export default router
