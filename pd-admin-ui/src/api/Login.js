import axiosApi from './AxiosApi.js'

const apiList = {
  getCaptcha: `/authority/anno/captcha`,
  login: `/authority/anno/login`,
  getRouter: `/authority/menu/router`,
  loginLog: function (account) {
    return `/authority/anno/loginLog/anno/login/${account}`
  }
}

export default {
  getCaptcha (randomId) {
    return axiosApi({
      method: 'GET',
      url: apiList.getCaptcha + `?key=${randomId}`,
      responseType: 'blob',
      headers: {
        'Content-Type': 'application/json;charset=utf-8'
      }
    })
  },
  login (data) {
    return axiosApi({
      method: 'POST',
      url: apiList.login,
      data
    })
  },
  getRouter (data) {
    return axiosApi({
      method: 'GET',
      url: apiList.getRouter,
      formData: true,
      data: data || {}
    })
  },
  loginLog (account, description) {
    return axiosApi({
      method: 'GET',
      url: apiList.loginLog(account),
      data: { description: description }
    })
  }
}
