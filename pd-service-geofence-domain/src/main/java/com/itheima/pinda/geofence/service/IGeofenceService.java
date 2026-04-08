package com.itheima.pinda.geofence.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.geofence.entity.Geofence;

import java.util.List;

/**
 * 地理围栏Service接口
 */
public interface IGeofenceService extends IService<Geofence> {

    /**
     * 分页查询围栏列表
     */
    IPage<Geofence> getGeofencePage(Integer page, Integer size, String geofenceName,
                                   String geofenceType, String monitorStatus);

    /**
     * 创建围栏
     */
    Geofence createGeofence(Geofence geofence);

    /**
     * 更新围栏
     */
    Geofence updateGeofence(Geofence geofence);

    /**
     * 删除围栏
     */
    boolean deleteGeofence(Long id);

    /**
     * 启用围栏
     */
    boolean enableGeofence(Long id);

    /**
     * 禁用围栏
     */
    boolean disableGeofence(Long id);

    /**
     * 根据车辆ID查询关联的围栏
     */
    List<Geofence> getGeofencesByVehicleId(Long vehicleId);

    /**
     * 根据司机ID查询关联的围栏
     */
    List<Geofence> getGeofencesByDriverId(Long driverId);

    /**
     * 根据任务ID查询关联的围栏
     */
    List<Geofence> getGeofencesByTaskId(Long taskId);

    /**
     * 根据坐标查询附近的围栏
     */
    List<Geofence> getNearbyGeofences(Double latitude, Double longitude, Double radius);

    /**
     * 检查点是否在围栏内
     */
    boolean isPointInGeofence(Double latitude, Double longitude, Geofence geofence);

    /**
     * 批量更新围栏状态
     */
    boolean updateBatchStatus(List<Long> ids, String monitorStatus);

    /**
     * 生成围栏编码
     */
    String generateGeofenceCode();
}
