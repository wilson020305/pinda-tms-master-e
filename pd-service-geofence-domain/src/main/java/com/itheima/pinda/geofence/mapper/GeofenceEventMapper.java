package com.itheima.pinda.geofence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.geofence.entity.GeofenceEvent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 地理围栏事件Mapper接口
 */
@Mapper
public interface GeofenceEventMapper extends BaseMapper<GeofenceEvent> {

    /**
     * 分页查询围栏事件列表
     */
    IPage<GeofenceEvent> selectEventPage(Page<GeofenceEvent> page, @Param("geofenceId") Long geofenceId,
                                        @Param("eventType") String eventType, @Param("vehicleId") Long vehicleId,
                                        @Param("driverId") Long driverId, @Param("status") String status,
                                        @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 根据围栏ID查询事件
     */
    List<GeofenceEvent> selectByGeofenceId(@Param("geofenceId") Long geofenceId);

    /**
     * 根据车辆ID查询事件
     */
    List<GeofenceEvent> selectByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询事件
     */
    List<GeofenceEvent> selectByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据任务ID查询事件
     */
    List<GeofenceEvent> selectByTaskId(@Param("taskId") Long taskId);

    /**
     * 根据事件编码查询
     */
    GeofenceEvent selectByEventCode(@Param("eventCode") String eventCode);

    /**
     * 查询待处理的事件
     */
    List<GeofenceEvent> selectPendingEvents();

    /**
     * 查询待发送通知的事件
     */
    List<GeofenceEvent> selectPendingNotificationEvents();

    /**
     * 统计围栏事件数量
     */
    int countEvents(@Param("geofenceId") Long geofenceId, @Param("eventType") String eventType,
                   @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 批量更新事件状态
     */
    int updateBatchStatus(@Param("ids") List<Long> ids, @Param("status") String status);
}
