package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.common.entity.PageResponse;
import com.itheima.pinda.common.entity.R;
import com.itheima.pinda.pickup.entity.CargoPhoto;
import com.itheima.pinda.pickup.entity.PickupAppointment;
import com.itheima.pinda.pickup.entity.PickupConfirmation;
import com.itheima.pinda.pickup.entity.PickupTask;
import com.itheima.pinda.pickup.service.ICargoPhotoService;
import com.itheima.pinda.pickup.service.IPickupAppointmentService;
import com.itheima.pinda.pickup.service.IPickupConfirmationService;
import com.itheima.pinda.pickup.service.IPickupTaskService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货管理控制器
 */
@Slf4j
@RestController
@RequestMapping("/pickup")
@Api(tags = "提货管理")
public class PickupController {

    @Autowired
    private IPickupAppointmentService appointmentService;

    @Autowired
    private IPickupConfirmationService confirmationService;

    @Autowired
    private ICargoPhotoService photoService;

    @Autowired
    private IPickupTaskService taskService;

    // ==================== 提货预约管理 ====================

    @ApiOperation("分页查询提货预约")
    @GetMapping("/appointment/page")
    public R<PageResponse<PickupAppointment>> pageAppointment(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            PickupAppointment params) {
        Page<PickupAppointment> page = new Page<>(current, size);
        IPage<PickupAppointment> result = appointmentService.page(page, params);
        return R.success(PageResponse.<PickupAppointment>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .current(result.getCurrent())
                .size(result.getSize())
                .build());
    }

    @ApiOperation("根据ID查询提货预约")
    @GetMapping("/appointment/{id}")
    public R<PickupAppointment> getAppointmentById(@PathVariable Long id) {
        PickupAppointment appointment = appointmentService.getById(id);
        return R.success(appointment);
    }

    @ApiOperation("创建提货预约")
    @PostMapping("/appointment")
    public R<PickupAppointment> createAppointment(@Valid @RequestBody PickupAppointment appointment) {
        PickupAppointment result = appointmentService.createAppointment(appointment);
        return R.success(result);
    }

    @ApiOperation("更新提货预约")
    @PutMapping("/appointment")
    public R<PickupAppointment> updateAppointment(@Valid @RequestBody PickupAppointment appointment) {
        PickupAppointment result = appointmentService.updateAppointment(appointment);
        return R.success(result);
    }

    @ApiOperation("删除提货预约")
    @DeleteMapping("/appointment/{id}")
    public R<Boolean> deleteAppointment(@PathVariable Long id) {
        boolean result = appointmentService.removeById(id);
        return R.success(result);
    }

    @ApiOperation("取消提货预约")
    @PostMapping("/appointment/{id}/cancel")
    public R<Boolean> cancelAppointment(@PathVariable Long id, @RequestParam String reason) {
        boolean result = appointmentService.cancelAppointment(id, reason);
        return R.success(result);
    }

    @ApiOperation("确认提货预约")
    @PostMapping("/appointment/{id}/confirm")
    public R<Boolean> confirmAppointment(@PathVariable Long id,
                                        @RequestParam Long driverId,
                                        @RequestParam Long vehicleId) {
        boolean result = appointmentService.confirmAppointment(id, driverId, vehicleId);
        return R.success(result);
    }

    @ApiOperation("完成提货预约")
    @PostMapping("/appointment/{id}/complete")
    public R<Boolean> completeAppointment(@PathVariable Long id,
                                         @RequestParam LocalDateTime actualPickupTime) {
        boolean result = appointmentService.completeAppointment(id, actualPickupTime);
        return R.success(result);
    }

    @ApiOperation("根据客户ID查询预约列表")
    @GetMapping("/appointment/customer/{customerId}")
    public R<List<PickupAppointment>> getAppointmentsByCustomerId(@PathVariable Long customerId) {
        List<PickupAppointment> appointments = appointmentService.getByCustomerId(customerId);
        return R.success(appointments);
    }

    @ApiOperation("根据司机ID查询预约列表")
    @GetMapping("/appointment/driver/{driverId}")
    public R<List<PickupAppointment>> getAppointmentsByDriverId(@PathVariable Long driverId) {
        List<PickupAppointment> appointments = appointmentService.getByDriverId(driverId);
        return R.success(appointments);
    }

    @ApiOperation("根据状态查询预约列表")
    @GetMapping("/appointment/status/{status}")
    public R<List<PickupAppointment>> getAppointmentsByStatus(@PathVariable String status) {
        List<PickupAppointment> appointments = appointmentService.getByStatus(status);
        return R.success(appointments);
    }

