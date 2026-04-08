package com.itheima.pinda.pickup.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.pickup.entity.PickupConfirmation;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货确认Service接口
 */
public interface IPickupConfirmationService extends IService<PickupConfirmation> {

    /**
     * 分页查询提货确认
     */
    IPage<PickupConfirmation> page(Page<PickupConfirmation> page, PickupConfirmation params);

    /**
     * 创建提货确认
     */
    PickupConfirmation createConfirmation(PickupConfirmation confirmation);

    /**
     * 司机确认提货
     */
    boolean driverConfirm(Long appointmentId, Long driverId, String driverName, 
                         LocalDateTime actualPickupTime, Integer actualCargoQuantity, 
                         Double actualCargoWeight, Double actualCargoVolume, 
                         String cargoStatus, String damageDescription, String confirmRemark);

    /**
     * 客户确认提货
     */
    boolean customerConfirm(Long appointmentId, Long customerId, String customerName, 
                           String confirmRemark);

    /**
     * 拒绝提货
     */
    boolean rejectPickup(Long appointmentId, Long userId, String userName, 
                        String confirmType, String rejectReason);

    /**
     * 根据预约ID查询确认记录
     */
    List<PickupConfirmation> getByAppointmentId(Long appointmentId);

    /**
     * 根据确认人ID查询确认记录
     */
    List<PickupConfirmation> getByConfirmUserId(Long confirmUserId);

    /**
     * 根据确认类型查询确认记录
     */
    List<PickupConfirmation> getByConfirmType(String confirmType);

    /**
     * 根据状态查询确认记录
     */
    List<PickupConfirmation> getByStatus(String status);

    /**
     * 根据时间范围查询确认记录
     */
    List<PickupConfirmation> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 统计各状态确认数量
     */
    List<Object> countByStatus();

    /**
     * 统计确认人确认数量
     */
    List<Object> countByConfirmUser(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 检查是否已确认
     */
    boolean isConfirmed(Long appointmentId, String confirmType);
}
