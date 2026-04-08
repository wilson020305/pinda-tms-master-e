package com.itheima.pinda.geofence.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.geofence.entity.RouteDeviation;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 路线偏离Service接口
 */
public interface IRouteDeviationService extends IService<RouteDeviation> {

    /**
     * 分页查询路线偏离列表
     */
    IPage<RouteDeviation> getDeviationPage(Integer page, Integer size, Long taskId,
                                          Long vehicleId, Long driverId, String deviationType,
                                          String severity, String status, LocalDateTime startTime,
                                          LocalDateTime endTime);

    /**
     * 创建路线偏离事件
     */
    RouteDeviation createDeviation(RouteDeviation deviation);

    /**
     * 解决路线偏离事件
     */
    boolean resolveDeviation(Long deviationId, String driverExplanation, Long processUserId);

    /**
     * 忽略路线偏离事件
     */
    boolean ignoreDeviation(Long deviationId, String processRemark, Long processUserId);

    /**
     * 根据任务ID查询偏离记录
     */
    List<RouteDeviation> getDeviationsByTaskId(Long taskId);

    /**
     * 根据车辆ID查询偏离记录
     */
    List<RouteDeviation> getDeviationsByVehicleId(Long vehicleId);

    /**
     * 根据司机ID查询偏离记录
     */
    List<RouteDeviation> getDeviationsByDriverId(Long driverId);

    /**
     * 查询活跃的偏离事件
     */
    List<RouteDeviation> getActiveDeviations();

    /**
     * 查询待处理的通知事件
     */
    List<RouteDeviation> getPendingNotificationDeviations();

    /**
     * 统计偏离事件数量
     */
    int countDeviations(Long taskId, String deviationType, String severity,
                       LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 批量更新偏离事件状态
     */
    boolean updateBatchStatus(List<Long> ids, String status);

    /**
     * 生成偏离事件编码
     */
    String generateDeviationCode();

    /**
     * 检查路线偏离
     */
    boolean checkRouteDeviation(Long taskId, Long vehicleId, Double latitude, Double longitude);

    /**
     * 计算偏离距离
     */
    Double calculateDeviationDistance(Double latitude, Double longitude, String plannedRouteCoordinates);

    /**
     * 计算偏离角度
     */
    Double calculateDeviationAngle(Double latitude, Double longitude, String plannedRouteCoordinates);
}