    @ApiOperation("根据预约编号查询")
    @GetMapping("/appointment/code/{appointmentCode}")
    public R<PickupAppointment> getAppointmentByCode(@PathVariable String appointmentCode) {
        PickupAppointment appointment = appointmentService.getByAppointmentCode(appointmentCode);
        return R.success(appointment);
    }

    @ApiOperation("统计各状态预约数量")
    @GetMapping("/appointment/count/status")
    public R<List<Object>> countAppointmentsByStatus() {
        List<Object> result = appointmentService.countByStatus();
        return R.success(result);
    }

    @ApiOperation("统计客户预约数量")
    @GetMapping("/appointment/count/customer")
    public R<List<Object>> countAppointmentsByCustomer(@RequestParam LocalDateTime startDate,
                                                       @RequestParam LocalDateTime endDate) {
        List<Object> result = appointmentService.countByCustomer(startDate, endDate);
        return R.success(result);
    }

    // ==================== 提货确认管理 ====================

    @ApiOperation("分页查询提货确认")
    @GetMapping("/confirmation/page")
    public R<PageResponse<PickupConfirmation>> pageConfirmation(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            PickupConfirmation params) {
        Page<PickupConfirmation> page = new Page<>(current, size);
        IPage<PickupConfirmation> result = confirmationService.page(page, params);
        return R.success(PageResponse.<PickupConfirmation>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .current(result.getCurrent())
                .size(result.getSize())
                .build());
    }

    @ApiOperation("根据ID查询提货确认")
    @GetMapping("/confirmation/{id}")
    public R<PickupConfirmation> getConfirmationById(@PathVariable Long id) {
        PickupConfirmation confirmation = confirmationService.getById(id);
        return R.success(confirmation);
    }

    @ApiOperation("司机确认提货")
    @PostMapping("/confirmation/driver")
    public R<Boolean> driverConfirm(@RequestParam Long appointmentId,
                                   @RequestParam Long driverId,
                                   @RequestParam String driverName,
                                   @RequestParam LocalDateTime actualPickupTime,
                                   @RequestParam(required = false) Integer actualCargoQuantity,
                                   @RequestParam(required = false) Double actualCargoWeight,
                                   @RequestParam(required = false) Double actualCargoVolume,
                                   @RequestParam(required = false) String cargoStatus,
                                   @RequestParam(required = false) String damageDescription,
                                   @RequestParam(required = false) String confirmRemark) {
        boolean result = confirmationService.driverConfirm(appointmentId, driverId, driverName,
                actualPickupTime, actualCargoQuantity, actualCargoWeight, actualCargoVolume,
                cargoStatus, damageDescription, confirmRemark);
        return R.success(result);
    }

    @ApiOperation("客户确认提货")
    @PostMapping("/confirmation/customer")
    public R<Boolean> customerConfirm(@RequestParam Long appointmentId,
                                     @RequestParam Long customerId,
                                     @RequestParam String customerName,
                                     @RequestParam(required = false) String confirmRemark) {
        boolean result = confirmationService.customerConfirm(appointmentId, customerId, customerName, confirmRemark);
        return R.success(result);
    }

    @ApiOperation("拒绝提货")
    @PostMapping("/confirmation/reject")
    public R<Boolean> rejectPickup(@RequestParam Long appointmentId,
                                  @RequestParam Long userId,
                                  @RequestParam String userName,
                                  @RequestParam String confirmType,
                                  @RequestParam String rejectReason) {
        boolean result = confirmationService.rejectPickup(appointmentId, userId, userName, confirmType, rejectReason);
        return R.success(result);
    }

    @ApiOperation("根据预约ID查询确认记录")
    @GetMapping("/confirmation/appointment/{appointmentId}")
    public R<List<PickupConfirmation>> getConfirmationsByAppointmentId(@PathVariable Long appointmentId) {
        List<PickupConfirmation> confirmations = confirmationService.getByAppointmentId(appointmentId);
        return R.success(confirmations);
    }

    @ApiOperation("统计各状态确认数量")
    @GetMapping("/confirmation/count/status")
    public R<List<Object>> countConfirmationsByStatus() {
        List<Object> result = confirmationService.countByStatus();
        return R.success(result);
    }

    // ==================== 货物拍照管理 ====================

    @ApiOperation("分页查询货物照片")
    @GetMapping("/photo/page")
    public R<PageResponse<CargoPhoto>> pagePhoto(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            CargoPhoto params) {
        Page<CargoPhoto> page = new Page<>(current, size);
        IPage<CargoPhoto> result = photoService.page(page, params);
        return R.success(PageResponse.<CargoPhoto>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .current(result.getCurrent())
                .size(result.getSize())
                .build());
    }

