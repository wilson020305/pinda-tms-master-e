package com.itheima.pinda.location.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.location.dto.LocationQueryDTO;
import com.itheima.pinda.location.entity.Location;
import com.itheima.pinda.location.mapper.LocationMapper;
import com.itheima.pinda.location.service.ILocationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * 地点信息服务实现类
 */
@Slf4j
@Service
@Transactional(readOnly = true)
public class LocationServiceImpl extends ServiceImpl<LocationMapper, Location> implements ILocationService {

    @Override
    public IPage<Location> selectLocationPage(Page<Location> page, String name, String type, 
                                             String province, String city, String status) {
        return baseMapper.selectLocationPage(page, name, type, province, city, status);
    }

    @Override
    public List<Location> selectByCustomerId(Long customerId) {
        return baseMapper.selectByCustomerId(customerId);
    }

    @Override
    public List<Location> selectByWarehouseId(Long warehouseId) {
        return baseMapper.selectByWarehouseId(warehouseId);
    }

    @Override
    public List<Location> selectByCoordinateRange(Double minLongitude, Double maxLongitude, 
                                                 Double minLatitude, Double maxLatitude) {
        return baseMapper.selectByCoordinateRange(minLongitude, maxLongitude, minLatitude, maxLatitude);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveLocation(Location location) {
        // 设置默认状态
        if (location.getStatus() == null) {
            location.setStatus("ENABLED");
        }
        return save(location);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateLocation(Location location) {
        return updateById(location);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteLocation(Long id) {
        return removeById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(Long id, String status) {
        Location location = new Location();
        location.setId(id);
        location.setStatus(status);
        return updateById(location);
    }

    @Override
    public IPage<Location> selectLocationPageAdvanced(LocationQueryDTO queryDTO) {
        Page<Location> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());
        return baseMapper.selectLocationPageAdvanced(
            page,
            queryDTO.getKeyword(),
            queryDTO.getType(),
            queryDTO.getProvince(),
            queryDTO.getCity(),
            queryDTO.getDistrict(),
            queryDTO.getStatus(),
            queryDTO.getCenterLongitude(),
            queryDTO.getCenterLatitude(),
            queryDTO.getRadius(),
            queryDTO.getOrderBy(),
            queryDTO.getOrderDirection()
        );
    }

    @Override
    public List<Map<String, Object>> selectNearbyLocations(BigDecimal centerLongitude,
                                                           BigDecimal centerLatitude,
                                                           BigDecimal radius,
                                                           String type,
                                                           String status,
                                                           Integer limit) {
        return baseMapper.selectNearbyLocations(centerLongitude, centerLatitude, radius, type, status, limit);
    }

    @Override
    public List<Map<String, Object>> getLocationStatsByType() {
        return baseMapper.selectLocationStatsByType();
    }

    @Override
    public List<Map<String, Object>> getLocationStatsByProvince() {
        return baseMapper.selectLocationStatsByProvince();
    }

    @Override
    public List<Map<String, Object>> getLocationCoordinates(String type, String status) {
        return baseMapper.selectLocationCoordinates(type, status);
    }

    @Override
    public List<Location> searchLocationsByKeyword(String keyword, Integer limit) {
        if (!StringUtils.hasText(keyword)) {
            return new ArrayList<>();
        }
        return baseMapper.selectLocationsByKeyword(keyword, limit);
    }

    @Override
    public boolean checkLocationNameExists(String name, Long id) {
        if (!StringUtils.hasText(name)) {
            return false;
        }
        Integer count = baseMapper.checkLocationNameExists(name, id);
        return count != null && count > 0;
    }

    @Override
    public boolean checkCoordinateExists(BigDecimal longitude, BigDecimal latitude, Long id) {
        if (longitude == null || latitude == null) {
            return false;
        }
        Integer count = baseMapper.checkCoordinateExists(longitude, latitude, id);
        return count != null && count > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer batchUpdateStatus(List<Long> ids, String status) {
        if (ids == null || ids.isEmpty() || !StringUtils.hasText(status)) {
            return 0;
        }
        return baseMapper.batchUpdateStatus(ids, status);
    }

    @Override
    public Map<String, Object> getLocationUsageStats(Long locationId, Integer days) {
        if (locationId == null) {
            return new HashMap<>();
        }
        if (days == null || days <= 0) {
            days = 30; // 默认30天
        }
        return baseMapper.selectLocationUsageStats(locationId, days);
    }

    @Override
    public BigDecimal calculateDistance(BigDecimal lon1, BigDecimal lat1, BigDecimal lon2, BigDecimal lat2) {
        if (lon1 == null || lat1 == null || lon2 == null || lat2 == null) {
            return BigDecimal.ZERO;
        }

        // 使用Haversine公式计算两点间距离
        double earthRadius = 6371; // 地球半径（公里）

        double lat1Rad = Math.toRadians(lat1.doubleValue());
        double lat2Rad = Math.toRadians(lat2.doubleValue());
        double deltaLatRad = Math.toRadians(lat2.subtract(lat1).doubleValue());
        double deltaLonRad = Math.toRadians(lon2.subtract(lon1).doubleValue());

        double a = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2) +
                   Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                   Math.sin(deltaLonRad / 2) * Math.sin(deltaLonRad / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = earthRadius * c;

        return BigDecimal.valueOf(distance).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public Map<String, Object> validateLocation(Location location) {
        Map<String, Object> result = new HashMap<>();
        result.put("valid", true);
        result.put("errors", new ArrayList<>());

        if (location == null) {
            result.put("valid", false);
            result.put("errors", Arrays.asList("地点信息不能为空"));
            return result;
        }

        List<String> errors = new ArrayList<>();

        // 验证必填字段
        if (!StringUtils.hasText(location.getName())) {
            errors.add("地点名称不能为空");
        }

        if (!StringUtils.hasText(location.getType())) {
            errors.add("地点类型不能为空");
        }

        if (location.getLongitude() == null || location.getLatitude() == null) {
            errors.add("经纬度坐标不能为空");
        }

        // 验证坐标范围
        if (location.getLongitude() != null) {
            if (location.getLongitude().compareTo(new BigDecimal("-180")) < 0 ||
                location.getLongitude().compareTo(new BigDecimal("180")) > 0) {
                errors.add("经度必须在-180到180之间");
            }
        }

        if (location.getLatitude() != null) {
            if (location.getLatitude().compareTo(new BigDecimal("-90")) < 0 ||
                location.getLatitude().compareTo(new BigDecimal("90")) > 0) {
                errors.add("纬度必须在-90到90之间");
            }
        }

        // 验证名称唯一性
        if (StringUtils.hasText(location.getName())) {
            if (checkLocationNameExists(location.getName(), location.getId())) {
                errors.add("地点名称已存在");
            }
        }

        // 验证坐标唯一性
        if (location.getLongitude() != null && location.getLatitude() != null) {
            if (checkCoordinateExists(location.getLongitude(), location.getLatitude(), location.getId())) {
                errors.add("该坐标位置已存在地点");
            }
        }

        result.put("valid", errors.isEmpty());
        result.put("errors", errors);
        return result;
    }

    @Override
    public Map<String, Object> getLocationDetail(Long id) {
        Map<String, Object> result = new HashMap<>();

        if (id == null) {
            return result;
        }

        // 获取基本信息
        Location location = getById(id);
        if (location == null) {
            return result;
        }

        result.put("location", location);

        // 获取使用统计
        Map<String, Object> usageStats = getLocationUsageStats(id, 30);
        result.put("usageStats", usageStats);

        // 获取附近地点
        if (location.getLongitude() != null && location.getLatitude() != null) {
            List<Map<String, Object>> nearbyLocations = selectNearbyLocations(
                location.getLongitude(),
                location.getLatitude(),
                new BigDecimal("10"), // 10公里范围
                null,
                "ACTIVE",
                5 // 最多5个
            );
            result.put("nearbyLocations", nearbyLocations);
        }

        return result;
    }
}
