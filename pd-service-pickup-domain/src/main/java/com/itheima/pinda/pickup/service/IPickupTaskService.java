package com.itheima.pinda.pickup.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.pickup.entity.PickupTask;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货任务Service接口
 */
public interface IPickupTaskService extends IService<PickupTask> {

    /**
     * 分页查询提货任务
     */
    IPage<PickupTask> page(Page<PickupTask> page, PickupTask params);

    /**
     * 创建提货任务
     */
    PickupTask createTask(PickupTask task);

    /**
     * 分配任务给司机
     */
    boolean assignTask(Long taskId, Long driverId, Long vehicleId);

    /**
     * 司机接受任务
     */
    boolean acceptTask(Long taskId, Long driverId);

    /**
     * 司机开始任务
     */
    boolean startTask(Long taskId, Long driverId);

    /**
     * 司机完成任务
     */
    boolean completeTask(Long taskId, Long driverId, LocalDateTime actualArrivalTime);

    /**
     * 取消任务
     */
    boolean cancelTask(Long taskId, String reason);

    /**
     * 推送任务到司机APP
     */
    boolean pushTaskToDriver(Long taskId);

    /**
     * 批量推送任务
     */
    boolean batchPushTasks(List<Long> taskIds);

    /**
     * 重试推送失败的任务
     */
    boolean retryFailedPushTasks();

    /**
     * 根据司机ID查询任务列表
     */
    List<PickupTask> getByDriverId(Long driverId);

    /**
     * 根据车辆ID查询任务列表
     */
    List<PickupTask> getByVehicleId(Long vehicleId);

    /**
     * 根据任务状态查询任务列表
     */
    List<PickupTask> getByStatus(String status);

    /**
     * 根据优先级查询任务列表
     */
    List<PickupTask> getByPriority(String priority);

    /**
     * 根据推送状态查询任务列表
     */
    List<PickupTask> getByPushStatus(String pushStatus);

    /**
     * 根据时间范围查询任务列表
     */
    List<PickupTask> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 根据任务编号查询
     */
    PickupTask getByTaskCode(String taskCode);

    /**
     * 生成任务编号
     */
    String generateTaskCode();

    /**
     * 统计各状态任务数量
     */
    List<Object> countByStatus();

    /**
     * 统计各优先级任务数量
     */
    List<Object> countByPriority();

    /**
     * 统计司机任务数量
     */
    List<Object> countByDriver(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 获取推送失败的任务
     */
    List<PickupTask> getFailedPushTasks();

    /**
     * 更新任务推送状态
     */
    boolean updatePushStatus(Long taskId, String pushStatus, String failReason);
}
