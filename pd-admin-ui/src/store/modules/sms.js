import smsNotificationService from '@/utils/SmsNotificationService'

/**
 * 短信通知状态管理模块
 * 管理短信相关的状态、操作和异步操作
 */
const state = {
  // 短信统计数据
  statistics: {
    totalSent: 0,
    successCount: 0,
    failCount: 0,
    templateCount: 0
  },
  
  // 短信发送记录
  smsRecords: [],
  recordsTotal: 0,
  recordsLoading: false,
  
  // 短信模板列表
  smsTemplates: [],
  templatesLoading: false,
  
  // 短信配置信息
  smsConfig: {
    provider: 'aliyun',
    accessKeyId: '',
    accessKeySecret: '',
    signName: '',
    endpoint: ''
  },
  configLoading: false,
  
  // 业务类型映射
  businessTypes: {},
  
  // 短信状态映射
  smsStatus: {},
  
  // 操作日志
  operationLogs: []
}

const mutations = {
  /**
   * 设置统计数据
   */
  SET_STATISTICS(state, statistics) {
    state.statistics = { ...statistics }
  },
  
  /**
   * 设置短信记录
   */
  SET_SMS_RECORDS(state, { records, total }) {
    state.smsRecords = records
    state.recordsTotal = total
  },
  
  /**
   * 设置记录加载状态
   */
  SET_RECORDS_LOADING(state, loading) {
    state.recordsLoading = loading
  },
  
  /**
   * 设置短信模板
   */
  SET_SMS_TEMPLATES(state, templates) {
    state.smsTemplates = templates
  },
  
  /**
   * 设置模板加载状态
   */
  SET_TEMPLATES_LOADING(state, loading) {
    state.templatesLoading = loading
  },
  
  /**
   * 设置短信配置
   */
  SET_SMS_CONFIG(state, config) {
    state.smsConfig = { ...config }
  },
  
  /**
   * 设置配置加载状态
   */
  SET_CONFIG_LOADING(state, loading) {
    state.configLoading = loading
  },
  
  /**
   * 设置业务类型映射
   */
  SET_BUSINESS_TYPES(state, types) {
    state.businessTypes = { ...types }
  },
  
  /**
   * 设置短信状态映射
   */
  SET_SMS_STATUS(state, status) {
    state.smsStatus = { ...status }
  },
  
  /**
   * 添加操作日志
   */
  ADD_OPERATION_LOG(state, log) {
    state.operationLogs.unshift(log)
    // 只保留最近100条日志
    if (state.operationLogs.length > 100) {
      state.operationLogs = state.operationLogs.slice(0, 100)
    }
  },
  
  /**
   * 清空操作日志
   */
  CLEAR_OPERATION_LOGS(state) {
    state.operationLogs = []
  }
}

