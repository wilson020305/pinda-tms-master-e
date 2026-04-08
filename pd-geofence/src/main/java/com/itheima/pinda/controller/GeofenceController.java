package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.base.R;
import com.itheima.pinda.base.entity.PageResponse;
import com.itheima.pinda.geofence.entity.Geofence;
import com.itheima.pinda.geofence.entity.GeofenceEvent;
import com.itheima.pinda.geofence.entity.RouteDeviation;
import com.itheima.pinda.geofence.entity.NotificationRecord;
import com.itheima.pinda.geofence.service.IGeofenceService;
import com.itheima.pinda.geofence.service.IGeofenceEventService;
import com.itheima.pinda.geofence.service.IRouteDeviationService;
import com.itheima.pinda.geofence.service.INotificationRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 地理围栏监控控制器
 */
@Slf4j
@RestController
@RequestMapping("/geofence")
@Api(tags = "地理围栏监控管理")
@Validated
public class GeofenceController {

    @Autowired
    private IGeofenceService geofenceService;

    @Autowired
    private IGeofenceEventService geofenceEventService;

    @Autowired
    private IRouteDeviationService routeDeviationService;

    @Autowired
    private INotificationRecordService notificationRecordService;

    // ==================== 地理围栏管理 ====================

    @ApiOperation("分页查询围栏列表")
    @GetMapping("/geofence/page")
    public R<PageResponse<Geofence>> getGeofencePage(
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("围栏名称") @RequestParam(required = false) String geofenceName,
            @ApiParam("围栏类型") @RequestParam(required = false) String geofenceType,
            @ApiParam("监控状态") @RequestParam(required = false) String monitorStatus) {
        try {
            IPage<Geofence> result = geofenceService.getGeofencePage(page, size, geofenceName, geofenceType, monitorStatus);
            return R.success(PageResponse.of(result));
        } catch (Exception e) {
            log.error("分页查询围栏列表失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据ID查询围栏")
    @GetMapping("/geofence/{id}")
    public R<Geofence> getGeofenceById(@ApiParam("围栏ID") @PathVariable Long id) {
        try {
            Geofence geofence = geofenceService.getById(id);
            return geofence != null ? R.success(geofence) : R.fail("围栏不存在");
        } catch (Exception e) {
            log.error("查询围栏失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("创建围栏")
    @PostMapping("/geofence")
    public R<Geofence> createGeofence(@Valid @RequestBody Geofence geofence) {
        try {
            Geofence result = geofenceService.createGeofence(geofence);
            return R.success(result);
        } catch (Exception e) {
            log.error("创建围栏失败", e);
            return R.fail("创建失败：" + e.getMessage());
        }
    }

    @ApiOperation("更新围栏")
    @PutMapping("/geofence")
    public R<Geofence> updateGeofence(@Valid @RequestBody Geofence geofence) {
        try {
            Geofence result = geofenceService.updateGeofence(geofence);
            return R.success(result);
        } catch (Exception e) {
            log.error("更新围栏失败", e);
            return R.fail("更新失败：" + e.getMessage());
        }
    }

    @ApiOperation("删除围栏")
    @DeleteMapping("/geofence/{id}")
    public R<Boolean> deleteGeofence(@ApiParam("围栏ID") @PathVariable Long id) {
        try {
            boolean result = geofenceService.deleteGeofence(id);
            return result ? R.success(true) : R.fail("删除失败");
        } catch (Exception e) {
            log.error("删除围栏失败", e);
            return R.fail("删除失败：" + e.getMessage());
        }
    }

    @ApiOperation("启用围栏")
    @PutMapping("/geofence/{id}/enable")
    public R<Boolean> enableGeofence(@ApiParam("围栏ID") @PathVariable Long id) {
        try {
            boolean result = geofenceService.enableGeofence(id);
            return result ? R.success(true) : R.fail("启用失败");
        } catch (Exception e) {
            log.error("启用围栏失败", e);
            return R.fail("启用失败：" + e.getMessage());
        }
    }

    @ApiOperation("禁用围栏")
    @PutMapping("/geofence/{id}/disable")
    public R<Boolean> disableGeofence(@ApiParam("围栏ID") @PathVariable Long id) {
        try {
            boolean result = geofenceService.disableGeofence(id);
            return result ? R.success(true) : R.fail("禁用失败");
        } catch (Exception e) {
            log.error("禁用围栏失败", e);
            return R.fail("禁用失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据车辆ID查询关联的围栏")
    @GetMapping("/geofence/vehicle/{vehicleId}")
    public R<List<Geofence>> getGeofencesByVehicleId(@ApiParam("车辆ID") @PathVariable Long vehicleId) {
        try {
            List<Geofence> result = geofenceService.getGeofencesByVehicleId(vehicleId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询车辆关联围栏失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据司机ID查询关联的围栏")
    @GetMapping("/geofence/driver/{driverId}")
    public R<List<Geofence>> getGeofencesByDriverId(@ApiParam("司机ID") @PathVariable Long driverId) {
        try {
            List<Geofence> result = geofenceService.getGeofencesByDriverId(driverId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询司机关联围栏失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据任务ID查询关联的围栏")
    @GetMapping("/geofence/task/{taskId}")
    public R<List<Geofence>> getGeofencesByTaskId(@ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            List<Geofence> result = geofenceService.getGeofencesByTaskId(taskId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询任务关联围栏失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据坐标查询附近的围栏")
    @GetMapping("/geofence/nearby")
    public R<List<Geofence>> getNearbyGeofences(
            @ApiParam("纬度") @RequestParam Double latitude,
            @ApiParam("经度") @RequestParam Double longitude,
            @ApiParam("半径") @RequestParam Double radius) {
        try {
            List<Geofence> result = geofenceService.getNearbyGeofences(latitude, longitude, radius);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询附近围栏失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("检查点是否在围栏内")
    @PostMapping("/geofence/check")
    public R<Boolean> isPointInGeofence(
            @ApiParam("纬度") @RequestParam Double latitude,
            @ApiParam("经度") @RequestParam Double longitude,
            @ApiParam("围栏ID") @RequestParam Long geofenceId) {
        try {
            Geofence geofence = geofenceService.getById(geofenceId);
            if (geofence == null) {
                return R.fail("围栏不存在");
            }
            boolean result = geofenceService.isPointInGeofence(latitude, longitude, geofence);
            return R.success(result);
        } catch (Exception e) {
            log.error("检查点是否在围栏内失败", e);
            return R.fail("检查失败：" + e.getMessage());
        }
    }

    @ApiOperation("批量更新围栏状态")
    @PutMapping("/geofence/batch-status")
    public R<Boolean> updateBatchStatus(
            @ApiParam("围栏ID列表") @RequestParam List<Long> ids,
            @ApiParam("监控状态") @RequestParam String monitorStatus) {
        try {
            boolean result = geofenceService.updateBatchStatus(ids, monitorStatus);
            return result ? R.success(true) : R.fail("更新失败");
        } catch (Exception e) {
            log.error("批量更新围栏状态失败", e);
            return R.fail("更新失败：" + e.getMessage());
        }
    }

    // ==================== 围栏事件管理 ====================

    @ApiOperation("分页查询围栏事件列表")
    @GetMapping("/event/page")
    public R<PageResponse<GeofenceEvent>> getEventPage(
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("围栏ID") @RequestParam(required = false) Long geofenceId,
            @ApiParam("事件类型") @RequestParam(required = false) String eventType,
            @ApiParam("车辆ID") @RequestParam(required = false) Long vehicleId,
            @ApiParam("司机ID") @RequestParam(required = false) Long driverId,
            @ApiParam("事件状态") @RequestParam(required = false) String status,
            @ApiParam("开始时间") @RequestParam(required = false) LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) LocalDateTime endTime) {
        try {
            IPage<GeofenceEvent> result = geofenceEventService.getEventPage(page, size, geofenceId, eventType, vehicleId, driverId, status, startTime, endTime);
            return R.success(PageResponse.of(result));
        } catch (Exception e) {
            log.error("分页查询围栏事件列表失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据ID查询围栏事件")
    @GetMapping("/event/{id}")
    public R<GeofenceEvent> getEventById(@ApiParam("事件ID") @PathVariable Long id) {
        try {
            GeofenceEvent event = geofenceEventService.getById(id);
            return event != null ? R.success(event) : R.fail("事件不存在");
        } catch (Exception e) {
            log.error("查询围栏事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("创建围栏事件")
    @PostMapping("/event")
    public R<GeofenceEvent> createEvent(@Valid @RequestBody GeofenceEvent event) {
        try {
            GeofenceEvent result = geofenceEventService.createEvent(event);
            return R.success(result);
        } catch (Exception e) {
            log.error("创建围栏事件失败", e);
            return R.fail("创建失败：" + e.getMessage());
        }
    }

    @ApiOperation("处理围栏事件")
    @PutMapping("/event/{id}/process")
    public R<Boolean> processEvent(
            @ApiParam("事件ID") @PathVariable Long id,
            @ApiParam("处理备注") @RequestParam String processRemark,
            @ApiParam("处理人ID") @RequestParam Long processUserId) {
        try {
            boolean result = geofenceEventService.processEvent(id, processRemark, processUserId);
            return result ? R.success(true) : R.fail("处理失败");
        } catch (Exception e) {
            log.error("处理围栏事件失败", e);
            return R.fail("处理失败：" + e.getMessage());
        }
    }

    @ApiOperation("忽略围栏事件")
    @PutMapping("/event/{id}/ignore")
    public R<Boolean> ignoreEvent(
            @ApiParam("事件ID") @PathVariable Long id,
            @ApiParam("处理备注") @RequestParam String processRemark,
            @ApiParam("处理人ID") @RequestParam Long processUserId) {
        try {
            boolean result = geofenceEventService.ignoreEvent(id, processRemark, processUserId);
            return result ? R.success(true) : R.fail("忽略失败");
        } catch (Exception e) {
            log.error("忽略围栏事件失败", e);
            return R.fail("忽略失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据围栏ID查询事件")
    @GetMapping("/event/geofence/{geofenceId}")
    public R<List<GeofenceEvent>> getEventsByGeofenceId(@ApiParam("围栏ID") @PathVariable Long geofenceId) {
        try {
            List<GeofenceEvent> result = geofenceEventService.getEventsByGeofenceId(geofenceId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询围栏事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据车辆ID查询事件")
    @GetMapping("/event/vehicle/{vehicleId}")
    public R<List<GeofenceEvent>> getEventsByVehicleId(@ApiParam("车辆ID") @PathVariable Long vehicleId) {
        try {
            List<GeofenceEvent> result = geofenceEventService.getEventsByVehicleId(vehicleId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询车辆事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据司机ID查询事件")
    @GetMapping("/event/driver/{driverId}")
    public R<List<GeofenceEvent>> getEventsByDriverId(@ApiParam("司机ID") @PathVariable Long driverId) {
        try {
            List<GeofenceEvent> result = geofenceEventService.getEventsByDriverId(driverId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询司机事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据任务ID查询事件")
    @GetMapping("/event/task/{taskId}")
    public R<List<GeofenceEvent>> getEventsByTaskId(@ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            List<GeofenceEvent> result = geofenceEventService.getEventsByTaskId(taskId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询任务事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("查询待处理的事件")
    @GetMapping("/event/pending")
    public R<List<GeofenceEvent>> getPendingEvents() {
        try {
            List<GeofenceEvent> result = geofenceEventService.getPendingEvents();
            return R.success(result);
        } catch (Exception e) {
            log.error("查询待处理事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("统计围栏事件数量")
    @GetMapping("/event/count")
    public R<Integer> countEvents(
            @ApiParam("围栏ID") @RequestParam(required = false) Long geofenceId,
            @ApiParam("事件类型") @RequestParam(required = false) String eventType,
            @ApiParam("开始时间") @RequestParam(required = false) LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) LocalDateTime endTime) {
        try {
            int result = geofenceEventService.countEvents(geofenceId, eventType, startTime, endTime);
            return R.success(result);
        } catch (Exception e) {
            log.error("统计围栏事件数量失败", e);
            return R.fail("统计失败：" + e.getMessage());
        }
    }

    // ==================== 路线偏离管理 ====================

    @ApiOperation("分页查询路线偏离列表")
    @GetMapping("/deviation/page")
    public R<PageResponse<RouteDeviation>> getDeviationPage(
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("任务ID") @RequestParam(required = false) Long taskId,
            @ApiParam("车辆ID") @RequestParam(required = false) Long vehicleId,
            @ApiParam("司机ID") @RequestParam(required = false) Long driverId,
            @ApiParam("偏离类型") @RequestParam(required = false) String deviationType,
            @ApiParam("严重程度") @RequestParam(required = false) String severity,
            @ApiParam("事件状态") @RequestParam(required = false) String status,
            @ApiParam("开始时间") @RequestParam(required = false) LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) LocalDateTime endTime) {
        try {
            IPage<RouteDeviation> result = routeDeviationService.getDeviationPage(page, size, taskId, vehicleId, driverId, deviationType, severity, status, startTime, endTime);
            return R.success(PageResponse.of(result));
        } catch (Exception e) {
            log.error("分页查询路线偏离列表失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据ID查询路线偏离")
    @GetMapping("/deviation/{id}")
    public R<RouteDeviation> getDeviationById(@ApiParam("偏离事件ID") @PathVariable Long id) {
        try {
            RouteDeviation deviation = routeDeviationService.getById(id);
            return deviation != null ? R.success(deviation) : R.fail("偏离事件不存在");
        } catch (Exception e) {
            log.error("查询路线偏离失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("创建路线偏离事件")
    @PostMapping("/deviation")
    public R<RouteDeviation> createDeviation(@Valid @RequestBody RouteDeviation deviation) {
        try {
            RouteDeviation result = routeDeviationService.createDeviation(deviation);
            return R.success(result);
        } catch (Exception e) {
            log.error("创建路线偏离事件失败", e);
            return R.fail("创建失败：" + e.getMessage());
        }
    }

    @ApiOperation("解决路线偏离事件")
    @PutMapping("/deviation/{id}/resolve")
    public R<Boolean> resolveDeviation(
            @ApiParam("偏离事件ID") @PathVariable Long id,
            @ApiParam("司机说明") @RequestParam String driverExplanation,
            @ApiParam("处理人ID") @RequestParam Long processUserId) {
        try {
            boolean result = routeDeviationService.resolveDeviation(id, driverExplanation, processUserId);
            return result ? R.success(true) : R.fail("解决失败");
        } catch (Exception e) {
            log.error("解决路线偏离事件失败", e);
            return R.fail("解决失败：" + e.getMessage());
        }
    }

    @ApiOperation("忽略路线偏离事件")
    @PutMapping("/deviation/{id}/ignore")
    public R<Boolean> ignoreDeviation(
            @ApiParam("偏离事件ID") @PathVariable Long id,
            @ApiParam("处理备注") @RequestParam String processRemark,
            @ApiParam("处理人ID") @RequestParam Long processUserId) {
        try {
            boolean result = routeDeviationService.ignoreDeviation(id, processRemark, processUserId);
            return result ? R.success(true) : R.fail("忽略失败");
        } catch (Exception e) {
            log.error("忽略路线偏离事件失败", e);
            return R.fail("忽略失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据任务ID查询偏离记录")
    @GetMapping("/deviation/task/{taskId}")
    public R<List<RouteDeviation>> getDeviationsByTaskId(@ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            List<RouteDeviation> result = routeDeviationService.getDeviationsByTaskId(taskId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询任务偏离记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据车辆ID查询偏离记录")
    @GetMapping("/deviation/vehicle/{vehicleId}")
    public R<List<RouteDeviation>> getDeviationsByVehicleId(@ApiParam("车辆ID") @PathVariable Long vehicleId) {
        try {
            List<RouteDeviation> result = routeDeviationService.getDeviationsByVehicleId(vehicleId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询车辆偏离记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据司机ID查询偏离记录")
    @GetMapping("/deviation/driver/{driverId}")
    public R<List<RouteDeviation>> getDeviationsByDriverId(@ApiParam("司机ID") @PathVariable Long driverId) {
        try {
            List<RouteDeviation> result = routeDeviationService.getDeviationsByDriverId(driverId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询司机偏离记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("查询活跃的偏离事件")
    @GetMapping("/deviation/active")
    public R<List<RouteDeviation>> getActiveDeviations() {
        try {
            List<RouteDeviation> result = routeDeviationService.getActiveDeviations();
            return R.success(result);
        } catch (Exception e) {
            log.error("查询活跃偏离事件失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("检查路线偏离")
    @PostMapping("/deviation/check")
    public R<Boolean> checkRouteDeviation(
            @ApiParam("任务ID") @RequestParam Long taskId,
            @ApiParam("车辆ID") @RequestParam Long vehicleId,
            @ApiParam("纬度") @RequestParam Double latitude,
            @ApiParam("经度") @RequestParam Double longitude) {
        try {
            boolean result = routeDeviationService.checkRouteDeviation(taskId, vehicleId, latitude, longitude);
            return R.success(result);
        } catch (Exception e) {
            log.error("检查路线偏离失败", e);
            return R.fail("检查失败：" + e.getMessage());
        }
    }

    @ApiOperation("统计偏离事件数量")
    @GetMapping("/deviation/count")
    public R<Integer> countDeviations(
            @ApiParam("任务ID") @RequestParam(required = false) Long taskId,
            @ApiParam("偏离类型") @RequestParam(required = false) String deviationType,
            @ApiParam("严重程度") @RequestParam(required = false) String severity,
            @ApiParam("开始时间") @RequestParam(required = false) LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) LocalDateTime endTime) {
        try {
            int result = routeDeviationService.countDeviations(taskId, deviationType, severity, startTime, endTime);
            return R.success(result);
        } catch (Exception e) {
            log.error("统计偏离事件数量失败", e);
            return R.fail("统计失败：" + e.getMessage());
        }
    }

    // ==================== 通知管理 ====================

    @ApiOperation("分页查询通知记录列表")
    @GetMapping("/notification/page")
    public R<PageResponse<NotificationRecord>> getNotificationPage(
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("通知类型") @RequestParam(required = false) String notificationType,
            @ApiParam("通知方式") @RequestParam(required = false) String notificationMethod,
            @ApiParam("接收人类型") @RequestParam(required = false) String receiverType,
            @ApiParam("发送状态") @RequestParam(required = false) String status,
            @ApiParam("开始时间") @RequestParam(required = false) LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) LocalDateTime endTime) {
        try {
            IPage<NotificationRecord> result = notificationRecordService.getNotificationPage(page, size, notificationType, notificationMethod, receiverType, status, startTime, endTime);
            return R.success(PageResponse.of(result));
        } catch (Exception e) {
            log.error("分页查询通知记录列表失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据ID查询通知记录")
    @GetMapping("/notification/{id}")
    public R<NotificationRecord> getNotificationById(@ApiParam("通知记录ID") @PathVariable Long id) {
        try {
            NotificationRecord notification = notificationRecordService.getById(id);
            return notification != null ? R.success(notification) : R.fail("通知记录不存在");
        } catch (Exception e) {
            log.error("查询通知记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("创建通知记录")
    @PostMapping("/notification")
    public R<NotificationRecord> createNotification(@Valid @RequestBody NotificationRecord notification) {
        try {
            NotificationRecord result = notificationRecordService.createNotification(notification);
            return R.success(result);
        } catch (Exception e) {
            log.error("创建通知记录失败", e);
            return R.fail("创建失败：" + e.getMessage());
        }
    }

    @ApiOperation("发送通知")
    @PutMapping("/notification/{id}/send")
    public R<Boolean> sendNotification(@ApiParam("通知记录ID") @PathVariable Long id) {
        try {
            boolean result = notificationRecordService.sendNotification(id);
            return result ? R.success(true) : R.fail("发送失败");
        } catch (Exception e) {
            log.error("发送通知失败", e);
            return R.fail("发送失败：" + e.getMessage());
        }
    }

    @ApiOperation("批量发送通知")
    @PutMapping("/notification/batch-send")
    public R<Boolean> sendBatchNotifications(@ApiParam("通知记录ID列表") @RequestParam List<Long> notificationIds) {
        try {
            boolean result = notificationRecordService.sendBatchNotifications(notificationIds);
            return result ? R.success(true) : R.fail("批量发送失败");
        } catch (Exception e) {
            log.error("批量发送通知失败", e);
            return R.fail("批量发送失败：" + e.getMessage());
        }
    }

    @ApiOperation("重试发送失败的通知")
    @PutMapping("/notification/{id}/retry")
    public R<Boolean> retryFailedNotification(@ApiParam("通知记录ID") @PathVariable Long id) {
        try {
            boolean result = notificationRecordService.retryFailedNotification(id);
            return result ? R.success(true) : R.fail("重试失败");
        } catch (Exception e) {
            log.error("重试发送通知失败", e);
            return R.fail("重试失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据事件ID查询通知记录")
    @GetMapping("/notification/event/{eventId}")
    public R<List<NotificationRecord>> getNotificationsByEventId(@ApiParam("事件ID") @PathVariable Long eventId) {
        try {
            List<NotificationRecord> result = notificationRecordService.getNotificationsByEventId(eventId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询事件通知记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据接收人ID查询通知记录")
    @GetMapping("/notification/receiver/{receiverId}")
    public R<List<NotificationRecord>> getNotificationsByReceiverId(@ApiParam("接收人ID") @PathVariable Long receiverId) {
        try {
            List<NotificationRecord> result = notificationRecordService.getNotificationsByReceiverId(receiverId);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询接收人通知记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据接收人手机号查询通知记录")
    @GetMapping("/notification/phone/{receiverPhone}")
    public R<List<NotificationRecord>> getNotificationsByReceiverPhone(@ApiParam("接收人手机号") @PathVariable String receiverPhone) {
        try {
            List<NotificationRecord> result = notificationRecordService.getNotificationsByReceiverPhone(receiverPhone);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询手机号通知记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("根据接收人邮箱查询通知记录")
    @GetMapping("/notification/email/{receiverEmail}")
    public R<List<NotificationRecord>> getNotificationsByReceiverEmail(@ApiParam("接收人邮箱") @PathVariable String receiverEmail) {
        try {
            List<NotificationRecord> result = notificationRecordService.getNotificationsByReceiverEmail(receiverEmail);
            return R.success(result);
        } catch (Exception e) {
            log.error("查询邮箱通知记录失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("查询待发送的通知")
    @GetMapping("/notification/pending")
    public R<List<NotificationRecord>> getPendingNotifications() {
        try {
            List<NotificationRecord> result = notificationRecordService.getPendingNotifications();
            return R.success(result);
        } catch (Exception e) {
            log.error("查询待发送通知失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("查询发送失败的通知")
    @GetMapping("/notification/failed")
    public R<List<NotificationRecord>> getFailedNotifications() {
        try {
            List<NotificationRecord> result = notificationRecordService.getFailedNotifications();
            return R.success(result);
        } catch (Exception e) {
            log.error("查询发送失败通知失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("查询需要重试的通知")
    @GetMapping("/notification/retry")
    public R<List<NotificationRecord>> getRetryNotifications() {
        try {
            List<NotificationRecord> result = notificationRecordService.getRetryNotifications();
            return R.success(result);
        } catch (Exception e) {
            log.error("查询需要重试通知失败", e);
            return R.fail("查询失败：" + e.getMessage());
        }
    }

    @ApiOperation("统计通知发送情况")
    @GetMapping("/notification/count")
    public R<Integer> countNotifications(
            @ApiParam("通知类型") @RequestParam(required = false) String notificationType,
            @ApiParam("发送状态") @RequestParam(required = false) String status,
            @ApiParam("开始时间") @RequestParam(required = false) LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) LocalDateTime endTime) {
        try {
            int result = notificationRecordService.countNotifications(notificationType, status, startTime, endTime);
            return R.success(result);
        } catch (Exception e) {
            log.error("统计通知发送情况失败", e);
            return R.fail("统计失败：" + e.getMessage());
        }
    }

    @ApiOperation("发送短信通知")
    @PostMapping("/notification/sms")
    public R<Boolean> sendSmsNotification(
            @ApiParam("手机号") @RequestParam String phone,
            @ApiParam("内容") @RequestParam String content) {
        try {
            boolean result = notificationRecordService.sendSmsNotification(phone, content);
            return result ? R.success(true) : R.fail("发送失败");
        } catch (Exception e) {
            log.error("发送短信通知失败", e);
            return R.fail("发送失败：" + e.getMessage());
        }
    }

    @ApiOperation("发送邮件通知")
    @PostMapping("/notification/email")
    public R<Boolean> sendEmailNotification(
            @ApiParam("邮箱") @RequestParam String email,
            @ApiParam("主题") @RequestParam String subject,
            @ApiParam("内容") @RequestParam String content) {
        try {
            boolean result = notificationRecordService.sendEmailNotification(email, subject, content);
            return result ? R.success(true) : R.fail("发送失败");
        } catch (Exception e) {
            log.error("发送邮件通知失败", e);
            return R.fail("发送失败：" + e.getMessage());
        }
    }

    @ApiOperation("发送APP推送通知")
    @PostMapping("/notification/push")
    public R<Boolean> sendPushNotification(
            @ApiParam("用户ID") @RequestParam Long userId,
            @ApiParam("标题") @RequestParam String title,
            @ApiParam("内容") @RequestParam String content) {
        try {
            boolean result = notificationRecordService.sendPushNotification(userId, title, content);
            return result ? R.success(true) : R.fail("发送失败");
        } catch (Exception e) {
            log.error("发送APP推送通知失败", e);
            return R.fail("发送失败：" + e.getMessage());
        }
    }
}
