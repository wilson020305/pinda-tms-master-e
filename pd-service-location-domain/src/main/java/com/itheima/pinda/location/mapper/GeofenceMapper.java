package com.itheima.pinda.location.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.location.entity.Geofence;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地理围栏Mapper接口
 */
@Mapper
public interface GeofenceMapper extends BaseMapper<Geofence> {

    /**
     * 分页查询地理围栏
     *
     * @param page 分页参数
     * @param name 围栏名称
     * @param type 围栏类型
     * @param status 状态
     * @return 分页结果
     */
    IPage<Geofence> selectGeofencePage(Page<Geofence> page,
                                       @Param("name") String name,
                                       @Param("type") String type,
                                       @Param("status") String status);

    /**
     * 根据地点ID查询围栏列表
     *
     * @param locationId 地点ID
     * @return 围栏列表
     */
    List<Geofence> selectByLocationId(@Param("locationId") Long locationId);

    /**
     * 根据坐标点查询包含该点的围栏
     *
     * @param longitude 经度
     * @param latitude  纬度
     * @return 围栏列表
     */
    List<Geofence> selectByCoordinate(@Param("longitude") Double longitude,
                                     @Param("latitude") Double latitude);

    /**
     * 查询启用的围栏列表
     *
     * @return 围栏列表
     */
    List<Geofence> selectEnabledGeofences();
}