const actions = {
  /**
   * 获取短信统计信息
   */
  async getSmsStatistics({ commit }, params = {}) {
    try {
      const result = await smsNotificationService.getSmsStatistics(params)
      if (result.success) {
        commit('SET_STATISTICS', result.statistics)
        return { success: true, data: result.statistics }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('获取短信统计失败:', error)
      return { success: false, message: '获取短信统计失败', error }
    }
  },
  
  /**
   * 获取短信发送记录
   */
  async getSmsRecords({ commit }, params = {}) {
    commit('SET_RECORDS_LOADING', true)
    try {
      const result = await smsNotificationService.getSmsRecords(params)
      if (result.success) {
        commit('SET_SMS_RECORDS', {
          records: result.records,
          total: result.total
        })
        return { success: true, data: result.data }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('获取短信记录失败:', error)
      return { success: false, message: '获取短信记录失败', error }
    } finally {
      commit('SET_RECORDS_LOADING', false)
    }
  },
  
  /**
   * 获取短信模板列表
   */
  async getSmsTemplates({ commit }, params = {}) {
    commit('SET_TEMPLATES_LOADING', true)
    try {
      const result = await smsNotificationService.getSmsTemplates(params)
      if (result.success) {
        commit('SET_SMS_TEMPLATES', result.templates)
        return { success: true, data: result.templates }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('获取短信模板失败:', error)
      return { success: false, message: '获取短信模板失败', error }
    } finally {
      commit('SET_TEMPLATES_LOADING', false)
    }
  },
  
  /**
   * 创建短信模板
   */
  async createSmsTemplate({ commit }, templateData) {
    try {
      const result = await smsNotificationService.createSmsTemplate(templateData)
      if (result.success) {
        // 记录操作日志
        commit('ADD_OPERATION_LOG', {
          type: 'CREATE_TEMPLATE',
          data: templateData,
          result: result.data,
          timestamp: new Date().toISOString()
        })
        return { success: true, data: result.data }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('创建短信模板失败:', error)
      return { success: false, message: '创建短信模板失败', error }
    }
  },
  
  /**
   * 更新短信模板
   */
  async updateSmsTemplate({ commit }, { templateId, templateData }) {
    try {
      const result = await smsNotificationService.updateSmsTemplate(templateId, templateData)
      if (result.success) {
        // 记录操作日志
        commit('ADD_OPERATION_LOG', {
          type: 'UPDATE_TEMPLATE',
          data: { templateId, ...templateData },
          result: result.data,
          timestamp: new Date().toISOString()
        })
        return { success: true, data: result.data }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('更新短信模板失败:', error)
      return { success: false, message: '更新短信模板失败', error }
    }
  },
  
  /**
   * 删除短信模板
   */
  async deleteSmsTemplate({ commit }, templateId) {
    try {
      const result = await smsNotificationService.deleteSmsTemplate(templateId)
      if (result.success) {
        // 记录操作日志
        commit('ADD_OPERATION_LOG', {
          type: 'DELETE_TEMPLATE',
          data: { templateId },
          result: result.data,
          timestamp: new Date().toISOString()
        })
        return { success: true, data: result.data }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('删除短信模板失败:', error)
      return { success: false, message: '删除短信模板失败', error }
    }
  },
  
  /**
   * 获取短信配置
   */
  async getSmsConfig({ commit }) {
    commit('SET_CONFIG_LOADING', true)
    try {
      const result = await smsNotificationService.getSmsConfig()
      if (result.success) {
        commit('SET_SMS_CONFIG', result.config)
        return { success: true, data: result.config }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('获取短信配置失败:', error)
      return { success: false, message: '获取短信配置失败', error }
    } finally {
      commit('SET_CONFIG_LOADING', false)
    }
  },
  
  /**
   * 更新短信配置
   */
  async updateSmsConfig({ commit }, configData) {
    try {
      const result = await smsNotificationService.updateSmsConfig(configData)
      if (result.success) {
        commit('SET_SMS_CONFIG', configData)
        // 记录操作日志
        commit('ADD_OPERATION_LOG', {
          type: 'UPDATE_CONFIG',
          data: configData,
          result: result.data,
          timestamp: new Date().toISOString()
        })
        return { success: true, data: result.data }
      } else {
        return { success: false, message: result.message }
      }
    } catch (error) {
      console.error('更新短信配置失败:', error)
      return { success: false, message: '更新短信配置失败', error }
    }
  },
  
  /**
   * 测试短信配置
   */
  async testSmsConfig({ commit }, phone) {
    try {
      const result = await smsNotificationService.testSmsConfig(phone)
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'TEST_CONFIG',
        data: { phone },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      return result
    } catch (error) {
      console.error('测试短信配置失败:', error)
      return { success: false, message: '测试短信配置失败', error }
    }
  },
  
  /**
   * 发送单条短信
   */
  async sendSingleSms({ commit }, { phone, templateCode, params, businessType, remark }) {
    try {
      const result = await smsNotificationService.sendSingleSms(
        phone,
        templateCode,
        params,
        businessType,
        remark
      )
      
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'SEND_SMS',
        data: { phone, templateCode, params, businessType, remark },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      
      return result
    } catch (error) {
      console.error('发送短信失败:', error)
      return { success: false, message: '发送短信失败', error }
    }
  },
  
  /**
   * 批量发送短信
   */
  async sendBatchSms({ commit }, { phones, templateCode, params, businessType, remark }) {
    try {
      const result = await smsNotificationService.sendBatchSms(
        phones,
        templateCode,
        params,
        businessType,
        remark
      )
      
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'BATCH_SEND_SMS',
        data: { phones, templateCode, params, businessType, remark },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      
      return result
    } catch (error) {
      console.error('批量发送短信失败:', error)
      return { success: false, message: '批量发送短信失败', error }
    }
  },
  
  /**
   * 发送角色分配通知
   */
  async sendRoleAssignmentNotification({ commit }, { phone, userName, roleNames }) {
    try {
      const result = await smsNotificationService.sendRoleAssignmentNotification(
        phone,
        userName,
        roleNames
      )
      
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'ROLE_ASSIGNMENT_NOTIFICATION',
        data: { phone, userName, roleNames },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      
      return result
    } catch (error) {
      console.error('发送角色分配通知失败:', error)
      return { success: false, message: '发送角色分配通知失败', error }
    }
  },
  
  /**
   * 发送权限变更通知
   */
  async sendPermissionChangeNotification({ commit }, { phone, userName, permissionName, operation }) {
    try {
      const result = await smsNotificationService.sendPermissionChangeNotification(
        phone,
        userName,
        permissionName,
        operation
      )
      
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'PERMISSION_CHANGE_NOTIFICATION',
        data: { phone, userName, permissionName, operation },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      
      return result
    } catch (error) {
      console.error('发送权限变更通知失败:', error)
      return { success: false, message: '发送权限变更通知失败', error }
    }
  },
  
  /**
   * 发送密码重置通知
   */
  async sendPasswordResetNotification({ commit }, { phone, userName, resetCode }) {
    try {
      const result = await smsNotificationService.sendPasswordResetNotification(
        phone,
        userName,
        resetCode
      )
      
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'PASSWORD_RESET_NOTIFICATION',
        data: { phone, userName, resetCode },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      
      return result
    } catch (error) {
      console.error('发送密码重置通知失败:', error)
      return { success: false, message: '发送密码重置通知失败', error }
    }
  },
  
  /**
   * 发送账户锁定通知
   */
  async sendAccountLockNotification({ commit }, { phone, userName, lockReason }) {
    try {
      const result = await smsNotificationService.sendAccountLockNotification(
        phone,
        userName,
        lockReason
      )
      
      // 记录操作日志
      commit('ADD_OPERATION_LOG', {
        type: 'ACCOUNT_LOCK_NOTIFICATION',
        data: { phone, userName, lockReason },
        result: result.data,
        timestamp: new Date().toISOString()
      })
      
      return result
    } catch (error) {
      console.error('发送账户锁定通知失败:', error)
      return { success: false, message: '发送账户锁定通知失败', error }
    }
  },
  
  /**
   * 初始化短信服务
   */
  async initSmsService({ commit, dispatch }) {
    try {
      // 获取业务类型和状态映射
      const businessTypes = smsNotificationService.businessTypes
      const smsStatus = smsNotificationService.smsStatus
      
      commit('SET_BUSINESS_TYPES', businessTypes)
      commit('SET_SMS_STATUS', smsStatus)
      
      // 获取统计数据
      await dispatch('getSmsStatistics')
      
      // 获取配置信息
      await dispatch('getSmsConfig')
      
      return { success: true }
    } catch (error) {
      console.error('初始化短信服务失败:', error)
      return { success: false, message: '初始化短信服务失败', error }
    }
  },
  
  /**
   * 清空操作日志
   */
  clearOperationLogs({ commit }) {
    commit('CLEAR_OPERATION_LOGS')
  }
}

const getters = {
  /**
   * 获取统计数据
   */
  statistics: state => state.statistics,
  
  /**
   * 获取短信记录
   */
  smsRecords: state => state.smsRecords,
  
  /**
   * 获取记录总数
   */
  recordsTotal: state => state.recordsTotal,
  
  /**
   * 获取记录加载状态
   */
  recordsLoading: state => state.recordsLoading,
  
  /**
   * 获取短信模板
   */
  smsTemplates: state => state.smsTemplates,
  
  /**
   * 获取模板加载状态
   */
  templatesLoading: state => state.templatesLoading,
  
  /**
   * 获取短信配置
   */
  smsConfig: state => state.smsConfig,
  
  /**
   * 获取配置加载状态
   */
  configLoading: state => state.configLoading,
  
  /**
   * 获取业务类型映射
   */
  businessTypes: state => state.businessTypes,
  
  /**
   * 获取短信状态映射
   */
  smsStatus: state => state.smsStatus,
  
  /**
   * 获取操作日志
   */
  operationLogs: state => state.operationLogs,
  
  /**
   * 获取最近的操作日志
   */
  recentOperationLogs: state => state.operationLogs.slice(0, 10),
  
  /**
   * 根据类型获取操作日志
   */
  getOperationLogsByType: (state) => (type) => {
    return state.operationLogs.filter(log => log.type === type)
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions,
  getters
}
