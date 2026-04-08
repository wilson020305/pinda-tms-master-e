package com.itheima.pinda.pickup.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.pickup.entity.PickupConfirmation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提货确认Mapper
 */
@Mapper
public interface PickupConfirmationMapper extends BaseMapper<PickupConfirmation> {

    /**
     * 分页查询提货确认
     */
    IPage<PickupConfirmation> selectPage(Page<PickupConfirmation> page, @Param("params") PickupConfirmation params);

    /**
     * 根据预约ID查询确认记录
     */
    List<PickupConfirmation> selectByAppointmentId(@Param("appointmentId") Long appointmentId);

    /**
     * 根据确认人ID查询确认记录
     */
    List<PickupConfirmation> selectByConfirmUserId(@Param("confirmUserId") Long confirmUserId);

    /**
     * 根据确认类型查询确认记录
     */
    List<PickupConfirmation> selectByConfirmType(@Param("confirmType") String confirmType);

    /**
     * 根据状态查询确认记录
     */
    List<PickupConfirmation> selectByStatus(@Param("status") String status);

    /**
     * 根据时间范围查询确认记录
     */
    List<PickupConfirmation> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                              @Param("endTime") LocalDateTime endTime);

    /**
     * 统计各状态确认数量
     */
    List<Object> countByStatus();

    /**
     * 统计确认人确认数量
     */
    List<Object> countByConfirmUser(@Param("startDate") LocalDateTime startDate, 
                                   @Param("endDate") LocalDateTime endDate);
}
