package com.itheima.pinda.pickup.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.pickup.entity.PickupAppointment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货预约Mapper
 */
@Mapper
public interface PickupAppointmentMapper extends BaseMapper<PickupAppointment> {

    /**
     * 分页查询提货预约
     */
    IPage<PickupAppointment> selectPage(Page<PickupAppointment> page, @Param("params") PickupAppointment params);

    /**
     * 根据客户ID查询预约列表
     */
    List<PickupAppointment> selectByCustomerId(@Param("customerId") Long customerId);

    /**
     * 根据司机ID查询预约列表
     */
    List<PickupAppointment> selectByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据状态查询预约列表
     */
    List<PickupAppointment> selectByStatus(@Param("status") String status);

    /**
     * 根据时间范围查询预约列表
     */
    List<PickupAppointment> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                             @Param("endTime") LocalDateTime endTime);

    /**
     * 根据预约编号查询
     */
    PickupAppointment selectByAppointmentCode(@Param("appointmentCode") String appointmentCode);

    /**
     * 统计各状态预约数量
     */
    List<Object> countByStatus();

    /**
     * 统计客户预约数量
     */
    List<Object> countByCustomer(@Param("startDate") LocalDateTime startDate, 
                                @Param("endDate") LocalDateTime endDate);
}
