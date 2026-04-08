package com.itheima.pinda.location.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.location.dto.LocationQueryDTO;
import com.itheima.pinda.location.entity.Location;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 地点信息服务接口
 */
public interface ILocationService extends IService<Location> {

    /**
     * 分页查询地点信息
     *
     * @param page     分页参数
     * @param name     地点名称
     * @param type     地点类型
     * @param province 省份
     * @param city     城市
     * @param status   状态
     * @return 分页结果
     */
    IPage<Location> selectLocationPage(Page<Location> page, String name, String type, 
                                      String province, String city, String status);

    /**
     * 根据客户ID查询客户地址列表
     *
     * @param customerId 客户ID
     * @return 地址列表
     */
    List<Location> selectByCustomerId(Long customerId);

    /**
     * 根据仓库ID查询配送点列表
     *
     * @param warehouseId 仓库ID
     * @return 配送点列表
     */
    List<Location> selectByWarehouseId(Long warehouseId);

    /**
     * 根据坐标范围查询地点
     *
     * @param minLongitude 最小经度
     * @param maxLongitude 最大经度
     * @param minLatitude  最小纬度
     * @param maxLatitude  最大纬度
     * @return 地点列表
     */
    List<Location> selectByCoordinateRange(Double minLongitude, Double maxLongitude, 
                                          Double minLatitude, Double maxLatitude);

    /**
     * 新增地点信息
     *
     * @param location 地点信息
     * @return 是否成功
     */
    boolean saveLocation(Location location);

    /**
     * 更新地点信息
     *
     * @param location 地点信息
     * @return 是否成功
     */
    boolean updateLocation(Location location);

    /**
     * 删除地点信息
     *
     * @param id 地点ID
     * @return 是否成功
     */
    boolean deleteLocation(Long id);

    /**
     * 启用/禁用地点
     *
     * @param id     地点ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateStatus(Long id, String status);

    /**
     * 高级分页查询地点信息
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    IPage<Location> selectLocationPageAdvanced(LocationQueryDTO queryDTO);

    /**
     * 根据中心点和半径查询附近地点
     *
     * @param centerLongitude 中心点经度
     * @param centerLatitude  中心点纬度
     * @param radius          搜索半径（公里）
     * @param type            地点类型（可选）
     * @param status          状态（可选）
     * @param limit           限制数量
     * @return 地点列表（包含距离信息）
     */
    List<Map<String, Object>> selectNearbyLocations(BigDecimal centerLongitude,
                                                    BigDecimal centerLatitude,
                                                    BigDecimal radius,
                                                    String type,
                                                    String status,
                                                    Integer limit);

    /**
     * 根据地点类型统计数量
     *
     * @return 统计结果
     */
    List<Map<String, Object>> getLocationStatsByType();

    /**
     * 根据省份统计地点数量
     *
     * @return 统计结果
     */
    List<Map<String, Object>> getLocationStatsByProvince();

    /**
     * 查询地点坐标信息（用于地图显示）
     *
     * @param type   地点类型（可选）
     * @param status 状态（可选）
     * @return 坐标信息列表
     */
    List<Map<String, Object>> getLocationCoordinates(String type, String status);

    /**
     * 根据关键词搜索地点
     *
     * @param keyword 关键词
     * @param limit   限制数量
     * @return 地点列表
     */
    List<Location> searchLocationsByKeyword(String keyword, Integer limit);

    /**
     * 检查地点名称是否存在
     *
     * @param name 地点名称
     * @param id   排除的ID（用于更新时检查）
     * @return 是否存在
     */
    boolean checkLocationNameExists(String name, Long id);

    /**
     * 检查坐标是否已存在
     *
     * @param longitude 经度
     * @param latitude  纬度
     * @param id        排除的ID（用于更新时检查）
     * @return 是否存在
     */
    boolean checkCoordinateExists(BigDecimal longitude, BigDecimal latitude, Long id);

    /**
     * 批量更新地点状态
     *
     * @param ids    地点ID列表
     * @param status 新状态
     * @return 更新数量
     */
    Integer batchUpdateStatus(List<Long> ids, String status);

    /**
     * 获取地点使用统计信息
     *
     * @param locationId 地点ID
     * @param days       统计天数
     * @return 统计信息
     */
    Map<String, Object> getLocationUsageStats(Long locationId, Integer days);

    /**
     * 计算两点之间的距离（公里）
     *
     * @param lon1 起点经度
     * @param lat1 起点纬度
     * @param lon2 终点经度
     * @param lat2 终点纬度
     * @return 距离（公里）
     */
    BigDecimal calculateDistance(BigDecimal lon1, BigDecimal lat1, BigDecimal lon2, BigDecimal lat2);

    /**
     * 验证地点信息
     *
     * @param location 地点信息
     * @return 验证结果
     */
    Map<String, Object> validateLocation(Location location);

    /**
     * 获取地点详情（包含统计信息）
     *
     * @param id 地点ID
     * @return 地点详情
     */
    Map<String, Object> getLocationDetail(Long id);
}
