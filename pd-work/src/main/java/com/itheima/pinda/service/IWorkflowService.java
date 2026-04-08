package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Workflow;

import java.util.List;
import java.util.Map;

/**
 * 工作流服务接口
 * 提供工作流管理的业务逻辑
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
public interface IWorkflowService extends IService<Workflow> {

    /**
     * 创建工作流
     * 
     * @param workflow 工作流信息
     * @return 是否创建成功
     */
    boolean createWorkflow(Workflow workflow);

    /**
     * 启动工作流
     * 
     * @param workflowId 工作流ID
     * @param variables 启动参数
     * @return 工作流实例ID
     */
    String startWorkflow(String workflowId, Map<String, Object> variables);

    /**
     * 停止工作流
     * 
     * @param instanceId 工作流实例ID
     * @param reason 停止原因
     * @return 是否停止成功
     */
    boolean stopWorkflow(String instanceId, String reason);

    /**
     * 暂停工作流
     * 
     * @param instanceId 工作流实例ID
     * @return 是否暂停成功
     */
    boolean pauseWorkflow(String instanceId);

    /**
     * 恢复工作流
     * 
     * @param instanceId 工作流实例ID
     * @return 是否恢复成功
     */
    boolean resumeWorkflow(String instanceId);

    /**
     * 获取工作流详情
     * 
     * @param workflowId 工作流ID
     * @return 工作流详情
     */
    Workflow getWorkflowDetail(String workflowId);

    /**
     * 分页查询工作流
     * 
     * @param page 分页参数
     * @param name 工作流名称
     * @param status 工作流状态
     * @return 分页结果
     */
    IPage<Workflow> getWorkflowsPage(Page<Workflow> page, String name, String status);

    /**
     * 根据类型获取工作流列表
     * 
     * @param type 工作流类型
     * @return 工作流列表
     */
    List<Workflow> getWorkflowsByType(String type);

    /**
     * 更新工作流状态
     * 
     * @param workflowId 工作流ID
     * @param status 新状态
     * @return 是否更新成功
     */
    boolean updateWorkflowStatus(String workflowId, String status);

    /**
     * 删除工作流
     * 
     * @param workflowId 工作流ID
     * @return 是否删除成功
     */
    boolean deleteWorkflow(String workflowId);

    /**
     * 复制工作流
     * 
     * @param sourceWorkflowId 源工作流ID
     * @param newName 新工作流名称
     * @return 新工作流ID
     */
    String copyWorkflow(String sourceWorkflowId, String newName);

    /**
     * 验证工作流定义
     * 
     * @param workflow 工作流定义
     * @return 验证结果
     */
    Map<String, Object> validateWorkflow(Workflow workflow);

    /**
     * 获取工作流执行历史
     * 
     * @param workflowId 工作流ID
     * @return 执行历史列表
     */
    List<Map<String, Object>> getWorkflowHistory(String workflowId);

    /**
     * 获取工作流统计信息
     * 
     * @return 统计信息
     */
    Map<String, Object> getWorkflowStatistics();

    /**
     * 导出工作流定义
     * 
     * @param workflowId 工作流ID
     * @return 工作流定义JSON
     */
    String exportWorkflow(String workflowId);

    /**
     * 导入工作流定义
     * 
     * @param workflowJson 工作流定义JSON
     * @return 导入的工作流ID
     */
    String importWorkflow(String workflowJson);

    /**
     * 获取可用的工作流模板
     * 
     * @return 模板列表
     */
    List<Map<String, Object>> getWorkflowTemplates();

    /**
     * 根据模板创建工作流
     *
     * @param templateId 模板ID
     * @param name 工作流名称
     * @param description 工作流描述
     * @return 新工作流ID
     */
    String createWorkflowFromTemplate(String templateId, String name, String description);

    /**
     * 获取工作流实例状态
     *
     * @param instanceId 工作流实例ID
     * @return 实例状态信息
     */
    Map<String, Object> getWorkflowInstanceStatus(String instanceId);

    /**
     * 获取活跃的工作流实例列表
     *
     * @return 活跃实例列表
     */
    List<Map<String, Object>> getActiveWorkflowInstances();
}
