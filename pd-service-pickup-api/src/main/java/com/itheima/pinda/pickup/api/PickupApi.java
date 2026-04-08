package com.itheima.pinda.pickup.api;

import com.itheima.pinda.common.entity.PageResponse;
import com.itheima.pinda.common.entity.R;
import com.itheima.pinda.pickup.entity.CargoPhoto;
import com.itheima.pinda.pickup.entity.PickupAppointment;
import com.itheima.pinda.pickup.entity.PickupConfirmation;
import com.itheima.pinda.pickup.entity.PickupTask;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货管理Feign客户端
 */
@FeignClient(name = "pd-pickup", path = "/pickup")
public interface PickupApi {

    // ==================== 提货预约管理 ====================
    
    /**
     * 分页查询提货预约
     */
    @GetMapping("/appointment/page")
    R<PageResponse<PickupAppointment>> pageAppointment(@RequestParam("current") Integer current,
                                                       @RequestParam("size") Integer size,
                                                       @RequestParam(value = "params", required = false) PickupAppointment params);

    /**
     * 根据ID查询提货预约
     */
    @GetMapping("/appointment/{id}")
    R<PickupAppointment> getAppointmentById(@PathVariable("id") Long id);

    /**
     * 创建提货预约
     */
    @PostMapping("/appointment")
    R<PickupAppointment> createAppointment(@RequestBody PickupAppointment appointment);

    /**
     * 更新提货预约
     */
    @PutMapping("/appointment")
    R<PickupAppointment> updateAppointment(@RequestBody PickupAppointment appointment);

    /**
     * 删除提货预约
     */
    @DeleteMapping("/appointment/{id}")
    R<Boolean> deleteAppointment(@PathVariable("id") Long id);

    /**
     * 取消提货预约
     */
    @PostMapping("/appointment/{id}/cancel")
    R<Boolean> cancelAppointment(@PathVariable("id") Long id, @RequestParam("reason") String reason);

    /**
     * 确认提货预约
     */
    @PostMapping("/appointment/{id}/confirm")
    R<Boolean> confirmAppointment(@PathVariable("id") Long id,
                                 @RequestParam("driverId") Long driverId,
                                 @RequestParam("vehicleId") Long vehicleId);

    /**
     * 完成提货预约
     */
    @PostMapping("/appointment/{id}/complete")
    R<Boolean> completeAppointment(@PathVariable("id") Long id,
                                  @RequestParam("actualPickupTime") LocalDateTime actualPickupTime);

    /**
     * 根据客户ID查询预约列表
     */
    @GetMapping("/appointment/customer/{customerId}")
    R<List<PickupAppointment>> getAppointmentsByCustomerId(@PathVariable("customerId") Long customerId);

    /**
     * 根据司机ID查询预约列表
     */
    @GetMapping("/appointment/driver/{driverId}")
    R<List<PickupAppointment>> getAppointmentsByDriverId(@PathVariable("driverId") Long driverId);

    /**
     * 根据状态查询预约列表
     */
    @GetMapping("/appointment/status/{status}")
    R<List<PickupAppointment>> getAppointmentsByStatus(@PathVariable("status") String status);

    /**
     * 根据预约编号查询
     */
    @GetMapping("/appointment/code/{appointmentCode}")
    R<PickupAppointment> getAppointmentByCode(@PathVariable("appointmentCode") String appointmentCode);

    /**
     * 统计各状态预约数量
     */
    @GetMapping("/appointment/count/status")
    R<List<Object>> countAppointmentsByStatus();

    /**
     * 统计客户预约数量
     */
    @GetMapping("/appointment/count/customer")
    R<List<Object>> countAppointmentsByCustomer(@RequestParam("startDate") LocalDateTime startDate,
                                                @RequestParam("endDate") LocalDateTime endDate);

    // ==================== 提货确认管理 ====================
    
    /**
     * 分页查询提货确认
     */
    @GetMapping("/confirmation/page")
    R<PageResponse<PickupConfirmation>> pageConfirmation(@RequestParam("current") Integer current,
                                                         @RequestParam("size") Integer size,
                                                         @RequestParam(value = "params", required = false) PickupConfirmation params);

    /**
     * 根据ID查询提货确认
     */
    @GetMapping("/confirmation/{id}")
    R<PickupConfirmation> getConfirmationById(@PathVariable("id") Long id);

