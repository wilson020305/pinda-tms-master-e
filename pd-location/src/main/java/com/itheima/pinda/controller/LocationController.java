package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.common.Result;
import com.itheima.pinda.location.dto.LocationQueryDTO;
import com.itheima.pinda.location.entity.Location;
import com.itheima.pinda.location.service.ILocationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 地点管理控制器 - 简化版本
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/location")
@Api(tags = "地点管理")
public class LocationController {

    @Autowired
    private ILocationService locationService;

    /**
     * 分页查询地点信息
     */
    @ApiOperation("分页查询地点信息")
    @GetMapping("/page")
    public List<Location> selectLocationPage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("地点名称") @RequestParam(required = false) String name,
            @ApiParam("地点类型") @RequestParam(required = false) String type,
            @ApiParam("省份") @RequestParam(required = false) String province,
            @ApiParam("城市") @RequestParam(required = false) String city,
            @ApiParam("状态") @RequestParam(required = false) String status) {

        Page<Location> page = new Page<>(current, size);
        IPage<Location> result = locationService.selectLocationPage(page, name, type, province, city, status);

        return result.getRecords();
    }

    /**
     * 根据ID查询地点信息
     */
    @ApiOperation("根据ID查询地点信息")
    @GetMapping("/{id}")
    public Location selectById(@ApiParam("地点ID") @PathVariable Long id) {
        return locationService.getById(id);
    }

    /**
     * 查询所有地点信息
     */
    @ApiOperation("查询所有地点信息")
    @GetMapping("/list")
    public List<Location> selectAll() {
        return locationService.list();
    }

    /**
     * 创建地点信息
     */
    @ApiOperation("创建地点信息")
    @PostMapping
    public Result<Location> createLocation(@Valid @RequestBody Location location) {
        try {
            log.info("创建地点信息: {}", location);
            boolean success = locationService.save(location);
            if (success) {
                return Result.success("地点创建成功", location);
            } else {
                return Result.error("地点创建失败");
            }
        } catch (Exception e) {
            log.error("创建地点信息失败", e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }

    /**
     * 更新地点信息
     */
    @ApiOperation("更新地点信息")
    @PutMapping("/{id}")
    public Result<Location> updateLocation(@ApiParam("地点ID") @PathVariable Long id,
                                         @Valid @RequestBody Location location) {
        try {
            log.info("更新地点信息: ID={}, 数据={}", id, location);
            location.setId(id);
            boolean success = locationService.updateById(location);
            if (success) {
                return Result.success("地点更新成功", location);
            } else {
                return Result.error("地点更新失败");
            }
        } catch (Exception e) {
            log.error("更新地点信息失败", e);
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除地点信息
     */
    @ApiOperation("删除地点信息")
    @DeleteMapping("/{id}")
    public Result<Boolean> deleteLocation(@ApiParam("地点ID") @PathVariable Long id) {
        try {
            log.info("删除地点信息: ID={}", id);
            boolean success = locationService.removeById(id);
            if (success) {
                return Result.success("地点删除成功", true);
            } else {
                return Result.error("地点删除失败");
            }
        } catch (Exception e) {
            log.error("删除地点信息失败", e);
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 更新地点状态
     */
    @ApiOperation("更新地点状态")
    @PutMapping("/{id}/status")
    public Result<Boolean> updateLocationStatus(@ApiParam("地点ID") @PathVariable Long id,
                                               @ApiParam("状态") @RequestParam String status) {
        try {
            log.info("更新地点状态: ID={}, 状态={}", id, status);
            Location location = new Location();
            location.setId(id);
            location.setStatus(status);
            boolean success = locationService.updateById(location);
            if (success) {
                return Result.success("状态更新成功", true);
            } else {
                return Result.error("状态更新失败");
            }
        } catch (Exception e) {
            log.error("更新地点状态失败", e);
            return Result.error("状态更新失败：" + e.getMessage());
        }
    }

    /**
     * 根据客户ID查询客户地址
     */
    @ApiOperation("根据客户ID查询客户地址")
    @GetMapping("/customer/{customerId}")
    public Result<List<Location>> getLocationsByCustomerId(@ApiParam("客户ID") @PathVariable Long customerId) {
        try {
            List<Location> locations = locationService.selectByCustomerId(customerId);
            return Result.success("查询成功", locations);
        } catch (Exception e) {
            log.error("根据客户ID查询地址失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据仓库ID查询配送点
     */
    @ApiOperation("根据仓库ID查询配送点")
    @GetMapping("/warehouse/{warehouseId}")
    public Result<List<Location>> getLocationsByWarehouseId(@ApiParam("仓库ID") @PathVariable Long warehouseId) {
        try {
            List<Location> locations = locationService.selectByWarehouseId(warehouseId);
            return Result.success("查询成功", locations);
        } catch (Exception e) {
            log.error("根据仓库ID查询配送点失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 高级分页查询地点信息
     */
    @ApiOperation("高级分页查询地点信息")
    @PostMapping("/page/advanced")
    public Result<IPage<Location>> getLocationPageAdvanced(@Valid @RequestBody LocationQueryDTO queryDTO) {
        try {
            log.info("高级分页查询地点信息，参数：{}", queryDTO);
            IPage<Location> result = locationService.selectLocationPageAdvanced(queryDTO);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("高级分页查询地点信息失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 查询附近地点
     */
    @ApiOperation("查询附近地点")
    @GetMapping("/nearby")
    public Result<List<Map<String, Object>>> getNearbyLocations(
            @ApiParam("中心点经度") @RequestParam BigDecimal longitude,
            @ApiParam("中心点纬度") @RequestParam BigDecimal latitude,
            @ApiParam("搜索半径（公里）") @RequestParam(defaultValue = "10") BigDecimal radius,
            @ApiParam("地点类型") @RequestParam(required = false) String type,
            @ApiParam("状态") @RequestParam(defaultValue = "ACTIVE") String status,
            @ApiParam("限制数量") @RequestParam(defaultValue = "20") Integer limit) {
        try {
            log.info("查询附近地点，经度：{}，纬度：{}，半径：{}km", longitude, latitude, radius);
            List<Map<String, Object>> result = locationService.selectNearbyLocations(
                longitude, latitude, radius, type, status, limit);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("查询附近地点失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据关键词搜索地点
     */
    @ApiOperation("根据关键词搜索地点")
    @GetMapping("/search")
    public Result<List<Location>> searchLocations(
            @ApiParam("关键词") @RequestParam String keyword,
            @ApiParam("限制数量") @RequestParam(defaultValue = "10") Integer limit) {
        try {
            log.info("根据关键词搜索地点，关键词：{}", keyword);
            List<Location> result = locationService.searchLocationsByKeyword(keyword, limit);
            return Result.success("搜索成功", result);
        } catch (Exception e) {
            log.error("根据关键词搜索地点失败", e);
            return Result.error("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 获取地点统计信息
     */
    @ApiOperation("获取地点统计信息")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getLocationStatistics() {
        try {
            log.info("获取地点统计信息");
            Map<String, Object> result = new java.util.HashMap<>();

            // 按类型统计
            List<Map<String, Object>> typeStats = locationService.getLocationStatsByType();
            result.put("typeStats", typeStats);

            // 按省份统计
            List<Map<String, Object>> provinceStats = locationService.getLocationStatsByProvince();
            result.put("provinceStats", provinceStats);

            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("获取地点统计信息失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取地点坐标信息（用于地图显示）
     */
    @ApiOperation("获取地点坐标信息")
    @GetMapping("/coordinates")
    public Result<List<Map<String, Object>>> getLocationCoordinates(
            @ApiParam("地点类型") @RequestParam(required = false) String type,
            @ApiParam("状态") @RequestParam(defaultValue = "ACTIVE") String status) {
        try {
            log.info("获取地点坐标信息，类型：{}，状态：{}", type, status);
            List<Map<String, Object>> result = locationService.getLocationCoordinates(type, status);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("获取地点坐标信息失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 验证地点信息
     */
    @ApiOperation("验证地点信息")
    @PostMapping("/validate")
    public Result<Map<String, Object>> validateLocation(@Valid @RequestBody Location location) {
        try {
            log.info("验证地点信息：{}", location);
            Map<String, Object> result = locationService.validateLocation(location);
            return Result.success("验证完成", result);
        } catch (Exception e) {
            log.error("验证地点信息失败", e);
            return Result.error("验证失败：" + e.getMessage());
        }
    }

    /**
     * 获取地点详情
     */
    @ApiOperation("获取地点详情")
    @GetMapping("/{id}/detail")
    public Result<Map<String, Object>> getLocationDetail(@ApiParam("地点ID") @PathVariable Long id) {
        try {
            log.info("获取地点详情，ID：{}", id);
            Map<String, Object> result = locationService.getLocationDetail(id);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("获取地点详情失败，ID：{}", id, e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 计算两点间距离
     */
    @ApiOperation("计算两点间距离")
    @GetMapping("/distance")
    public Result<BigDecimal> calculateDistance(
            @ApiParam("起点经度") @RequestParam BigDecimal fromLon,
            @ApiParam("起点纬度") @RequestParam BigDecimal fromLat,
            @ApiParam("终点经度") @RequestParam BigDecimal toLon,
            @ApiParam("终点纬度") @RequestParam BigDecimal toLat) {
        try {
            log.info("计算两点间距离，起点：({}, {})，终点：({}, {})", fromLon, fromLat, toLon, toLat);
            BigDecimal distance = locationService.calculateDistance(fromLon, fromLat, toLon, toLat);
            return Result.success("计算成功", distance);
        } catch (Exception e) {
            log.error("计算两点间距离失败", e);
            return Result.error("计算失败：" + e.getMessage());
        }
    }

    /**
     * 批量更新地点状态
     */
    @ApiOperation("批量更新地点状态")
    @PutMapping("/batch/status")
    public Result<Integer> batchUpdateStatus(
            @ApiParam("地点ID列表") @RequestParam List<Long> ids,
            @ApiParam("新状态") @RequestParam String status) {
        try {
            log.info("批量更新地点状态，IDs：{}，状态：{}", ids, status);
            Integer count = locationService.batchUpdateStatus(ids, status);
            return Result.success("批量更新成功", count);
        } catch (Exception e) {
            log.error("批量更新地点状态失败", e);
            return Result.error("批量更新失败：" + e.getMessage());
        }
    }

    /**
     * 获取地点使用统计
     */
    @ApiOperation("获取地点使用统计")
    @GetMapping("/{id}/usage")
    public Result<Map<String, Object>> getLocationUsage(
            @ApiParam("地点ID") @PathVariable Long id,
            @ApiParam("统计天数") @RequestParam(defaultValue = "30") Integer days) {
        try {
            log.info("获取地点使用统计，ID：{}，天数：{}", id, days);
            Map<String, Object> result = locationService.getLocationUsageStats(id, days);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("获取地点使用统计失败，ID：{}", id, e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

}
