import request from '@/utils/request'

// 货物主数据管理API - 严格匹配后端CargoApi.java
export const CargoApi = {
  
  // ==================== 货物主数据管理 ====================
  
  // 分页查询货物信息
  // 后端: @GetMapping("/page")
  getCargoList(params) {
    return request({
      url: '/cargo/page',
      method: 'get',
      params
    })
  },

  // 根据ID查询货物信息
  // 后端: @GetMapping("/{id}")
  getCargoDetail(id) {
    return request({
      url: `/cargo/${id}`,
      method: 'get'
    })
  },

  // 测试JSON发送
  testCargo(data) {
    return request({
      url: '/cargo/test',
      method: 'post',
      data
    })
  },

  // 新增货物信息
  // 后端: @PostMapping
  createCargo(data) {
    return request({
      url: '/cargo',
      method: 'post',
      data
    })
  },

  // 更新货物信息
  // 后端: @PutMapping("/{id}")
  updateCargo(id, data) {
    return request({
      url: `/cargo/${id}`,
      method: 'put',
      data
    })
  },

  // 更新货物状态
  // 后端: @PutMapping("/{id}/status")
  updateCargoStatus(id, status) {
    return request({
      url: `/cargo/${id}/status`,
      method: 'put',
      params: { status }
    })
  },

  // 删除货物信息
  // 后端: @DeleteMapping("/{id}")
  deleteCargo(id) {
    return request({
      url: `/cargo/${id}`,
      method: 'delete'
    })
  },

  // ==================== 货物查询接口 ====================
  
  // 根据客户ID查询货物
  // 后端: @GetMapping("/customer/{customerId}")
  getCargoByCustomerId(customerId) {
    return request({
      url: `/cargo/customer/${customerId}`,
      method: 'get'
    })
  },

  // 根据分类查询货物
  // 后端: @GetMapping("/category/{category}")
  getCargoByCategory(category) {
    return request({
      url: `/cargo/category/${category}`,
      method: 'get'
    })
  },

  // 根据条形码查询货物
  // 后端: @GetMapping("/barcode/{barcode}")
  getCargoByBarcode(barcode) {
    return request({
      url: `/cargo/barcode/${barcode}`,
      method: 'get'
    })
  },

  // 根据二维码查询货物
  // 后端: @GetMapping("/qrcode/{qrCode}")
  getCargoByQrCode(qrCode) {
    return request({
      url: `/cargo/qrcode/${qrCode}`,
      method: 'get'
    })
  },

  // ==================== 货物工具接口 ====================
  
  // 生成货物编码
  // 后端: @GetMapping("/generate/code")
  generateCargoCode() {
    return request({
      url: '/cargo/generate/code',
      method: 'get'
    })
  },

  // 生成条形码
  // 后端: @GetMapping("/generate/barcode")
  generateBarcode() {
    return request({
      url: '/cargo/generate/barcode',
      method: 'get'
    })
  },

  // 生成二维码
  // 后端: @GetMapping("/generate/qrcode")
  generateQrCode(content) {
    return request({
      url: '/cargo/generate/qrcode',
      method: 'get',
      params: { content }
    })
  },

  // 计算货物体积
  // 后端: @GetMapping("/calculate/volume")
  calculateVolume(length, width, height) {
    return request({
      url: '/cargo/calculate/volume',
      method: 'get',
      params: { length, width, height }
    })
  },

  // 计算保价费用
  // 后端: @GetMapping("/calculate/insurance")
  calculateInsuranceFee(insuredValue, insuranceRate) {
    return request({
      url: '/cargo/calculate/insurance',
      method: 'get',
      params: { insuredValue, insuranceRate }
    })
  },

  // ==================== 扩展接口（前端常用功能） ====================
  
  // 批量删除货物
  batchDeleteCargo(ids) {
    return request({
      url: '/cargo/batch',
      method: 'delete',
      data: { ids }
    })
  },

  // 导出货物数据
  exportCargo(params) {
    return request({
      url: '/cargo/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // 导入货物数据
  importCargo(file) {
    const formData = new FormData()
    formData.append('file', file)
    return request({
      url: '/cargo/import',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // ==================== 货物分类相关 ====================
  
  // 获取分类树（可能需要单独的分类API）
  getCategoryTree() {
    return request({
      url: '/cargo/category/tree',
      method: 'get'
    })
  },

  // 获取货物分类列表
  getCategoryList(params) {
    return request({
      url: '/cargo/category/page',
      method: 'get',
      params
    })
  },

  // 获取危险品分类
  getDangerousCategories() {
    return request({
      url: '/cargo/category/dangerous',
      method: 'get'
    })
  },

  // 新增货物分类
  createCategory(data) {
    return request({
      url: '/cargo/category',
      method: 'post',
      data
    })
  },

  // 更新货物分类
  updateCategory(id, data) {
    return request({
      url: `/cargo/category/${id}`,
      method: 'put',
      data
    })
  },

  // 删除货物分类
  deleteCategory(id) {
    return request({
      url: `/cargo/category/${id}`,
      method: 'delete'
    })
  },

  // ==================== 其他实用接口 ====================
  
  // 获取货物统计信息
  getCargoStatistics(params) {
    return request({
      url: '/cargo/statistics',
      method: 'get',
      params
    })
  },

  // 获取货物单位列表
  getCargoUnits() {
    return request({
      url: '/cargo/units',
      method: 'get'
    })
  },

  // 获取危险等级列表
  getDangerLevels() {
    return request({
      url: '/cargo/danger-levels',
      method: 'get'
    })
  },

  // 验证货物编码唯一性
  validateCargoCode(code, excludeId) {
    return request({
      url: '/cargo/validate-code',
      method: 'get',
      params: { code, excludeId }
    })
  },

  // 验证条形码唯一性
  validateBarcode(barcode, excludeId) {
    return request({
      url: '/cargo/validate-barcode',
      method: 'get',
      params: { barcode, excludeId }
    })
  }
}

export default CargoApi