    /**
     * 司机确认提货
     */
    @PostMapping("/confirmation/driver")
    R<Boolean> driverConfirm(@RequestParam("appointmentId") Long appointmentId,
                            @RequestParam("driverId") Long driverId,
                            @RequestParam("driverName") String driverName,
                            @RequestParam("actualPickupTime") LocalDateTime actualPickupTime,
                            @RequestParam(value = "actualCargoQuantity", required = false) Integer actualCargoQuantity,
                            @RequestParam(value = "actualCargoWeight", required = false) Double actualCargoWeight,
                            @RequestParam(value = "actualCargoVolume", required = false) Double actualCargoVolume,
                            @RequestParam(value = "cargoStatus", required = false) String cargoStatus,
                            @RequestParam(value = "damageDescription", required = false) String damageDescription,
                            @RequestParam(value = "confirmRemark", required = false) String confirmRemark);

    /**
     * 客户确认提货
     */
    @PostMapping("/confirmation/customer")
    R<Boolean> customerConfirm(@RequestParam("appointmentId") Long appointmentId,
                              @RequestParam("customerId") Long customerId,
                              @RequestParam("customerName") String customerName,
                              @RequestParam(value = "confirmRemark", required = false) String confirmRemark);

    /**
     * 拒绝提货
     */
    @PostMapping("/confirmation/reject")
    R<Boolean> rejectPickup(@RequestParam("appointmentId") Long appointmentId,
                           @RequestParam("userId") Long userId,
                           @RequestParam("userName") String userName,
                           @RequestParam("confirmType") String confirmType,
                           @RequestParam("rejectReason") String rejectReason);

    /**
     * 根据预约ID查询确认记录
     */
    @GetMapping("/confirmation/appointment/{appointmentId}")
    R<List<PickupConfirmation>> getConfirmationsByAppointmentId(@PathVariable("appointmentId") Long appointmentId);

    /**
     * 统计各状态确认数量
     */
    @GetMapping("/confirmation/count/status")
    R<List<Object>> countConfirmationsByStatus();

    // ==================== 货物拍照管理 ====================
    
    /**
     * 分页查询货物照片
     */
    @GetMapping("/photo/page")
    R<PageResponse<CargoPhoto>> pagePhoto(@RequestParam("current") Integer current,
                                         @RequestParam("size") Integer size,
                                         @RequestParam(value = "params", required = false) CargoPhoto params);

    /**
     * 根据ID查询货物照片
     */
    @GetMapping("/photo/{id}")
    R<CargoPhoto> getPhotoById(@PathVariable("id") Long id);

    /**
     * 上传货物照片
     */
    @PostMapping("/photo/upload")
    R<CargoPhoto> uploadPhoto(@RequestParam("appointmentId") Long appointmentId,
                             @RequestParam("appointmentCode") String appointmentCode,
                             @RequestParam("file") MultipartFile file,
                             @RequestParam("photoType") String photoType,
                             @RequestParam("photographerId") Long photographerId,
                             @RequestParam("photographerName") String photographerName,
                             @RequestParam(value = "shootLocation", required = false) String shootLocation,
                             @RequestParam(value = "gpsCoordinates", required = false) String gpsCoordinates,
                             @RequestParam(value = "description", required = false) String description,
                             @RequestParam(value = "damageLevel", required = false) String damageLevel,
                             @RequestParam(value = "damageLocation", required = false) String damageLocation);

    /**
     * 批量上传照片
     */
    @PostMapping("/photo/batch-upload")
    R<List<CargoPhoto>> batchUploadPhotos(@RequestParam("appointmentId") Long appointmentId,
                                         @RequestParam("appointmentCode") String appointmentCode,
                                         @RequestParam("files") List<MultipartFile> files,
                                         @RequestParam("photoType") String photoType,
                                         @RequestParam("photographerId") Long photographerId,
                                         @RequestParam("photographerName") String photographerName,
                                         @RequestParam(value = "shootLocation", required = false) String shootLocation,
                                         @RequestParam(value = "gpsCoordinates", required = false) String gpsCoordinates,
                                         @RequestParam(value = "description", required = false) String description,
                                         @RequestParam(value = "damageLevel", required = false) String damageLevel,
                                         @RequestParam(value = "damageLocation", required = false) String damageLocation);

    /**
     * 处理损坏照片
     */
    @PostMapping("/photo/{id}/process")
    R<Boolean> processDamagePhoto(@PathVariable("id") Long photoId,
                                 @RequestParam("processStatus") String processStatus,
                                 @RequestParam(value = "processRemark", required = false) String processRemark);

