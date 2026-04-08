package com.itheima.pinda.geofence.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.geofence.entity.GeofenceEvent;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 地理围栏事件Service接口
 */
public interface IGeofenceEventService extends IService<GeofenceEvent> {

    /**
     * 分页查询围栏事件列表
     */
    IPage<GeofenceEvent> getEventPage(Integer page, Integer size, Long geofenceId,
                                     String eventType, Long vehicleId, Long driverId,
                                     String status, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 创建围栏事件
     */
    GeofenceEvent createEvent(GeofenceEvent event);

    /**
     * 处理围栏事件
     */
    boolean processEvent(Long eventId, String processRemark, Long processUserId);

    /**
     * 忽略围栏事件
     */
    boolean ignoreEvent(Long eventId, String processRemark, Long processUserId);

    /**
     * 根据围栏ID查询事件
     */
    List<GeofenceEvent> getEventsByGeofenceId(Long geofenceId);

    /**
     * 根据车辆ID查询事件
     */
    List<GeofenceEvent> getEventsByVehicleId(Long vehicleId);

    /**
     * 根据司机ID查询事件
     */
    List<GeofenceEvent> getEventsByDriverId(Long driverId);

    /**
     * 根据任务ID查询事件
     */
    List<GeofenceEvent> getEventsByTaskId(Long taskId);

    /**
     * 查询待处理的事件
     */
    List<GeofenceEvent> getPendingEvents();

    /**
     * 查询待发送通知的事件
     */
    List<GeofenceEvent> getPendingNotificationEvents();

    /**
     * 统计围栏事件数量
     */
    int countEvents(Long geofenceId, String eventType, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 批量更新事件状态
     */
    boolean updateBatchStatus(List<Long> ids, String status);

    /**
     * 生成事件编码
     */
    String generateEventCode();

    /**
     * 检查是否重复事件
     */
    boolean isDuplicateEvent(Long geofenceId, Long vehicleId, String eventType, LocalDateTime triggerTime);
}
