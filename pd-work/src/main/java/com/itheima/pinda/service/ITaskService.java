package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Task;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 任务服务接口
 * 提供任务管理的业务逻辑
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
public interface ITaskService extends IService<Task> {

    /**
     * 创建任务
     * 
     * @param task 任务信息
     * @return 是否创建成功
     */
    boolean createTask(Task task);

    /**
     * 分配任务
     * 
     * @param taskId 任务ID
     * @param assigneeId 分配人ID
     * @param assigneeName 分配人姓名
     * @return 是否分配成功
     */
    boolean assignTask(String taskId, String assigneeId, String assigneeName);

    /**
     * 开始执行任务
     * 
     * @param taskId 任务ID
     * @param executorId 执行人ID
     * @param executorName 执行人姓名
     * @return 是否开始成功
     */
    boolean startTask(String taskId, String executorId, String executorName);

    /**
     * 完成任务
     * 
     * @param taskId 任务ID
     * @param outputResult 输出结果
     * @return 是否完成成功
     */
    boolean completeTask(String taskId, String outputResult);

    /**
     * 任务失败
     * 
     * @param taskId 任务ID
     * @param errorMessage 错误信息
     * @return 是否处理成功
     */
    boolean failTask(String taskId, String errorMessage);

    /**
     * 取消任务
     * 
     * @param taskId 任务ID
     * @param reason 取消原因
     * @return 是否取消成功
     */
    boolean cancelTask(String taskId, String reason);

    /**
     * 暂停任务
     * 
     * @param taskId 任务ID
     * @return 是否暂停成功
     */
    boolean pauseTask(String taskId);

    /**
     * 恢复任务
     * 
     * @param taskId 任务ID
     * @return 是否恢复成功
     */
    boolean resumeTask(String taskId);

    /**
     * 重试任务
     * 
     * @param taskId 任务ID
     * @return 是否重试成功
     */
    boolean retryTask(String taskId);

    /**
     * 获取任务详情
     * 
     * @param taskId 任务ID
     * @return 任务详情
     */
    Task getTaskDetail(String taskId);

    /**
     * 分页查询任务
     * 
     * @param page 分页参数
     * @param name 任务名称
     * @param status 任务状态
     * @param type 任务类型
     * @param assigneeId 分配人ID
     * @return 分页结果
     */
    IPage<Task> getTasksPage(Page<Task> page, String name, String status, String type, String assigneeId);

    /**
     * 根据工作流实例获取任务列表
     * 
     * @param workflowInstanceId 工作流实例ID
     * @return 任务列表
     */
    List<Task> getTasksByWorkflowInstance(String workflowInstanceId);

    /**
     * 根据分配人获取任务列表
     * 
     * @param assigneeId 分配人ID
     * @return 任务列表
     */
    List<Task> getTasksByAssignee(String assigneeId);

    /**
     * 根据执行人获取任务列表
     * 
     * @param executorId 执行人ID
     * @return 任务列表
     */
    List<Task> getTasksByExecutor(String executorId);

    /**
     * 获取待处理任务列表
     * 
     * @param assigneeId 分配人ID
     * @return 待处理任务列表
     */
    List<Task> getPendingTasks(String assigneeId);

    /**
     * 获取正在执行的任务列表
     * 
     * @param executorId 执行人ID
     * @return 正在执行的任务列表
     */
    List<Task> getRunningTasks(String executorId);

    /**
     * 获取超时任务列表
     * 
     * @return 超时任务列表
     */
    List<Task> getTimeoutTasks();

    /**
     * 更新任务进度
     *
     * @param taskId 任务ID
     * @param progress 进度（0-100）
     * @param executionLog 执行日志
     * @return 是否更新成功
     */
    boolean updateTaskProgress(String taskId, int progress, String executionLog);

    /**
     * 批量分配任务
     * 
     * @param taskIds 任务ID列表
     * @param assigneeId 分配人ID
     * @param assigneeName 分配人姓名
     * @return 成功分配的任务数量
     */
    int batchAssignTasks(List<String> taskIds, String assigneeId, String assigneeName);

    /**
     * 批量取消任务
     * 
     * @param taskIds 任务ID列表
     * @param reason 取消原因
     * @return 成功取消的任务数量
     */
    int batchCancelTasks(List<String> taskIds, String reason);

    /**
     * 获取任务统计信息
     * 
     * @param assigneeId 分配人ID（可选）
     * @return 统计信息
     */
    Map<String, Object> getTaskStatistics(String assigneeId);

    /**
     * 获取任务执行报告
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 执行报告
     */
    Map<String, Object> getTaskExecutionReport(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 处理超时任务
     * 
     * @return 处理的任务数量
     */
    int handleTimeoutTasks();

    /**
     * 自动重试失败任务
     * 
     * @return 重试的任务数量
     */
    int autoRetryFailedTasks();

    /**
     * 清理已完成的任务
     * 
     * @param daysToKeep 保留天数
     * @return 清理的任务数量
     */
    int cleanupCompletedTasks(int daysToKeep);

    /**
     * 导出任务数据
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param status 任务状态
     * @return 导出的任务列表
     */
    List<Task> exportTasks(LocalDateTime startTime, LocalDateTime endTime, String status);

    /**
     * 获取任务依赖关系
     * 
     * @param taskId 任务ID
     * @return 依赖关系信息
     */
    Map<String, Object> getTaskDependencies(String taskId);

    /**
     * 检查任务是否可以执行
     * 
     * @param taskId 任务ID
     * @return 检查结果
     */
    Map<String, Object> checkTaskExecutable(String taskId);
}