    @ApiOperation("根据ID查询货物照片")
    @GetMapping("/photo/{id}")
    public R<CargoPhoto> getPhotoById(@PathVariable Long id) {
        CargoPhoto photo = photoService.getById(id);
        return R.success(photo);
    }

    @ApiOperation("上传货物照片")
    @PostMapping("/photo/upload")
    public R<CargoPhoto> uploadPhoto(@RequestParam Long appointmentId,
                                    @RequestParam String appointmentCode,
                                    @RequestParam("file") MultipartFile file,
                                    @RequestParam String photoType,
                                    @RequestParam Long photographerId,
                                    @RequestParam String photographerName,
                                    @RequestParam(required = false) String shootLocation,
                                    @RequestParam(required = false) String gpsCoordinates,
                                    @RequestParam(required = false) String description,
                                    @RequestParam(required = false) String damageLevel,
                                    @RequestParam(required = false) String damageLocation) {
        CargoPhoto photo = photoService.uploadPhoto(appointmentId, appointmentCode, file, photoType,
                photographerId, photographerName, shootLocation, gpsCoordinates, description,
                damageLevel, damageLocation);
        return R.success(photo);
    }

    @ApiOperation("批量上传照片")
    @PostMapping("/photo/batch-upload")
    public R<List<CargoPhoto>> batchUploadPhotos(@RequestParam Long appointmentId,
                                                @RequestParam String appointmentCode,
                                                @RequestParam("files") List<MultipartFile> files,
                                                @RequestParam String photoType,
                                                @RequestParam Long photographerId,
                                                @RequestParam String photographerName,
                                                @RequestParam(required = false) String shootLocation,
                                                @RequestParam(required = false) String gpsCoordinates,
                                                @RequestParam(required = false) String description,
                                                @RequestParam(required = false) String damageLevel,
                                                @RequestParam(required = false) String damageLocation) {
        List<CargoPhoto> photos = photoService.batchUploadPhotos(appointmentId, appointmentCode, files,
                photoType, photographerId, photographerName, shootLocation, gpsCoordinates,
                description, damageLevel, damageLocation);
        return R.success(photos);
    }

    @ApiOperation("处理损坏照片")
    @PostMapping("/photo/{id}/process")
    public R<Boolean> processDamagePhoto(@PathVariable Long id,
                                        @RequestParam String processStatus,
                                        @RequestParam(required = false) String processRemark) {
        boolean result = photoService.processDamagePhoto(id, processStatus, processRemark);
        return R.success(result);
    }

    @ApiOperation("删除照片")
    @DeleteMapping("/photo/{id}")
    public R<Boolean> deletePhoto(@PathVariable Long id) {
        boolean result = photoService.deletePhoto(id);
        return R.success(result);
    }

    @ApiOperation("根据预约ID查询照片列表")
    @GetMapping("/photo/appointment/{appointmentId}")
    public R<List<CargoPhoto>> getPhotosByAppointmentId(@PathVariable Long appointmentId) {
        List<CargoPhoto> photos = photoService.getByAppointmentId(appointmentId);
        return R.success(photos);
    }

    @ApiOperation("根据照片类型查询照片列表")
    @GetMapping("/photo/type/{photoType}")
    public R<List<CargoPhoto>> getPhotosByType(@PathVariable String photoType) {
        List<CargoPhoto> photos = photoService.getByPhotoType(photoType);
        return R.success(photos);
    }

    @ApiOperation("统计各类型照片数量")
    @GetMapping("/photo/count/type")
    public R<List<Object>> countPhotosByType() {
        List<Object> result = photoService.countByPhotoType();
        return R.success(result);
    }

    @ApiOperation("统计各损坏程度照片数量")
    @GetMapping("/photo/count/damage")
    public R<List<Object>> countPhotosByDamageLevel() {
        List<Object> result = photoService.countByDamageLevel();
        return R.success(result);
    }

    // ==================== 提货任务管理 ====================

    @ApiOperation("分页查询提货任务")
    @GetMapping("/task/page")
    public R<PageResponse<PickupTask>> pageTask(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            PickupTask params) {
        Page<PickupTask> page = new Page<>(current, size);
        IPage<PickupTask> result = taskService.page(page, params);
        return R.success(PageResponse.<PickupTask>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .current(result.getCurrent())
                .size(result.getSize())
                .build());
    }

    @ApiOperation("根据ID查询提货任务")
    @GetMapping("/task/{id}")
    public R<PickupTask> getTaskById(@PathVariable Long id) {
        PickupTask task = taskService.getById(id);
        return R.success(task);
    }

