import { hasPermission, hasNoPermission, hasAnyPermission, hasRole, hasAnyRole, hasNoRole, hasAction } from '@/utils/permissionDirect'

const install = function(Vue) {
  Vue.use(hasPermission)
  Vue.use(hasNoPermission)
  Vue.use(hasAnyPermission)
  Vue.use(hasRole)
  Vue.use(hasAnyRole)
  Vue.use(hasNoRole)
  Vue.use(hasAction)
}

if (window.Vue) {
  window['hasPermission'] = hasPermission
  window['hasNoPermission'] = hasNoPermission
  window['hasAnyPermission'] = hasAnyPermission
  window['hasRole'] = hasRole
  window['hasAnyRole'] = hasAnyRole
  window['hasNoRole'] = hasNoRole
  window['hasAction'] = hasAction
  Vue.use(install); // eslint-disable-line
}

export default install