    /**
     * 删除照片
     */
    @DeleteMapping("/photo/{id}")
    R<Boolean> deletePhoto(@PathVariable("id") Long photoId);

    /**
     * 根据预约ID查询照片列表
     */
    @GetMapping("/photo/appointment/{appointmentId}")
    R<List<CargoPhoto>> getPhotosByAppointmentId(@PathVariable("appointmentId") Long appointmentId);

    /**
     * 根据照片类型查询照片列表
     */
    @GetMapping("/photo/type/{photoType}")
    R<List<CargoPhoto>> getPhotosByType(@PathVariable("photoType") String photoType);

    /**
     * 统计各类型照片数量
     */
    @GetMapping("/photo/count/type")
    R<List<Object>> countPhotosByType();

    /**
     * 统计各损坏程度照片数量
     */
    @GetMapping("/photo/count/damage")
    R<List<Object>> countPhotosByDamageLevel();

    // ==================== 提货任务管理 ====================
    
    /**
     * 分页查询提货任务
     */
    @GetMapping("/task/page")
    R<PageResponse<PickupTask>> pageTask(@RequestParam("current") Integer current,
                                        @RequestParam("size") Integer size,
                                        @RequestParam(value = "params", required = false) PickupTask params);

    /**
     * 根据ID查询提货任务
     */
    @GetMapping("/task/{id}")
    R<PickupTask> getTaskById(@PathVariable("id") Long id);

    /**
     * 创建提货任务
     */
    @PostMapping("/task")
    R<PickupTask> createTask(@RequestBody PickupTask task);

    /**
     * 更新提货任务
     */
    @PutMapping("/task")
    R<PickupTask> updateTask(@RequestBody PickupTask task);

    /**
     * 删除提货任务
     */
    @DeleteMapping("/task/{id}")
    R<Boolean> deleteTask(@PathVariable("id") Long id);

    /**
     * 分配任务给司机
     */
    @PostMapping("/task/{id}/assign")
    R<Boolean> assignTask(@PathVariable("id") Long id,
                         @RequestParam("driverId") Long driverId,
                         @RequestParam("vehicleId") Long vehicleId);

    /**
     * 司机接受任务
     */
    @PostMapping("/task/{id}/accept")
    R<Boolean> acceptTask(@PathVariable("id") Long id, @RequestParam("driverId") Long driverId);

    /**
     * 司机开始任务
     */
    @PostMapping("/task/{id}/start")
    R<Boolean> startTask(@PathVariable("id") Long id, @RequestParam("driverId") Long driverId);

    /**
     * 司机完成任务
     */
    @PostMapping("/task/{id}/complete")
    R<Boolean> completeTask(@PathVariable("id") Long id,
                           @RequestParam("driverId") Long driverId,
                           @RequestParam("actualArrivalTime") LocalDateTime actualArrivalTime);

    /**
     * 取消任务
     */
    @PostMapping("/task/{id}/cancel")
    R<Boolean> cancelTask(@PathVariable("id") Long id, @RequestParam("reason") String reason);

    /**
     * 推送任务到司机APP
     */
    @PostMapping("/task/{id}/push")
    R<Boolean> pushTaskToDriver(@PathVariable("id") Long id);

    /**
     * 批量推送任务
     */
    @PostMapping("/task/batch-push")
    R<Boolean> batchPushTasks(@RequestBody List<Long> taskIds);

    /**
     * 重试推送失败的任务
     */
    @PostMapping("/task/retry-failed-push")
    R<Boolean> retryFailedPushTasks();

    /**
     * 根据司机ID查询任务列表
     */
    @GetMapping("/task/driver/{driverId}")
    R<List<PickupTask>> getTasksByDriverId(@PathVariable("driverId") Long driverId);

    /**
     * 根据任务状态查询任务列表
     */
    @GetMapping("/task/status/{status}")
    R<List<PickupTask>> getTasksByStatus(@PathVariable("status") String status);

    /**
     * 根据任务编号查询
     */
    @GetMapping("/task/code/{taskCode}")
    R<PickupTask> getTaskByCode(@PathVariable("taskCode") String taskCode);

    /**
     * 统计各状态任务数量
     */
    @GetMapping("/task/count/status")
    R<List<Object>> countTasksByStatus();

    /**
     * 统计各优先级任务数量
     */
    @GetMapping("/task/count/priority")
    R<List<Object>> countTasksByPriority();

    /**
     * 获取推送失败的任务
     */
    @GetMapping("/task/failed-push")
    R<List<PickupTask>> getFailedPushTasks();
}