    @ApiOperation("创建提货任务")
    @PostMapping("/task")
    public R<PickupTask> createTask(@Valid @RequestBody PickupTask task) {
        PickupTask result = taskService.createTask(task);
        return R.success(result);
    }

    @ApiOperation("更新提货任务")
    @PutMapping("/task")
    public R<PickupTask> updateTask(@Valid @RequestBody PickupTask task) {
        PickupTask result = taskService.updateTask(task);
        return R.success(result);
    }

    @ApiOperation("删除提货任务")
    @DeleteMapping("/task/{id}")
    public R<Boolean> deleteTask(@PathVariable Long id) {
        boolean result = taskService.removeById(id);
        return R.success(result);
    }

    @ApiOperation("分配任务给司机")
    @PostMapping("/task/{id}/assign")
    public R<Boolean> assignTask(@PathVariable Long id,
                                @RequestParam Long driverId,
                                @RequestParam Long vehicleId) {
        boolean result = taskService.assignTask(id, driverId, vehicleId);
        return R.success(result);
    }

    @ApiOperation("司机接受任务")
    @PostMapping("/task/{id}/accept")
    public R<Boolean> acceptTask(@PathVariable Long id, @RequestParam Long driverId) {
        boolean result = taskService.acceptTask(id, driverId);
        return R.success(result);
    }

    @ApiOperation("司机开始任务")
    @PostMapping("/task/{id}/start")
    public R<Boolean> startTask(@PathVariable Long id, @RequestParam Long driverId) {
        boolean result = taskService.startTask(id, driverId);
        return R.success(result);
    }

    @ApiOperation("司机完成任务")
    @PostMapping("/task/{id}/complete")
    public R<Boolean> completeTask(@PathVariable Long id,
                                  @RequestParam Long driverId,
                                  @RequestParam LocalDateTime actualArrivalTime) {
        boolean result = taskService.completeTask(id, driverId, actualArrivalTime);
        return R.success(result);
    }

    @ApiOperation("取消任务")
    @PostMapping("/task/{id}/cancel")
    public R<Boolean> cancelTask(@PathVariable Long id, @RequestParam String reason) {
        boolean result = taskService.cancelTask(id, reason);
        return R.success(result);
    }

    @ApiOperation("推送任务到司机APP")
    @PostMapping("/task/{id}/push")
    public R<Boolean> pushTaskToDriver(@PathVariable Long id) {
        boolean result = taskService.pushTaskToDriver(id);
        return R.success(result);
    }

    @ApiOperation("批量推送任务")
    @PostMapping("/task/batch-push")
    public R<Boolean> batchPushTasks(@RequestBody List<Long> taskIds) {
        boolean result = taskService.batchPushTasks(taskIds);
        return R.success(result);
    }

    @ApiOperation("重试推送失败的任务")
    @PostMapping("/task/retry-failed-push")
    public R<Boolean> retryFailedPushTasks() {
        boolean result = taskService.retryFailedPushTasks();
        return R.success(result);
    }

    @ApiOperation("根据司机ID查询任务列表")
    @GetMapping("/task/driver/{driverId}")
    public R<List<PickupTask>> getTasksByDriverId(@PathVariable Long driverId) {
        List<PickupTask> tasks = taskService.getByDriverId(driverId);
        return R.success(tasks);
    }

    @ApiOperation("根据任务状态查询任务列表")
    @GetMapping("/task/status/{status}")
    public R<List<PickupTask>> getTasksByStatus(@PathVariable String status) {
        List<PickupTask> tasks = taskService.getByStatus(status);
        return R.success(tasks);
    }

    @ApiOperation("根据任务编号查询")
    @GetMapping("/task/code/{taskCode}")
    public R<PickupTask> getTaskByCode(@PathVariable String taskCode) {
        PickupTask task = taskService.getByTaskCode(taskCode);
        return R.success(task);
    }

    @ApiOperation("统计各状态任务数量")
    @GetMapping("/task/count/status")
    public R<List<Object>> countTasksByStatus() {
        List<Object> result = taskService.countByStatus();
        return R.success(result);
    }

    @ApiOperation("统计各优先级任务数量")
    @GetMapping("/task/count/priority")
    public R<List<Object>> countTasksByPriority() {
        List<Object> result = taskService.countByPriority();
        return R.success(result);
    }

    @ApiOperation("获取推送失败的任务")
    @GetMapping("/task/failed-push")
    public R<List<PickupTask>> getFailedPushTasks() {
        List<PickupTask> tasks = taskService.getFailedPushTasks();
        return R.success(tasks);
    }
}
