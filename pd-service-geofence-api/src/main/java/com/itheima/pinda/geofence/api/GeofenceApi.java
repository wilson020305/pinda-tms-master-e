package com.itheima.pinda.geofence.api;

import com.itheima.pinda.base.R;
import com.itheima.pinda.base.entity.PageResponse;
import com.itheima.pinda.geofence.entity.Geofence;
import com.itheima.pinda.geofence.entity.GeofenceEvent;
import com.itheima.pinda.geofence.entity.RouteDeviation;
import com.itheima.pinda.geofence.entity.NotificationRecord;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 地理围栏监控Feign客户端接口
 */
@FeignClient(name = "pd-geofence", path = "/geofence")
public interface GeofenceApi {

    // ==================== 地理围栏管理 ====================
    
    /**
     * 分页查询围栏列表
     */
    @GetMapping("/geofence/page")
    R<PageResponse<Geofence>> getGeofencePage(@RequestParam("page") Integer page,
                                             @RequestParam("size") Integer size,
                                             @RequestParam(value = "geofenceName", required = false) String geofenceName,
                                             @RequestParam(value = "geofenceType", required = false) String geofenceType,
                                             @RequestParam(value = "monitorStatus", required = false) String monitorStatus);

    /**
     * 根据ID查询围栏
     */
    @GetMapping("/geofence/{id}")
    R<Geofence> getGeofenceById(@PathVariable("id") Long id);

    /**
     * 创建围栏
     */
    @PostMapping("/geofence")
    R<Geofence> createGeofence(@RequestBody Geofence geofence);

    /**
     * 更新围栏
     */
    @PutMapping("/geofence")
    R<Geofence> updateGeofence(@RequestBody Geofence geofence);

    /**
     * 删除围栏
     */
    @DeleteMapping("/geofence/{id}")
    R<Boolean> deleteGeofence(@PathVariable("id") Long id);

    /**
     * 启用围栏
     */
    @PutMapping("/geofence/{id}/enable")
    R<Boolean> enableGeofence(@PathVariable("id") Long id);

    /**
     * 禁用围栏
     */
    @PutMapping("/geofence/{id}/disable")
    R<Boolean> disableGeofence(@PathVariable("id") Long id);

