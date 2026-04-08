package com.itheima.pinda.pickup.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.pickup.entity.PickupAppointment;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货预约Service接口
 */
public interface IPickupAppointmentService extends IService<PickupAppointment> {

    /**
     * 分页查询提货预约
     */
    IPage<PickupAppointment> page(Page<PickupAppointment> page, PickupAppointment params);

    /**
     * 创建提货预约
     */
    PickupAppointment createAppointment(PickupAppointment appointment);

    /**
     * 更新提货预约
     */
    PickupAppointment updateAppointment(PickupAppointment appointment);

    /**
     * 取消提货预约
     */
    boolean cancelAppointment(Long id, String reason);

    /**
     * 确认提货预约
     */
    boolean confirmAppointment(Long id, Long driverId, Long vehicleId);

    /**
     * 完成提货预约
     */
    boolean completeAppointment(Long id, LocalDateTime actualPickupTime);

    /**
     * 根据客户ID查询预约列表
     */
    List<PickupAppointment> getByCustomerId(Long customerId);

    /**
     * 根据司机ID查询预约列表
     */
    List<PickupAppointment> getByDriverId(Long driverId);

    /**
     * 根据状态查询预约列表
     */
    List<PickupAppointment> getByStatus(String status);

    /**
     * 根据时间范围查询预约列表
     */
    List<PickupAppointment> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 根据预约编号查询
     */
    PickupAppointment getByAppointmentCode(String appointmentCode);

    /**
     * 生成预约编号
     */
    String generateAppointmentCode();

    /**
     * 统计各状态预约数量
     */
    List<Object> countByStatus();

    /**
     * 统计客户预约数量
     */
    List<Object> countByCustomer(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 检查时间冲突
     */
    boolean checkTimeConflict(Long customerId, LocalDateTime appointmentTime, Long excludeId);
}
