package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.DTO.DispatchTaskCreateDTO;
import com.itheima.pinda.DTO.DispatchTaskQueryDTO;
import com.itheima.pinda.entity.DispatchTask;
import com.itheima.pinda.enums.TaskStatus;
import com.itheima.pinda.vo.DispatchResultVO;
import com.itheima.pinda.vo.DispatchTaskDetailVO;
import com.itheima.pinda.vo.DispatchTaskVO;
import com.itheima.pinda.vo.DispatchStatisticsVO;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * 智能调度服务接口
 *
 * @author itheima
 * @since 2025-01-14
 */
public interface DispatchService extends IService<DispatchTask> {

    /**
     * 创建调度任务
     *
     * @param createDTO 创建参数
     * @return 任务ID
     */
    Long createDispatchTask(DispatchTaskCreateDTO createDTO);

    /**
     * 执行调度任务
     *
     * @param taskId 任务ID
     * @return 调度结果
     */
    CompletableFuture<DispatchResultVO> executeDispatchTask(Long taskId);

    /**
     * 创建并立即执行调度任务
     *
     * @param createDTO 创建参数
     * @return 调度结果
     */
    CompletableFuture<DispatchResultVO> createAndExecuteTask(DispatchTaskCreateDTO createDTO);

    /**
     * 分页查询调度任务列表
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    IPage<DispatchTaskVO> getDispatchTaskPage(DispatchTaskQueryDTO queryDTO);

    /**
     * 获取调度任务详情
     *
     * @param taskId 任务ID
     * @return 任务详情
     */
    DispatchTaskDetailVO getDispatchTaskDetail(Long taskId);

    /**
     * 取消调度任务
     *
     * @param taskId 任务ID
     * @param reason 取消原因
     * @return 是否成功
     */
    Boolean cancelDispatchTask(Long taskId, String reason);

    /**
     * 重新执行调度任务
     *
     * @param taskId 任务ID
     * @return 调度结果
     */
    CompletableFuture<DispatchResultVO> retryDispatchTask(Long taskId);

    /**
     * 更新任务状态
     *
     * @param taskId 任务ID
     * @param status 新状态
     * @param message 状态消息
     * @return 是否成功
     */
    Boolean updateTaskStatus(Long taskId, TaskStatus status, String message);

    /**
     * 获取调度统计信息
     *
     * @return 统计信息
     */
    DispatchStatisticsVO getDispatchStatistics();

    /**
     * 获取实时调度状态
     *
     * @return 实时状态列表
     */
    List<DispatchTaskVO> getRealtimeDispatchStatus();

    /**
     * 根据订单ID查找相关的调度任务
     *
     * @param orderIds 订单ID列表
     * @return 调度任务列表
     */
    List<DispatchTaskVO> findTasksByOrderIds(List<Long> orderIds);

    /**
     * 根据车辆ID查找相关的调度任务
     *
     * @param vehicleIds 车辆ID列表
     * @return 调度任务列表
     */
    List<DispatchTaskVO> findTasksByVehicleIds(List<Long> vehicleIds);

    /**
     * 根据司机ID查找相关的调度任务
     *
     * @param driverIds 司机ID列表
     * @return 调度任务列表
     */
    List<DispatchTaskVO> findTasksByDriverIds(List<Long> driverIds);

    /**
     * 获取算法性能统计
     *
     * @param algorithmType 算法类型
     * @param days 统计天数
     * @return 性能统计
     */
    Map<String, Object> getAlgorithmPerformanceStats(String algorithmType, Integer days);

    /**
     * 优化现有调度方案
     *
     * @param taskId 任务ID
     * @param optimizationParams 优化参数
     * @return 优化结果
     */
    CompletableFuture<DispatchResultVO> optimizeExistingPlan(Long taskId, Map<String, Object> optimizationParams);

    /**
     * 批量创建调度任务
     *
     * @param createDTOs 创建参数列表
     * @return 任务ID列表
     */
    List<Long> batchCreateDispatchTasks(List<DispatchTaskCreateDTO> createDTOs);

    /**
     * 导出调度结果
     *
     * @param taskId 任务ID
     * @param format 导出格式（Excel、PDF等）
     * @return 文件路径
     */
    String exportDispatchResult(Long taskId, String format);

    /**
     * 获取调度任务的执行日志
     *
     * @param taskId 任务ID
     * @return 执行日志
     */
    List<String> getTaskExecutionLogs(Long taskId);

    /**
     * 检查任务是否可以执行
     *
     * @param taskId 任务ID
     * @return 检查结果
     */
    Map<String, Object> checkTaskExecutability(Long taskId);

    /**
     * 获取推荐的算法类型
     *
     * @param createDTO 创建参数
     * @return 推荐算法列表
     */
    List<String> getRecommendedAlgorithms(DispatchTaskCreateDTO createDTO);

    /**
     * 预估调度任务的执行时间和成本
     *
     * @param createDTO 创建参数
     * @return 预估结果
     */
    Map<String, Object> estimateTaskExecution(DispatchTaskCreateDTO createDTO);
}
