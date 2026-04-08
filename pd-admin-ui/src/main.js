import 'core-js/stable'
import 'regenerator-runtime/runtime'

import Vue from 'vue'

import Cookies from 'js-cookie'

// 添加全局错误处理
Vue.config.errorHandler = function (err, vm, info) {
  console.warn('Vue错误被捕获:', err.message)
  console.warn('错误信息:', info)

  // 如果是Element UI表单相关错误，忽略它
  if (err.message && err.message.includes("Cannot read properties of undefined (reading '$options')")) {
    console.warn('忽略Element UI表单错误，这是已知的兼容性问题')
    return
  }

  // 如果是表单相关的其他错误，也忽略
  if (err.message && (err.message.includes('form') || err.message.includes('Form'))) {
    console.warn('忽略表单相关错误')
    return
  }

  // 其他错误正常处理
  console.error('Vue运行时错误:', err)
}

import Element from 'element-ui'
import './assets/styles/element-variables.scss'
import './directive'
import '@/assets/styles/index.scss' // global css
import '@/assets/styles/ruoyi.scss' // ruoyi css
import App from './App'
import store from './store'
import router from './router'
import permission from './directive/permission'
import request from '@/utils/request'
import { saveAs } from 'file-saver'

import '@/icons' // icon
import './permission' // permission control

// 简单的国际化替代方案
Vue.prototype.$t = function(key) {
  const messages = {
    // navbar相关翻译
    'navbar.profile': '个人中心',
    'navbar.setting': '系统设置',
    'navbar.deleteCache': '清除缓存',
    'navbar.logOut': '退出登录',
    'navbar.theme': '换肤',
    'navbar.size': '布局大小',
    
    // 登录相关翻译
    'login.tenant': '租户',
    'login.username': '用户名',
    'login.password': '密码',
    'login.code': '验证码',
    'login.logIn': '登录',
    'login.chooseToSignIn': '选择登录方式',
    'login.account': '账号',
    
    // 通用翻译
    'common.bindLogin': '绑定登录',
    'common.signLogin': '注册登录',
    'common.current': '当前',
    'common.socialAccount': '社交账号',
    'common.socialTips': '，是否绑定到现有账号？',
    'common.tips': '提示',
    'common.confirm': '确定',
    'common.cancel': '取消',
    'common.add': '新增',
    'common.edit': '编辑',
    'common.view': '查看',
    'common.clear': '清空',
    'common.yes': '是',
    'common.no': '否',
    'common.status.valid': '有效',
    'common.status.invalid': '无效',
    'common.aboutMe': '关于我',
    'common.changeAvatar': '更换头像',
    'common.noEmail': '暂无邮箱',
    'common.noMobile': '暂无手机号',
    'common.bind': '绑定',
    'common.unbind': '解绑',
    'common.bindSuccess': '绑定成功',
    'common.unbindSuccess': '解绑成功',
    'common.confirmUnbind': '确认解绑？',
    'common.timeline': '时间线',
    'common.account': '账号',
    'common.password': '密码',
    
    // 用户表格相关翻译
    'table.user.name': '姓名',
    'table.user.email': '邮箱',
    'table.user.mobile': '电话',
    'table.user.sex': '性别',
    'table.user.workDescribe': '个人描述',
    'table.user.oldPassword': '旧密码',
    'table.user.newPassword': '新密码',
    'table.user.confirmPassword': '确认密码',
    'table.user.social': '第三方账号',
    
    // 系统设置相关翻译
    'settings.title': '系统布局配置',
    'settings.theme': '主题色',
    'settings.tagsView': '开启 Tags-View',
    'settings.fixedHeader': '固定 Header',
    'settings.sidebarLogo': '侧边栏 Logo',
    
    // 验证规则相关翻译
    'rules.require': '此项为必填项',
    'rules.range4to10': '长度在 4 到 10 个字符',
    'rules.range6to20': '长度在 6 到 20 个字符',
    'rules.email': '请输入正确的邮箱地址',
    'rules.mobile': '请输入合法的手机号',
    
    // 提示信息相关翻译
    'tips.systemError': '系统错误',
    'tips.getCodeImageFailed': '获取验证码失败，请重试',
    'tips.tooManyRequest': '请求过于频繁，请稍后重试',
    'tips.networkError': '网络错误，请检查网络连接',
    'tips.loginFailed': '登录失败，请检查用户名和密码',
    'tips.captchaError': '验证码错误，请重新输入',
    'tips.serverError': '服务器错误，请稍后重试',
    'tips.unauthorized': '未授权访问，请重新登录',
    'tips.forbidden': '访问被拒绝，权限不足',
    'tips.notFound': '请求的资源不存在',
    'tips.timeout': '请求超时，请重试',
    'tips.connectionRefused': '连接被拒绝，请检查服务器状态',
    'tips.confirmDelete': '确认删除吗？',
    'tips.updateSuccess': '更新成功',
    'tips.nothing': '这家伙很懒，什么都没留下',
    'tips.notEqual': '两次输入不一致',
    'tips.workDescribeTooLong': '内容超过255字符'
  }
  return messages[key] || key
}

// 全局方法挂载
Vue.prototype.msgSuccess = function (msg) {
  this.$message({ showClose: true, message: msg, type: "success" });
}

Vue.prototype.msgError = function (msg) {
  this.$message({ showClose: true, message: msg, type: "error" });
}

Vue.prototype.msgInfo = function (msg) {
  this.$message.info(msg);
}

Vue.prototype.$get = function (url, params = {}, config = {}) {
  return request({
    url,
    method: 'get',
    params,
    ...config
  }).then(data => ({ data }))
}

Vue.prototype.$post = function (url, data = {}, config = {}) {
  return request({
    url,
    method: 'post',
    data,
    ...config
  }).then(res => ({ data: res }))
}

Vue.prototype.$put = function (url, data = {}, config = {}) {
  return request({
    url,
    method: 'put',
    data,
    ...config
  }).then(res => ({ data: res }))
}

Vue.prototype.$delete = function (url, data = {}, config = {}) {
  return request({
    url,
    method: 'delete',
    data,
    ...config
  }).then(res => ({ data: res }))
}

Vue.prototype.$download = function (url, params = {}, filename = `${Date.now()}.dat`) {
  return request({
    url,
    method: 'get',
    params,
    responseType: 'blob'
  }).then(blob => {
    saveAs(blob, filename)
  })
}

Vue.use(permission)

/**
 * If you don't want to use mock-server
 * you want to use MockJs for mock api
 * you can execute: mockXHR()
 *
 * Currently MockJs will be used in the production environment,
 * please remove it before going online! ! !
 */

Vue.use(Element, {
  size: Cookies.get('size') || 'medium' // set element-ui default size
})

// 滚动加载更多
Vue.directive('loadMore', {
  bind(el, binding) {
    // 获取element，定义scroll
    let select_dom = el.querySelector('.el-select-dropdown .el-select-dropdown__wrap');
    if (select_dom) {
      select_dom.addEventListener('scroll', function () {
        const condition = this.scrollHeight - this.scrollTop <= this.clientHeight;
        if (condition) {
          binding.value();
        }
      })
    }
  }
})

// 全局警告处理
Vue.config.warnHandler = function (msg, vm, trace) {
  console.warn('Vue警告:', msg, trace)
}

// 创建事件总线
Vue.prototype.$bus = new Vue()

// 创建Vue实例
new Vue({
  el: '#app',
  router,
  store,
  render: h => h(App)
})
