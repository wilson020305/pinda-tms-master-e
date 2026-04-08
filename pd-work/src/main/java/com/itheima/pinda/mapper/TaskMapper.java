package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 任务Mapper接口
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Mapper
public interface TaskMapper extends BaseMapper<Task> {

    /**
     * 根据工作流实例ID查询任务
     */
    @Select("SELECT * FROM pd_task WHERE workflow_instance_id = #{workflowInstanceId} AND deleted = 0 ORDER BY create_time ASC")
    List<Task> selectByWorkflowInstance(@Param("workflowInstanceId") String workflowInstanceId);

    /**
     * 根据分配人查询任务
     */
    @Select("SELECT * FROM pd_task WHERE assignee_id = #{assigneeId} AND deleted = 0 ORDER BY priority DESC, create_time DESC")
    List<Task> selectByAssignee(@Param("assigneeId") String assigneeId);

    /**
     * 根据执行人查询任务
     */
    @Select("SELECT * FROM pd_task WHERE executor_id = #{executorId} AND deleted = 0 ORDER BY actual_start_time DESC")
    List<Task> selectByExecutor(@Param("executorId") String executorId);

    /**
     * 查询待处理任务
     */
    @Select("SELECT * FROM pd_task WHERE assignee_id = #{assigneeId} AND status = 'PENDING' AND deleted = 0 ORDER BY priority DESC, create_time ASC")
    List<Task> selectPendingTasks(@Param("assigneeId") String assigneeId);

    /**
     * 查询正在执行的任务
     */
    @Select("SELECT * FROM pd_task WHERE executor_id = #{executorId} AND status = 'RUNNING' AND deleted = 0 ORDER BY actual_start_time ASC")
    List<Task> selectRunningTasks(@Param("executorId") String executorId);

    /**
     * 查询超时任务
     */
    @Select("SELECT * FROM pd_task WHERE status = 'RUNNING' AND timeout_minutes IS NOT NULL AND actual_start_time IS NOT NULL AND TIMESTAMPDIFF(MINUTE, actual_start_time, NOW()) > timeout_minutes AND deleted = 0")
    List<Task> selectTimeoutTasks();

    /**
     * 根据状态和类型查询任务
     */
    @Select("SELECT * FROM pd_task WHERE status = #{status} AND type = #{type} AND deleted = 0 ORDER BY create_time DESC")
    List<Task> selectByStatusAndType(@Param("status") String status, @Param("type") String type);

    /**
     * 查询可重试的失败任务
     */
    @Select("SELECT * FROM pd_task WHERE status = 'FAILED' AND retry_count < max_retry_count AND deleted = 0 ORDER BY create_time ASC")
    List<Task> selectRetryableTasks();

