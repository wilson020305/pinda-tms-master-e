import axiosApi from './AxiosApi.js'

const apiList = {
  // 车辆管理
  vehiclePage: {
    method: 'GET',
    url: `/resource/vehicle/page`
  },
  vehicleSave: {
    method: 'POST',
    url: `/resource/vehicle`
  },
  vehicleUpdate: {
    method: 'PUT',
    url: `/resource/vehicle`
  },
  vehicleDelete: {
    method: 'DELETE',
    url: `/resource/vehicle`
  },
  // 司机管理
  driverPage: {
    method: 'GET',
    url: `/resource/driver/page`
  },
  driverSave: {
    method: 'POST',
    url: `/resource/driver`
  },
  driverUpdate: {
    method: 'PUT',
    url: `/resource/driver`
  },
  driverDelete: {
    method: 'DELETE',
    url: `/resource/driver`
  }
}

export default {
  // 车辆接口
  vehiclePage (data) {
    return axiosApi({
      ...apiList.vehiclePage,
      formData: true,
      data
    })
  },
  vehicleSave (data) {
    return axiosApi({
      ...apiList.vehicleSave,
      data
    })
  },
  vehicleUpdate (data) {
    return axiosApi({
      ...apiList.vehicleUpdate,
      data
    })
  },
  vehicleDelete (id) {
    return axiosApi({
      ...apiList.vehicleDelete,
      url: `/resource/vehicle/${id}`
    })
  },
  // 司机接口
  driverPage (data) {
    return axiosApi({
      ...apiList.driverPage,
      formData: true,
      data
    })
  },
  driverSave (data) {
    return axiosApi({
      ...apiList.driverSave,
      data
    })
  },
  driverUpdate (data) {
    return axiosApi({
      ...apiList.driverUpdate,
      data
    })
  },
  driverDelete (id) {
    return axiosApi({
      ...apiList.driverDelete,
      url: `/resource/driver/${id}`
    })
  }
}
