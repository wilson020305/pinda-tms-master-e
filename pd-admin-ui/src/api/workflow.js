import request from '@/utils/request'

// 工作流管理API

/**
 * 获取工作流列表
 * @param {Object} params 查询参数
 */
export function getWorkflowList(params) {
  return request({
    url: '/work-api/workflows/page',
    method: 'get',
    params
  })
}

/**
 * 获取工作流详情
 * @param {String} id 工作流ID
 */
export function getWorkflowDetail(id) {
  return request({
    url: `/work-api/workflows/${id}`,
    method: 'get'
  })
}

/**
 * 创建工作流
 * @param {Object} data 工作流数据
 */
export function createWorkflow(data) {
  return request({
    url: '/work-api/workflows',
    method: 'post',
    data
  })
}

/**
 * 更新工作流
 * @param {String} id 工作流ID
 * @param {Object} data 更新数据
 */
export function updateWorkflow(id, data) {
  return request({
    url: `/work-api/workflows/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除工作流
 * @param {String} id 工作流ID
 */
export function deleteWorkflow(id) {
  return request({
    url: `/work-api/workflows/${id}`,
    method: 'delete'
  })
}

/**
 * 启动工作流
 * @param {String} id 工作流ID
 * @param {Object} variables 启动参数
 */
export function startWorkflow(id, variables = {}) {
  return request({
    url: `/work-api/workflows/${id}/start`,
    method: 'post',
    data: variables
  })
}

/**
 * 停止工作流实例
 * @param {String} instanceId 工作流实例ID
 */
export function stopWorkflow(instanceId) {
  return request({
    url: `/work-api/workflows/${instanceId}/stop`,
    method: 'post'
  })
}

/**
 * 复制工作流
 * @param {String} id 工作流ID
 */
export function copyWorkflow(id) {
  return request({
    url: `/work-api/workflows/${id}/copy`,
    method: 'post'
  })
}

/**
 * 获取工作流执行历史
 * @param {String} id 工作流ID
 * @param {Object} params 查询参数
 */
export function getWorkflowHistory(id, params) {
  return request({
    url: `/work-api/workflows/${id}/history`,
    method: 'get',
    params
  })
}

/**
 * 获取工作流统计信息
 * @param {String} id 工作流ID
 */
export function getWorkflowStatistics(id) {
  return request({
    url: `/work-api/workflows/${id}/statistics`,
    method: 'get'
  })
}

/**
 * 验证工作流定义
 * @param {Object} definition 工作流定义
 */
export function validateWorkflowDefinition(definition) {
  return request({
    url: '/work-api/workflows/validate',
    method: 'post',
    data: { definition }
  })
}

/**
 * 导出工作流
 * @param {String} id 工作流ID
 */
export function exportWorkflow(id) {
  return request({
    url: `/work-api/workflows/${id}/export`,
    method: 'get',
    responseType: 'blob'
  })
}

/**
 * 导入工作流
 * @param {File} file 工作流文件
 */
export function importWorkflow(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request({
    url: '/work-api/workflows/import',
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 任务管理API

/**
 * 获取任务列表
 * @param {Object} params 查询参数
 */
export function getTaskList(params) {
  return request({
    url: '/work-api/tasks/page',
    method: 'get',
    params
  })
}

/**
 * 获取任务详情
 * @param {String} id 任务ID
 */
export function getTaskDetail(id) {
  return request({
    url: `/work-api/tasks/${id}`,
    method: 'get'
  })
}

/**
 * 分配任务
 * @param {String} id 任务ID
 * @param {Object} data 分配数据
 */
export function assignTask(id, data) {
  return request({
    url: `/work-api/tasks/${id}/assign`,
    method: 'put',
    data
  })
}

/**
 * 开始执行任务
 * @param {String} id 任务ID
 * @param {Object} data 执行数据
 */
export function startTask(id, data = {}) {
  return request({
    url: `/work-api/tasks/${id}/start`,
    method: 'put',
    data
  })
}

/**
 * 完成任务
 * @param {String} id 任务ID
 * @param {Object} data 完成数据
 */
export function completeTask(id, data) {
  return request({
    url: `/work-api/tasks/${id}/complete`,
    method: 'put',
    data
  })
}

/**
 * 更新任务进度
 * @param {String} id 任务ID
 * @param {Object} data 进度数据
 */
export function updateTaskProgress(id, data) {
  return request({
    url: `/work-api/tasks/${id}/progress`,
    method: 'put',
    data
  })
}

/**
 * 获取我的任务
 * @param {Object} params 查询参数
 */
export function getMyTasks(params) {
  return request({
    url: '/work-api/tasks/my',
    method: 'get',
    params
  })
}

/**
 * 获取任务执行日志
 * @param {String} id 任务ID
 */
export function getTaskLogs(id) {
  return request({
    url: `/work-api/tasks/${id}/logs`,
    method: 'get'
  })
}
