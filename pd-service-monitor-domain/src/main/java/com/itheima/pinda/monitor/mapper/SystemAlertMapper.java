package com.itheima.pinda.monitor.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.monitor.entity.SystemAlert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 系统告警Mapper接口
 */
@Mapper
public interface SystemAlertMapper extends BaseMapper<SystemAlert> {

    /**
     * 根据告警类型查询告警列表
     */
    List<SystemAlert> selectByAlertType(@Param("alertType") String alertType);

    /**
     * 根据告警级别查询告警列表
     */
    List<SystemAlert> selectByAlertLevel(@Param("alertLevel") Integer alertLevel);

    /**
     * 根据状态查询告警列表
     */
    List<SystemAlert> selectByStatus(@Param("status") Integer status);

    /**
     * 根据时间范围查询告警列表
     */
    List<SystemAlert> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                       @Param("endTime") LocalDateTime endTime);

    /**
     * 统计告警数量
     */
    Map<String, Object> countAlerts(@Param("startTime") LocalDateTime startTime, 
                                   @Param("endTime") LocalDateTime endTime);

    /**
     * 查询未处理的告警
     */
    List<SystemAlert> selectUnhandledAlerts();

    /**
     * 批量更新告警状态
     */
    int batchUpdateStatus(@Param("ids") List<Long> ids, @Param("status") Integer status);
}
