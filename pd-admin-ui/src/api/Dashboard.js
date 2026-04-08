import axiosApi from './AxiosApi.js'

const apiList = {
  getVisitList: `/status`,
  getDashboardData: `/anno/dashboard/data`
}

// 导出 getDashboardData 函数供组件使用
export const getDashboardData = (data) => {
  return axiosApi({
    method: 'GET',
    url: apiList.getDashboardData,
    data
  })
}

export default {
  getVisitList (data) {
    return axiosApi({
      method: 'GET',
      url: apiList.getVisitList,
      formData: true,
      data
    })
  },
  
  getDashboardData (data) {
    return axiosApi({
      method: 'GET',
      url: apiList.getDashboardData,
      data
    })
  }
}
