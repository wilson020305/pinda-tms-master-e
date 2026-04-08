import axiosApi from './AxiosApi.js'

/**
 * TMS系统登录API
 * 适配后端微服务架构
 */
const apiList = {
  // 用户登录
  login: `/user/login`,
  // 获取用户信息
  getUserInfo: `/user/info`,
  // 获取用户列表
  getUserList: `/user/list`,
  // 根据用户名查询用户
  findByUsername: `/user/findByUsername`,
  // 获取用户服务状态
  getUserStatus: `/user/status`,
  // 退出登录
  logout: `/user/logout`
}

export default {
  /**
   * 用户登录
   */
  login(data) {
    return axiosApi({
      method: 'POST',
      url: apiList.login,
      data: {
        username: data.username,
        password: data.password
      }
    })
  },

  /**
   * 获取用户信息
   */
  getUserInfo(token) {
    return axiosApi({
      method: 'GET',
      url: apiList.getUserInfo,
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
  },

  /**
   * 获取用户列表
   */
  getUserList() {
    return axiosApi({
      method: 'GET',
      url: apiList.getUserList
    })
  },

  /**
   * 根据用户名查询用户
   */
  findByUsername(username) {
    return axiosApi({
      method: 'GET',
      url: apiList.findByUsername,
      params: { username }
    })
  },

  /**
   * 获取用户服务状态
   */
  getUserStatus() {
    return axiosApi({
      method: 'GET',
      url: apiList.getUserStatus
    })
  },

  /**
   * 退出登录
   */
  logout() {
    return axiosApi({
      method: 'POST',
      url: apiList.logout
    })
  },

  /**
   * 模拟获取路由菜单
   * 基于用户角色返回不同的菜单
   */
  getRouter(userRole = 'admin') {
    // 模拟路由数据
    const routerData = {
      admin: [
        {
          path: '/dashboard',
          name: 'Dashboard',
          component: 'dashboard/index',
          meta: { title: '仪表盘', icon: 'dashboard' }
        },
        {
          path: '/user',
          name: 'UserManagement',
          component: 'system/user/index',
          meta: { title: '用户管理', icon: 'user' }
        },
        {
          path: '/order',
          name: 'OrderManagement',
          component: 'order/index',
          meta: { title: '订单管理', icon: 'order' }
        },
        {
          path: '/transport',
          name: 'TransportManagement',
          component: 'transport/index',
          meta: { title: '运输管理', icon: 'truck' }
        }
      ],
      manager: [
        {
          path: '/dashboard',
          name: 'Dashboard',
          component: 'dashboard/index',
          meta: { title: '仪表盘', icon: 'dashboard' }
        },
        {
          path: '/order',
          name: 'OrderManagement',
          component: 'order/index',
          meta: { title: '订单管理', icon: 'order' }
        }
      ],
      driver: [
        {
          path: '/dashboard',
          name: 'Dashboard',
          component: 'dashboard/index',
          meta: { title: '仪表盘', icon: 'dashboard' }
        },
        {
          path: '/task',
          name: 'TaskManagement',
          component: 'transport/task',
          meta: { title: '我的任务', icon: 'task' }
        }
      ]
    }

    return Promise.resolve({
      data: {
        code: 200,
        data: routerData[userRole] || routerData.admin,
        message: '获取路由成功'
      }
    })
  }
}
