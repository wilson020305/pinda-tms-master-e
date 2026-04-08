import request from '@/utils/request'

// 字段映射：snake_case <-> camelCase（与后端文档对齐）
const snakeToCamelMap = {
  partner_name: 'partnerName',
  partner_code: 'partnerCode',
  partner_type: 'partnerType',
  cooperation_level: 'cooperationLevel',
  credit_rating: 'creditRating',
  service_area: 'serviceArea',
  contact_person: 'contactPerson',
  contact_phone: 'contactPhone',
  contact_email: 'contactEmail',
  contact_address: 'addressDetail',
  business_license: 'businessLicense',
  legal_person: 'legalPerson',
  business_scope: 'businessScope',
  remark: 'description',
  create_time: 'createTime',
  update_time: 'updateTime',
  last_active_time: 'lastActiveTime'
}

const camelToSnakeMap = Object.keys(snakeToCamelMap).reduce((acc, k) => {
  acc[snakeToCamelMap[k]] = k
  return acc
}, {})

function toCamel(obj = {}) {
  const out = {}
  Object.keys(obj || {}).forEach((k) => {
    const mapped = camelToSnakeMap[k]
    if (mapped) {
      // 已是camel，与snake映射则回填到snake键，避免覆盖原值
      out[mapped] = obj[k]
    }
    const backToSnake = Object.prototype.hasOwnProperty.call(snakeToCamelMap, k)
    if (backToSnake) {
      out[snakeToCamelMap[k]] = obj[k]
    } else if (!mapped) {
      out[k] = obj[k]
    }
  })
  return out
}

function toSnake(obj = {}) {
  const out = {}
  Object.keys(obj || {}).forEach((k) => {
    const mapped = camelToSnakeMap[k]
    if (mapped) {
      out[mapped] = obj[k]
    } else if (Object.prototype.hasOwnProperty.call(camelToSnakeMap, k)) {
      out[camelToSnakeMap[k]] = obj[k]
    } else {
      out[k] = obj[k]
    }
  })
  return out
}

// 统一规范后端可接受的 PartnerType
function normalizePartnerType(val) {
  if (!val) return val
  const s = String(val).trim()
  const upper = s.toUpperCase()
  const lower = s.toLowerCase()
  // 常见别名映射（可按需调整）
  const alias = {
    customer: 'CUSTOMER',
    driver: 'CARRIER',
    operator: 'CARRIER',
    supplier: 'SUPPLIER',
    // 兼容旧值
    carrier: 'CARRIER',
    warehouse: 'SUPPLIER',
    agent: 'SUPPLIER'
  }
  return alias[s] || alias[lower] || upper
}

function pickCreatePayload(obj = {}) {
  const allow = [
    'partnerName', 'partnerType', 'businessLicense',
    'contactPerson', 'contactPhone', 'contactEmail',
    'province', 'city', 'district', 'addressDetail',
    'businessScope', 'description'
  ]
  const out = {}
  allow.forEach(k => {
    const v = obj[k]
    if (v !== undefined && v !== null && v !== '') {
      out[k] = v
    }
  })
  return out
}

async function requestPreferDirect(config, fallbackUrl) {
  try {
    return await request(config)
  } catch (e) {
    const status = e?.response?.status
    if (status === 404 || status === 405) {
      return request({
        ...config,
        baseURL: '',
        url: fallbackUrl || config.url
      })
    }
    throw e
  }
}

// 合作伙伴管理API（容错处理：/partner/page 与 /partner/list 兼容；分页参数 page/current 兼容）
export const PartnerApi = {
  // 导出字段转换方法供页面使用
  __toSnake: toSnake,
  __toCamel: toCamel,

  // 获取合作伙伴列表
  async getPartnerList(params = {}) {
    // 同时携带 page 与 current，方便兼容不同后端实现
    const pagination = {
      page: params.page ?? params.current,
      size: params.size,
      current: params.current ?? params.page
    }
    const finalParams = { ...params, ...pagination }

    try {
      return await request({
        url: '/partner/page',
        method: 'get',
        params: finalParams
      })
    } catch (e) {
      const status = e?.response?.status
      if (status === 404 || status === 405) {
        return request({
          url: '/partner/list',
          method: 'get',
          params: finalParams
        })
      }
      throw e
    }
  },

  // 获取合作伙伴详情
  async getPartnerDetail(id) {
    const res = await requestPreferDirect(
      { url: `/partner/${id}`, method: 'get' },
      `/partner/${id}`
    )
    // 将 data 映射为前端使用的 snake_case，以降低页面改动
    if (res && res.data) {
      const mapped = toSnake(res.data)
      return { ...res, data: mapped }
    }
    return res
  },

  // 新增合作伙伴
  async createPartner(data) {
    // 页面是 snake_case，先映射到 camelCase
    const camel = toCamel(data)
    // 归一 partnerType 到后端可接受的枚举值
    if (camel.partnerType) {
      camel.partnerType = normalizePartnerType(camel.partnerType)
    }
    // 仅挑选后端 DTO 接受的字段
    const payload = pickCreatePayload(camel)
    return requestPreferDirect(
      { url: '/partner', method: 'post', data: payload },
      '/partner'
    )
  },

  // 更新合作伙伴
  updatePartner(id, data) {
    const camel = toCamel(data)
    if (camel.partnerType) {
      camel.partnerType = normalizePartnerType(camel.partnerType)
    }
    return requestPreferDirect(
      { url: `/partner/${id}`, method: 'put', data: camel },
      `/partner/${id}`
    )
  },

  // 删除合作伙伴
  deletePartner(id) {
    return requestPreferDirect(
      { url: `/partner/${id}`, method: 'delete' },
      `/partner/${id}`
    )
  },

  // 批量删除合作伙伴
  batchDeletePartner(ids) {
    return requestPreferDirect(
      { url: '/partner/batch', method: 'delete', data: { ids } },
      '/partner/batch'
    )
  },

  // 导出合作伙伴数据
  exportPartner(params) {
    return request({ url: '/partner/export', method: 'get', params, responseType: 'blob' })
  },

  // 获取合作伙伴服务列表
  getPartnerServices(partnerId) {
    return request({ url: `/partner/${partnerId}/services`, method: 'get' })
  },

  // 更新合作伙伴状态
  updatePartnerStatus(id, status) {
    return requestPreferDirect(
      { url: `/partner/${id}/status`, method: 'put', data: { status } },
      `/partner/${id}/status`
    )
  },

  // 获取合作伙伴类型列表
  getPartnerTypes() {
    return request({ url: '/partner/types', method: 'get' })
  },

  // 获取合作等级列表
  getCooperationLevels() {
    return request({ url: '/partner/cooperation-levels', method: 'get' })
  },

  // 获取信用评级列表
  getCreditRatings() {
    return request({ url: '/partner/credit-ratings', method: 'get' })
  }
}

export default PartnerApi
