package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.entity.Workflow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 工作流Mapper接口
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Mapper
public interface WorkflowMapper extends BaseMapper<Workflow> {

    /**
     * 根据类型和状态查询工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE type = #{type} AND status = #{status} AND deleted = 0 ORDER BY update_time DESC")
    List<Workflow> selectByTypeAndStatus(@Param("type") String type, @Param("status") String status);

    /**
     * 根据创建人查询工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE creator_id = #{creatorId} AND deleted = 0 ORDER BY update_time DESC")
    List<Workflow> selectByCreator(@Param("creatorId") String creatorId);

    /**
     * 查询启用的工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE enabled = 1 AND status = 'ACTIVE' AND deleted = 0 ORDER BY priority DESC, update_time DESC")
    List<Workflow> selectEnabledWorkflows();

    /**
     * 更新工作流执行统计
     */
    @Update("UPDATE pd_workflow SET execution_count = execution_count + 1, last_execution_time = #{executionTime}, last_execution_status = #{status} WHERE id = #{workflowId}")
    int updateExecutionStats(@Param("workflowId") String workflowId, 
                           @Param("executionTime") LocalDateTime executionTime, 
                           @Param("status") String status);

    /**
     * 更新工作流成功统计
     */
    @Update("UPDATE pd_workflow SET success_count = success_count + 1, last_execution_status = 'SUCCESS', last_execution_time = #{executionTime} WHERE id = #{workflowId}")
    int updateSuccessStats(@Param("workflowId") String workflowId, @Param("executionTime") LocalDateTime executionTime);

    /**
     * 更新工作流失败统计
     */
    @Update("UPDATE pd_workflow SET failure_count = failure_count + 1, last_execution_status = 'FAILURE', last_execution_time = #{executionTime} WHERE id = #{workflowId}")
    int updateFailureStats(@Param("workflowId") String workflowId, @Param("executionTime") LocalDateTime executionTime);

    /**
     * 更新平均执行时间
     */
    @Update("UPDATE pd_workflow SET avg_execution_time = #{avgExecutionTime} WHERE id = #{workflowId}")
    int updateAvgExecutionTime(@Param("workflowId") String workflowId, @Param("avgExecutionTime") Long avgExecutionTime);

    /**
     * 查询工作流统计信息
     */
    @Select("SELECT status, COUNT(*) as count FROM pd_workflow WHERE deleted = 0 GROUP BY status")
    List<Map<String, Object>> selectWorkflowStatistics();

    /**
     * 查询工作流类型统计
     */
    @Select("SELECT type, COUNT(*) as count FROM pd_workflow WHERE deleted = 0 GROUP BY type")
    List<Map<String, Object>> selectWorkflowTypeStatistics();

    /**
     * 查询最近执行的工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE last_execution_time IS NOT NULL AND deleted = 0 ORDER BY last_execution_time DESC LIMIT #{limit}")
    List<Workflow> selectRecentExecutedWorkflows(@Param("limit") int limit);

    /**
     * 查询长时间未执行的工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE enabled = 1 AND status = 'ACTIVE' AND (last_execution_time IS NULL OR last_execution_time < #{beforeTime}) AND deleted = 0")
    List<Workflow> selectLongTimeNotExecutedWorkflows(@Param("beforeTime") LocalDateTime beforeTime);

    /**
     * 查询执行失败率高的工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE execution_count > 0 AND (failure_count * 100.0 / execution_count) > #{failureRate} AND deleted = 0 ORDER BY (failure_count * 100.0 / execution_count) DESC")
    List<Workflow> selectHighFailureRateWorkflows(@Param("failureRate") double failureRate);

    /**
     * 根据标签查询工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE tags LIKE CONCAT('%', #{tag}, '%') AND deleted = 0 ORDER BY update_time DESC")
    List<Workflow> selectByTag(@Param("tag") String tag);

    /**
     * 根据分类查询工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE category = #{category} AND deleted = 0 ORDER BY update_time DESC")
    List<Workflow> selectByCategory(@Param("category") String category);

    /**
     * 查询工作流执行趋势
     */
    @Select("SELECT DATE(last_execution_time) as date, COUNT(*) as count FROM pd_workflow WHERE last_execution_time >= #{startDate} AND last_execution_time <= #{endDate} AND deleted = 0 GROUP BY DATE(last_execution_time) ORDER BY date")
    List<Map<String, Object>> selectExecutionTrend(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 批量更新工作流状态
     */
    @Update("UPDATE pd_workflow SET status = #{status}, update_time = #{updateTime} WHERE id IN (${workflowIds}) AND deleted = 0")
    int batchUpdateStatus(@Param("workflowIds") String workflowIds, @Param("status") String status, @Param("updateTime") LocalDateTime updateTime);

    /**
     * 查询需要清理的工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE status = 'DELETED' AND update_time < #{beforeTime}")
    List<Workflow> selectWorkflowsToCleanup(@Param("beforeTime") LocalDateTime beforeTime);

    /**
     * 物理删除工作流
     */
    @Update("DELETE FROM pd_workflow WHERE id = #{workflowId}")
    int physicalDelete(@Param("workflowId") String workflowId);

    /**
     * 查询工作流版本历史
     */
    @Select("SELECT * FROM pd_workflow WHERE name = #{name} AND deleted = 0 ORDER BY version DESC")
    List<Workflow> selectVersionHistory(@Param("name") String name);

    /**
     * 查询最新版本的工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE name = #{name} AND deleted = 0 ORDER BY version DESC LIMIT 1")
    Workflow selectLatestVersion(@Param("name") String name);

    /**
     * 复制工作流
     */
    @Select("SELECT * FROM pd_workflow WHERE id = #{sourceId} AND deleted = 0")
    Workflow selectForCopy(@Param("sourceId") String sourceId);

    /**
     * 查询工作流依赖关系
     */
    @Select("SELECT * FROM pd_workflow WHERE definition LIKE CONCAT('%', #{workflowId}, '%') AND deleted = 0")
    List<Workflow> selectDependentWorkflows(@Param("workflowId") String workflowId);

    /**
     * 查询性能统计
     */
    @Select("SELECT AVG(avg_execution_time) as avg_time, MIN(avg_execution_time) as min_time, MAX(avg_execution_time) as max_time FROM pd_workflow WHERE avg_execution_time IS NOT NULL AND deleted = 0")
    Map<String, Object> selectPerformanceStatistics();

    /**
     * 查询活跃工作流排行
     */
    @Select("SELECT id, name, execution_count FROM pd_workflow WHERE deleted = 0 ORDER BY execution_count DESC LIMIT #{limit}")
    List<Map<String, Object>> selectTopActiveWorkflows(@Param("limit") int limit);
}