    /**
     * 根据车辆ID查询关联的围栏
     */
    @GetMapping("/geofence/vehicle/{vehicleId}")
    R<List<Geofence>> getGeofencesByVehicleId(@PathVariable("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询关联的围栏
     */
    @GetMapping("/geofence/driver/{driverId}")
    R<List<Geofence>> getGeofencesByDriverId(@PathVariable("driverId") Long driverId);

    /**
     * 根据任务ID查询关联的围栏
     */
    @GetMapping("/geofence/task/{taskId}")
    R<List<Geofence>> getGeofencesByTaskId(@PathVariable("taskId") Long taskId);

    /**
     * 根据坐标查询附近的围栏
     */
    @GetMapping("/geofence/nearby")
    R<List<Geofence>> getNearbyGeofences(@RequestParam("latitude") Double latitude,
                                        @RequestParam("longitude") Double longitude,
                                        @RequestParam("radius") Double radius);

    /**
     * 检查点是否在围栏内
     */
    @PostMapping("/geofence/check")
    R<Boolean> isPointInGeofence(@RequestParam("latitude") Double latitude,
                                @RequestParam("longitude") Double longitude,
                                @RequestParam("geofenceId") Long geofenceId);

    /**
     * 批量更新围栏状态
     */
    @PutMapping("/geofence/batch-status")
    R<Boolean> updateBatchStatus(@RequestParam("ids") List<Long> ids,
                                @RequestParam("monitorStatus") String monitorStatus);

    // ==================== 围栏事件管理 ====================
    
    /**
     * 分页查询围栏事件列表
     */
    @GetMapping("/event/page")
    R<PageResponse<GeofenceEvent>> getEventPage(@RequestParam("page") Integer page,
                                               @RequestParam("size") Integer size,
                                               @RequestParam(value = "geofenceId", required = false) Long geofenceId,
                                               @RequestParam(value = "eventType", required = false) String eventType,
                                               @RequestParam(value = "vehicleId", required = false) Long vehicleId,
                                               @RequestParam(value = "driverId", required = false) Long driverId,
                                               @RequestParam(value = "status", required = false) String status,
                                               @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                               @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    /**
     * 根据ID查询围栏事件
     */
    @GetMapping("/event/{id}")
    R<GeofenceEvent> getEventById(@PathVariable("id") Long id);

    /**
     * 创建围栏事件
     */
    @PostMapping("/event")
    R<GeofenceEvent> createEvent(@RequestBody GeofenceEvent event);

    /**
     * 处理围栏事件
     */
    @PutMapping("/event/{id}/process")
    R<Boolean> processEvent(@PathVariable("id") Long id,
                           @RequestParam("processRemark") String processRemark,
                           @RequestParam("processUserId") Long processUserId);

    /**
     * 忽略围栏事件
     */
    @PutMapping("/event/{id}/ignore")
    R<Boolean> ignoreEvent(@PathVariable("id") Long id,
                          @RequestParam("processRemark") String processRemark,
                          @RequestParam("processUserId") Long processUserId);

    /**
     * 根据围栏ID查询事件
     */
    @GetMapping("/event/geofence/{geofenceId}")
    R<List<GeofenceEvent>> getEventsByGeofenceId(@PathVariable("geofenceId") Long geofenceId);

    /**
     * 根据车辆ID查询事件
     */
    @GetMapping("/event/vehicle/{vehicleId}")
    R<List<GeofenceEvent>> getEventsByVehicleId(@PathVariable("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询事件
     */
    @GetMapping("/event/driver/{driverId}")
    R<List<GeofenceEvent>> getEventsByDriverId(@PathVariable("driverId") Long driverId);

    /**
     * 根据任务ID查询事件
     */
    @GetMapping("/event/task/{taskId}")
    R<List<GeofenceEvent>> getEventsByTaskId(@PathVariable("taskId") Long taskId);

    /**
     * 查询待处理的事件
     */
    @GetMapping("/event/pending")
    R<List<GeofenceEvent>> getPendingEvents();

    /**
     * 统计围栏事件数量
     */
    @GetMapping("/event/count")
    R<Integer> countEvents(@RequestParam(value = "geofenceId", required = false) Long geofenceId,
                          @RequestParam(value = "eventType", required = false) String eventType,
                          @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                          @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    // ==================== 路线偏离管理 ====================
    
    /**
     * 分页查询路线偏离列表
     */
    @GetMapping("/deviation/page")
    R<PageResponse<RouteDeviation>> getDeviationPage(@RequestParam("page") Integer page,
                                                    @RequestParam("size") Integer size,
                                                    @RequestParam(value = "taskId", required = false) Long taskId,
                                                    @RequestParam(value = "vehicleId", required = false) Long vehicleId,
                                                    @RequestParam(value = "driverId", required = false) Long driverId,
                                                    @RequestParam(value = "deviationType", required = false) String deviationType,
                                                    @RequestParam(value = "severity", required = false) String severity,
                                                    @RequestParam(value = "status", required = false) String status,
                                                    @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                                    @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    /**
     * 根据ID查询路线偏离
     */
    @GetMapping("/deviation/{id}")
    R<RouteDeviation> getDeviationById(@PathVariable("id") Long id);

    /**
     * 创建路线偏离事件
     */
    @PostMapping("/deviation")
    R<RouteDeviation> createDeviation(@RequestBody RouteDeviation deviation);

    /**
     * 解决路线偏离事件
     */
    @PutMapping("/deviation/{id}/resolve")
    R<Boolean> resolveDeviation(@PathVariable("id") Long id,
                               @RequestParam("driverExplanation") String driverExplanation,
                               @RequestParam("processUserId") Long processUserId);

    /**
     * 忽略路线偏离事件
     */
    @PutMapping("/deviation/{id}/ignore")
    R<Boolean> ignoreDeviation(@PathVariable("id") Long id,
                              @RequestParam("processRemark") String processRemark,
                              @RequestParam("processUserId") Long processUserId);

    /**
     * 根据任务ID查询偏离记录
     */
    @GetMapping("/deviation/task/{taskId}")
    R<List<RouteDeviation>> getDeviationsByTaskId(@PathVariable("taskId") Long taskId);

    /**
     * 根据车辆ID查询偏离记录
     */
    @GetMapping("/deviation/vehicle/{vehicleId}")
    R<List<RouteDeviation>> getDeviationsByVehicleId(@PathVariable("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询偏离记录
     */
    @GetMapping("/deviation/driver/{driverId}")
    R<List<RouteDeviation>> getDeviationsByDriverId(@PathVariable("driverId") Long driverId);

    /**
     * 查询活跃的偏离事件
     */
    @GetMapping("/deviation/active")
    R<List<RouteDeviation>> getActiveDeviations();

    /**
     * 检查路线偏离
     */
    @PostMapping("/deviation/check")
    R<Boolean> checkRouteDeviation(@RequestParam("taskId") Long taskId,
                                  @RequestParam("vehicleId") Long vehicleId,
                                  @RequestParam("latitude") Double latitude,
                                  @RequestParam("longitude") Double longitude);

    /**
     * 统计偏离事件数量
     */
    @GetMapping("/deviation/count")
    R<Integer> countDeviations(@RequestParam(value = "taskId", required = false) Long taskId,
                              @RequestParam(value = "deviationType", required = false) String deviationType,
                              @RequestParam(value = "severity", required = false) String severity,
                              @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                              @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    // ==================== 通知管理 ====================
    
    /**
     * 分页查询通知记录列表
     */
    @GetMapping("/notification/page")
    R<PageResponse<NotificationRecord>> getNotificationPage(@RequestParam("page") Integer page,
                                                           @RequestParam("size") Integer size,
                                                           @RequestParam(value = "notificationType", required = false) String notificationType,
                                                           @RequestParam(value = "notificationMethod", required = false) String notificationMethod,
                                                           @RequestParam(value = "receiverType", required = false) String receiverType,
                                                           @RequestParam(value = "status", required = false) String status,
                                                           @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                                           @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    /**
     * 根据ID查询通知记录
     */
    @GetMapping("/notification/{id}")
    R<NotificationRecord> getNotificationById(@PathVariable("id") Long id);

    /**
     * 创建通知记录
     */
    @PostMapping("/notification")
    R<NotificationRecord> createNotification(@RequestBody NotificationRecord notification);

    /**
     * 发送通知
     */
    @PutMapping("/notification/{id}/send")
    R<Boolean> sendNotification(@PathVariable("id") Long id);

    /**
     * 批量发送通知
     */
    @PutMapping("/notification/batch-send")
    R<Boolean> sendBatchNotifications(@RequestParam("notificationIds") List<Long> notificationIds);

    /**
     * 重试发送失败的通知
     */
    @PutMapping("/notification/{id}/retry")
    R<Boolean> retryFailedNotification(@PathVariable("id") Long id);

    /**
     * 根据事件ID查询通知记录
     */
    @GetMapping("/notification/event/{eventId}")
    R<List<NotificationRecord>> getNotificationsByEventId(@PathVariable("eventId") Long eventId);

    /**
     * 根据接收人ID查询通知记录
     */
    @GetMapping("/notification/receiver/{receiverId}")
    R<List<NotificationRecord>> getNotificationsByReceiverId(@PathVariable("receiverId") Long receiverId);

    /**
     * 根据接收人手机号查询通知记录
     */
    @GetMapping("/notification/phone/{receiverPhone}")
    R<List<NotificationRecord>> getNotificationsByReceiverPhone(@PathVariable("receiverPhone") String receiverPhone);

    /**
     * 根据接收人邮箱查询通知记录
     */
    @GetMapping("/notification/email/{receiverEmail}")
    R<List<NotificationRecord>> getNotificationsByReceiverEmail(@PathVariable("receiverEmail") String receiverEmail);

    /**
     * 查询待发送的通知
     */
    @GetMapping("/notification/pending")
    R<List<NotificationRecord>> getPendingNotifications();

    /**
     * 查询发送失败的通知
     */
    @GetMapping("/notification/failed")
    R<List<NotificationRecord>> getFailedNotifications();

    /**
     * 查询需要重试的通知
     */
    @GetMapping("/notification/retry")
    R<List<NotificationRecord>> getRetryNotifications();

    /**
     * 统计通知发送情况
     */
    @GetMapping("/notification/count")
    R<Integer> countNotifications(@RequestParam(value = "notificationType", required = false) String notificationType,
                                 @RequestParam(value = "status", required = false) String status,
                                 @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                 @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    /**
     * 发送短信通知
     */
    @PostMapping("/notification/sms")
    R<Boolean> sendSmsNotification(@RequestParam("phone") String phone,
                                  @RequestParam("content") String content);

    /**
     * 发送邮件通知
     */
    @PostMapping("/notification/email")
    R<Boolean> sendEmailNotification(@RequestParam("email") String email,
                                    @RequestParam("subject") String subject,
                                    @RequestParam("content") String content);

    /**
     * 发送APP推送通知
     */
    @PostMapping("/notification/push")
    R<Boolean> sendPushNotification(@RequestParam("userId") Long userId,
                                   @RequestParam("title") String title,
                                   @RequestParam("content") String content);
}
