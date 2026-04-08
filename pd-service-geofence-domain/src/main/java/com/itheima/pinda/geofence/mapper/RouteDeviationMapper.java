package com.itheima.pinda.geofence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.geofence.entity.RouteDeviation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 路线偏离Mapper接口
 */
@Mapper
public interface RouteDeviationMapper extends BaseMapper<RouteDeviation> {

    /**
     * 分页查询路线偏离列表
     */
    IPage<RouteDeviation> selectDeviationPage(Page<RouteDeviation> page, @Param("taskId") Long taskId,
                                             @Param("vehicleId") Long vehicleId, @Param("driverId") Long driverId,
                                             @Param("deviationType") String deviationType, @Param("severity") String severity,
                                             @Param("status") String status, @Param("startTime") LocalDateTime startTime,
                                             @Param("endTime") LocalDateTime endTime);

    /**
     * 根据任务ID查询偏离记录
     */
    List<RouteDeviation> selectByTaskId(@Param("taskId") Long taskId);

    /**
     * 根据车辆ID查询偏离记录
     */
    List<RouteDeviation> selectByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询偏离记录
     */
    List<RouteDeviation> selectByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据偏离事件编码查询
     */
    RouteDeviation selectByDeviationCode(@Param("deviationCode") String deviationCode);

    /**
     * 查询活跃的偏离事件
     */
    List<RouteDeviation> selectActiveDeviations();

    /**
     * 查询待处理的通知事件
     */
    List<RouteDeviation> selectPendingNotificationDeviations();

    /**
     * 统计偏离事件数量
     */
    int countDeviations(@Param("taskId") Long taskId, @Param("deviationType") String deviationType,
                       @Param("severity") String severity, @Param("startTime") LocalDateTime startTime,
                       @Param("endTime") LocalDateTime endTime);

    /**
     * 批量更新偏离事件状态
     */
    int updateBatchStatus(@Param("ids") List<Long> ids, @Param("status") String status);

    /**
     * 更新偏离事件为已解决
     */
    int updateToResolved(@Param("id") Long id, @Param("recoveryTime") LocalDateTime recoveryTime,
                        @Param("duration") Integer duration);
}
