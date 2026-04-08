package com.itheima.pinda.geofence.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.geofence.entity.Geofence;
import com.itheima.pinda.geofence.mapper.GeofenceMapper;
import com.itheima.pinda.geofence.service.IGeofenceService;
import lombok.extern.slf4j.Slf4j;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 地理围栏Service实现类
 */
@Slf4j
@Service
public class GeofenceServiceImpl extends ServiceImpl<GeofenceMapper, Geofence> implements IGeofenceService {

    private static final SpatialContext ctx = SpatialContext.GEO;

    @Override
    public IPage<Geofence> getGeofencePage(Integer page, Integer size, String geofenceName,
                                          String geofenceType, String monitorStatus) {
        Page<Geofence> pageParam = new Page<>(page, size);
        return baseMapper.selectGeofencePage(pageParam, geofenceName, geofenceType, monitorStatus);
    }

    @Override
    public Geofence createGeofence(Geofence geofence) {
        // 生成围栏编码
        geofence.setGeofenceCode(generateGeofenceCode());
        geofence.setCreateTime(LocalDateTime.now());
        geofence.setUpdateTime(LocalDateTime.now());
        
        // 设置默认值
        if (StringUtils.isEmpty(geofence.getMonitorStatus())) {
            geofence.setMonitorStatus("ENABLED");
        }
        
        save(geofence);
        return geofence;
    }

    @Override
    public Geofence updateGeofence(Geofence geofence) {
        geofence.setUpdateTime(LocalDateTime.now());
        updateById(geofence);
        return geofence;
    }

    @Override
    public boolean deleteGeofence(Long id) {
        return removeById(id);
    }

    @Override
    public boolean enableGeofence(Long id) {
        Geofence geofence = new Geofence();
        geofence.setId(id);
        geofence.setMonitorStatus("ENABLED");
        geofence.setUpdateTime(LocalDateTime.now());
        return updateById(geofence);
    }

    @Override
    public boolean disableGeofence(Long id) {
        Geofence geofence = new Geofence();
        geofence.setId(id);
        geofence.setMonitorStatus("DISABLED");
        geofence.setUpdateTime(LocalDateTime.now());
        return updateById(geofence);
    }

    @Override
    public List<Geofence> getGeofencesByVehicleId(Long vehicleId) {
        return baseMapper.selectByVehicleId(vehicleId);
    }

    @Override
    public List<Geofence> getGeofencesByDriverId(Long driverId) {
        return baseMapper.selectByDriverId(driverId);
    }

    @Override
    public List<Geofence> getGeofencesByTaskId(Long taskId) {
        return baseMapper.selectByTaskId(taskId);
    }

    @Override
    public List<Geofence> getNearbyGeofences(Double latitude, Double longitude, Double radius) {
        return baseMapper.selectNearbyGeofences(latitude, longitude, radius);
    }

    @Override
    public boolean isPointInGeofence(Double latitude, Double longitude, Geofence geofence) {
        if (latitude == null || longitude == null || geofence == null) {
            return false;
        }

        Point point = ctx.getShapeFactory().pointLatLon(latitude, longitude);

        switch (geofence.getGeofenceType()) {
            case "CIRCLE":
                return isPointInCircle(point, geofence);
            case "POLYGON":
                return isPointInPolygon(point, geofence);
            case "ROUTE":
                return isPointInRoute(point, geofence);
            default:
                return false;
        }
    }

    @Override
    public boolean updateBatchStatus(List<Long> ids, String monitorStatus) {
        return baseMapper.updateBatchStatus(ids, monitorStatus) > 0;
    }

    @Override
    public String generateGeofenceCode() {
        return "GF" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
    }

    /**
     * 检查点是否在圆形围栏内
     */
    private boolean isPointInCircle(Point point, Geofence geofence) {
        if (geofence.getCenterLatitude() == null || geofence.getCenterLongitude() == null || 
            geofence.getRadius() == null) {
            return false;
        }

        Point center = ctx.getShapeFactory().pointLatLon(geofence.getCenterLatitude(), geofence.getCenterLongitude());
        Circle circle = ctx.getShapeFactory().circle(center, geofence.getRadius() * DistanceUtils.KM_TO_DEG);
        
        return circle.contains(point);
    }

    /**
     * 检查点是否在多边形围栏内
     */
    private boolean isPointInPolygon(Point point, Geofence geofence) {
        if (StringUtils.isEmpty(geofence.getPolygonCoordinates())) {
            return false;
        }

        try {
            // 这里需要解析JSON格式的多边形坐标点
            // 简化实现，实际需要根据具体的数据格式进行解析
            return false;
        } catch (Exception e) {
            log.error("解析多边形坐标失败", e);
            return false;
        }
    }

    /**
     * 检查点是否在路线围栏内
     */
    private boolean isPointInRoute(Point point, Geofence geofence) {
        if (StringUtils.isEmpty(geofence.getRouteCoordinates()) || geofence.getRouteWidth() == null) {
            return false;
        }

        try {
            // 这里需要解析JSON格式的路线坐标点
            // 简化实现，实际需要根据具体的数据格式进行解析
            return false;
        } catch (Exception e) {
            log.error("解析路线坐标失败", e);
            return false;
        }
    }
}
