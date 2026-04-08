package com.itheima.pinda.geofence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.geofence.entity.Geofence;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地理围栏Mapper接口
 */
@Mapper
public interface GeofenceMapper extends BaseMapper<Geofence> {

    /**
     * 分页查询围栏列表
     */
    IPage<Geofence> selectGeofencePage(Page<Geofence> page, @Param("geofenceName") String geofenceName,
                                      @Param("geofenceType") String geofenceType,
                                      @Param("monitorStatus") String monitorStatus);

    /**
     * 根据车辆ID查询关联的围栏
     */
    List<Geofence> selectByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询关联的围栏
     */
    List<Geofence> selectByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据任务ID查询关联的围栏
     */
    List<Geofence> selectByTaskId(@Param("taskId") Long taskId);

    /**
     * 根据坐标查询附近的围栏
     */
    List<Geofence> selectNearbyGeofences(@Param("latitude") Double latitude,
                                        @Param("longitude") Double longitude,
                                        @Param("radius") Double radius);

    /**
     * 根据围栏编码查询
     */
    Geofence selectByGeofenceCode(@Param("geofenceCode") String geofenceCode);

    /**
     * 查询启用的围栏列表
     */
    List<Geofence> selectEnabledGeofences();

    /**
     * 批量更新围栏状态
     */
    int updateBatchStatus(@Param("ids") List<Long> ids, @Param("monitorStatus") String monitorStatus);
}
