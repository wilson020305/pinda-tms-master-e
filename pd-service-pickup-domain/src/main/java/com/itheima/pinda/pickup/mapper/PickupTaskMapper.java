package com.itheima.pinda.pickup.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.pickup.entity.PickupTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货任务Mapper
 */
@Mapper
public interface PickupTaskMapper extends BaseMapper<PickupTask> {

    /**
     * 分页查询提货任务
     */
    IPage<PickupTask> selectPage(Page<PickupTask> page, @Param("params") PickupTask params);

    /**
     * 根据司机ID查询任务列表
     */
    List<PickupTask> selectByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据车辆ID查询任务列表
     */
    List<PickupTask> selectByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据任务状态查询任务列表
     */
    List<PickupTask> selectByStatus(@Param("status") String status);

    /**
     * 根据优先级查询任务列表
     */
    List<PickupTask> selectByPriority(@Param("priority") String priority);

    /**
     * 根据推送状态查询任务列表
     */
    List<PickupTask> selectByPushStatus(@Param("pushStatus") String pushStatus);

    /**
     * 根据时间范围查询任务列表
     */
    List<PickupTask> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                      @Param("endTime") LocalDateTime endTime);

    /**
     * 根据任务编号查询
     */
    PickupTask selectByTaskCode(@Param("taskCode") String taskCode);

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
    List<Object> countByDriver(@Param("startDate") LocalDateTime startDate, 
                              @Param("endDate") LocalDateTime endDate);

    /**
     * 统计推送失败的任务
     */
    List<PickupTask> selectFailedPushTasks();
}