    /**
     * 更新任务状态
     */
    @Update("UPDATE pd_task SET status = #{status}, update_time = #{updateTime} WHERE id = #{taskId}")
    int updateTaskStatus(@Param("taskId") String taskId, @Param("status") String status, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 更新任务进度
     */
    @Update("UPDATE pd_task SET progress = #{progress}, execution_log = #{log}, update_time = #{updateTime} WHERE id = #{taskId}")
    int updateTaskProgress(@Param("taskId") String taskId, @Param("progress") int progress, @Param("log") String log, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 分配任务
     */
    @Update("UPDATE pd_task SET assignee_id = #{assigneeId}, assignee_name = #{assigneeName}, update_time = #{updateTime} WHERE id = #{taskId}")
    int assignTask(@Param("taskId") String taskId, @Param("assigneeId") String assigneeId, @Param("assigneeName") String assigneeName, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 开始执行任务
     */
    @Update("UPDATE pd_task SET status = 'RUNNING', executor_id = #{executorId}, executor_name = #{executorName}, actual_start_time = #{startTime}, progress = 0, update_time = #{updateTime} WHERE id = #{taskId}")
    int startTask(@Param("taskId") String taskId, @Param("executorId") String executorId, @Param("executorName") String executorName, @Param("startTime") LocalDateTime startTime, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 完成任务
     */
    @Update("UPDATE pd_task SET status = 'COMPLETED', actual_end_time = #{endTime}, progress = 100, output_result = #{outputResult}, update_time = #{updateTime} WHERE id = #{taskId}")
    int completeTask(@Param("taskId") String taskId, @Param("endTime") LocalDateTime endTime, @Param("outputResult") String outputResult, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 任务失败
     */
    @Update("UPDATE pd_task SET status = 'FAILED', actual_end_time = #{endTime}, error_message = #{errorMessage}, update_time = #{updateTime} WHERE id = #{taskId}")
    int failTask(@Param("taskId") String taskId, @Param("endTime") LocalDateTime endTime, @Param("errorMessage") String errorMessage, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 取消任务
     */
    @Update("UPDATE pd_task SET status = 'CANCELLED', actual_end_time = #{endTime}, error_message = #{reason}, update_time = #{updateTime} WHERE id = #{taskId}")
    int cancelTask(@Param("taskId") String taskId, @Param("endTime") LocalDateTime endTime, @Param("reason") String reason, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 增加重试次数
     */
    @Update("UPDATE pd_task SET retry_count = retry_count + 1, status = 'PENDING', error_message = NULL, update_time = #{updateTime} WHERE id = #{taskId}")
    int incrementRetryCount(@Param("taskId") String taskId, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 查询任务统计信息
     */
    @Select("SELECT status, COUNT(*) as count FROM pd_task WHERE deleted = 0 ${assigneeCondition} GROUP BY status")
    List<Map<String, Object>> selectTaskStatistics(@Param("assigneeCondition") String assigneeCondition);

    /**
     * 查询任务类型统计
     */
    @Select("SELECT type, COUNT(*) as count FROM pd_task WHERE deleted = 0 GROUP BY type")
    List<Map<String, Object>> selectTaskTypeStatistics();

    /**
     * 查询任务优先级统计
     */
    @Select("SELECT priority, COUNT(*) as count FROM pd_task WHERE deleted = 0 GROUP BY priority ORDER BY priority")
    List<Map<String, Object>> selectTaskPriorityStatistics();

    /**
     * 查询任务执行时长统计
     */
    @Select("SELECT AVG(TIMESTAMPDIFF(MINUTE, actual_start_time, actual_end_time)) as avg_duration, MIN(TIMESTAMPDIFF(MINUTE, actual_start_time, actual_end_time)) as min_duration, MAX(TIMESTAMPDIFF(MINUTE, actual_start_time, actual_end_time)) as max_duration FROM pd_task WHERE actual_start_time IS NOT NULL AND actual_end_time IS NOT NULL AND deleted = 0")
    Map<String, Object> selectTaskDurationStatistics();

    /**
     * 查询任务执行趋势
     */
    @Select("SELECT DATE(create_time) as date, COUNT(*) as total_count, SUM(CASE WHEN status = 'COMPLETED' THEN 1 ELSE 0 END) as completed_count, SUM(CASE WHEN status = 'FAILED' THEN 1 ELSE 0 END) as failed_count FROM pd_task WHERE create_time >= #{startDate} AND create_time <= #{endDate} AND deleted = 0 GROUP BY DATE(create_time) ORDER BY date")
    List<Map<String, Object>> selectTaskExecutionTrend(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 查询高优先级待处理任务
     */
    @Select("SELECT * FROM pd_task WHERE status = 'PENDING' AND priority >= #{minPriority} AND deleted = 0 ORDER BY priority DESC, create_time ASC")
    List<Task> selectHighPriorityPendingTasks(@Param("minPriority") int minPriority);

    /**
     * 查询长时间运行的任务
     */
    @Select("SELECT * FROM pd_task WHERE status = 'RUNNING' AND actual_start_time IS NOT NULL AND TIMESTAMPDIFF(MINUTE, actual_start_time, NOW()) > #{minutes} AND deleted = 0")
    List<Task> selectLongRunningTasks(@Param("minutes") int minutes);

    /**
     * 查询需要清理的已完成任务
     */
    @Select("SELECT * FROM pd_task WHERE status IN ('COMPLETED', 'CANCELLED') AND actual_end_time < #{beforeTime} AND deleted = 0")
    List<Task> selectTasksToCleanup(@Param("beforeTime") LocalDateTime beforeTime);

    /**
     * 批量更新任务状态
     */
    @Update("UPDATE pd_task SET status = #{status}, update_time = #{updateTime} WHERE id IN (${taskIds}) AND deleted = 0")
    int batchUpdateStatus(@Param("taskIds") String taskIds, @Param("status") String status, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 批量分配任务
     */
    @Update("UPDATE pd_task SET assignee_id = #{assigneeId}, assignee_name = #{assigneeName}, update_time = #{updateTime} WHERE id IN (${taskIds}) AND deleted = 0")
    int batchAssignTasks(@Param("taskIds") String taskIds, @Param("assigneeId") String assigneeId, @Param("assigneeName") String assigneeName, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 查询任务依赖关系
     */
    @Select("SELECT * FROM pd_task WHERE parent_task_id = #{taskId} AND deleted = 0 ORDER BY create_time ASC")
    List<Task> selectChildTasks(@Param("taskId") String taskId);

    /**
     * 查询父任务
     */
    @Select("SELECT * FROM pd_task WHERE id = (SELECT parent_task_id FROM pd_task WHERE id = #{taskId}) AND deleted = 0")
    Task selectParentTask(@Param("taskId") String taskId);

    /**
     * 查询工作负载统计
     */
    @Select("SELECT assignee_id, assignee_name, COUNT(*) as task_count, SUM(CASE WHEN status = 'PENDING' THEN 1 ELSE 0 END) as pending_count, SUM(CASE WHEN status = 'RUNNING' THEN 1 ELSE 0 END) as running_count FROM pd_task WHERE assignee_id IS NOT NULL AND deleted = 0 GROUP BY assignee_id, assignee_name ORDER BY task_count DESC")
    List<Map<String, Object>> selectWorkloadStatistics();

    /**
     * 查询任务完成率排行
     */
    @Select("SELECT executor_id, executor_name, COUNT(*) as total_tasks, SUM(CASE WHEN status = 'COMPLETED' THEN 1 ELSE 0 END) as completed_tasks, ROUND(SUM(CASE WHEN status = 'COMPLETED' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) as completion_rate FROM pd_task WHERE executor_id IS NOT NULL AND deleted = 0 GROUP BY executor_id, executor_name HAVING total_tasks >= #{minTasks} ORDER BY completion_rate DESC LIMIT #{limit}")
    List<Map<String, Object>> selectCompletionRateRanking(@Param("minTasks") int minTasks, @Param("limit") int limit);

    /**
     * 物理删除任务
     */
    @Update("DELETE FROM pd_task WHERE id = #{taskId}")
    int physicalDelete(@Param("taskId") String taskId);
}
