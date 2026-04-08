import router, { constRoutes } from './router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import db from '@/utils/localstorage'
import store from '@/store'
import { canAccessRoute, filterRoutesByRole } from '@/utils/routeAccess'

NProgress.configure({ showSpinner: false })

const whiteList = ['/login']

router.beforeEach((to, from, next) => {
  NProgress.start()

  // 暂时注释掉数据清理逻辑，避免页面无法正常渲染
  // try {
  //   // 使用统一的认证数据清理方法
  //   clearAuthData()
    
  //   // 额外清理其他可能的数据
  //   db.clear()
    
  //   console.log('已清理所有认证和存储数据')
  // } catch (error) {
  //   console.warn('清理存储数据失败:', error)
  // }

  // 设置页面标题
  try {
    if (to.meta && to.meta.title) {
      document.title = `${to.meta.title} - TMS运输管理系统`
    } else {
      document.title = 'TMS运输管理系统'
    }
  } catch (error) {
    console.warn('设置页面标题失败:', error)
    document.title = 'TMS运输管理系统'
  }

  // 检查是否已登录
  const token = db.get('TOKEN', '')
  console.log('[权限检查] TOKEN:', token)
  
  if (whiteList.indexOf(to.path) !== -1) {
    // 白名单直接通过
    next()
  } else if (!token || token === '{}' || token === 'null' || token === 'undefined') {
    // 未登录，跳转到登录页
    console.log('[权限检查] 未登录，重定向到登录页')
    next('/login')
  } else {
    const permissions = store.state.account.permissions || []
    const currentRoleState = store.state.account.userRole
    const hasValidRole = typeof currentRoleState === 'string' && currentRoleState.trim().length > 0
    if (!hasValidRole || permissions.length === 0 || store.state.account.routes.length === 0) {
      store.dispatch('account/syncAccessByRole')
    }
    const currentRole = store.state.account.userRole
    const currentPermissions = store.state.account.permissions || []
    const routeAllowed = canAccessRoute(to, currentRole, currentPermissions)
    if (!routeAllowed) {
      next('/401')
      NProgress.done()
      return
    }
    try {
      const filteredRoutes = filterRoutesByRole(constRoutes, currentRole, currentPermissions)
      if (filteredRoutes.length !== store.state.account.routes.length) {
        store.commit('account/setRoutes', filteredRoutes)
      }
    } catch (e) {
      console.warn('过滤路由失败，使用原始路由:', e)
    }
    next()
  }
})

router.afterEach(() => {
  // 完成进度条
  NProgress.done()
})
