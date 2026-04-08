package com.itheima.pinda.location.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.location.entity.Location;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 地点信息Mapper接口
 */
@Mapper
public interface LocationMapper extends BaseMapper<Location> {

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
    IPage<Location> selectLocationPage(Page<Location> page,
                                      @Param("name") String name,
                                      @Param("type") String type,
                                      @Param("province") String province,
                                      @Param("city") String city,
                                      @Param("status") String status);

    /**
     * 根据客户ID查询客户地址列表
     *
     * @param customerId 客户ID
     * @return 地址列表
     */
    List<Location> selectByCustomerId(@Param("customerId") Long customerId);

    /**
     * 根据仓库ID查询配送点列表
     *
     * @param warehouseId 仓库ID
     * @return 配送点列表
     */
    List<Location> selectByWarehouseId(@Param("warehouseId") Long warehouseId);

    /**
     * 根据坐标范围查询地点
     *
     * @param minLongitude 最小经度
     * @param maxLongitude 最大经度
     * @param minLatitude  最小纬度
     * @param maxLatitude  最大纬度
     * @return 地点列表
     */
    List<Location> selectByCoordinateRange(@Param("minLongitude") Double minLongitude,
                                          @Param("maxLongitude") Double maxLongitude,
                                          @Param("minLatitude") Double minLatitude,
                                          @Param("maxLatitude") Double maxLatitude);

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
    List<Map<String, Object>> selectNearbyLocations(@Param("centerLongitude") BigDecimal centerLongitude,
                                                    @Param("centerLatitude") BigDecimal centerLatitude,
                                                    @Param("radius") BigDecimal radius,
                                                    @Param("type") String type,
                                                    @Param("status") String status,
                                                    @Param("limit") Integer limit);

    /**
     * 高级分页查询地点信息（支持关键词搜索和地理位置过滤）
     *
     * @param page            分页参数
     * @param keyword         关键词（名称、地址、联系人）
     * @param type            地点类型
     * @param province        省份
     * @param city            城市
     * @param district        区县
     * @param status          状态
     * @param centerLongitude 中心点经度（用于附近搜索）
     * @param centerLatitude  中心点纬度（用于附近搜索）
     * @param radius          搜索半径（公里）
     * @param orderBy         排序字段
     * @param orderDirection  排序方向
     * @return 分页结果
     */
    IPage<Location> selectLocationPageAdvanced(Page<Location> page,
                                              @Param("keyword") String keyword,
                                              @Param("type") String type,
                                              @Param("province") String province,
                                              @Param("city") String city,
                                              @Param("district") String district,
                                              @Param("status") String status,
                                              @Param("centerLongitude") BigDecimal centerLongitude,
                                              @Param("centerLatitude") BigDecimal centerLatitude,
                                              @Param("radius") BigDecimal radius,
                                              @Param("orderBy") String orderBy,
                                              @Param("orderDirection") String orderDirection);

    /**
     * 根据地点类型统计数量
     *
     * @return 统计结果
     */
    List<Map<String, Object>> selectLocationStatsByType();

    /**
     * 根据省份统计地点数量
     *
     * @return 统计结果
     */
    List<Map<String, Object>> selectLocationStatsByProvince();

    /**
     * 查询地点坐标信息（用于地图显示）
     *
     * @param type   地点类型（可选）
     * @param status 状态（可选）
     * @return 坐标信息列表
     */
    List<Map<String, Object>> selectLocationCoordinates(@Param("type") String type,
                                                        @Param("status") String status);

    /**
     * 根据关键词搜索地点
     *
     * @param keyword 关键词
     * @param limit   限制数量
     * @return 地点列表
     */
    List<Location> selectLocationsByKeyword(@Param("keyword") String keyword,
                                           @Param("limit") Integer limit);

    /**
     * 检查地点名称是否存在
     *
     * @param name 地点名称
     * @param id   排除的ID（用于更新时检查）
     * @return 数量
     */
    Integer checkLocationNameExists(@Param("name") String name,
                                   @Param("id") Long id);

    /**
     * 检查坐标是否已存在
     *
     * @param longitude 经度
     * @param latitude  纬度
     * @param id        排除的ID（用于更新时检查）
     * @return 数量
     */
    Integer checkCoordinateExists(@Param("longitude") BigDecimal longitude,
                                 @Param("latitude") BigDecimal latitude,
                                 @Param("id") Long id);

    /**
     * 批量更新地点状态
     *
     * @param ids    地点ID列表
     * @param status 新状态
     * @return 更新数量
     */
    Integer batchUpdateStatus(@Param("ids") List<Long> ids,
                             @Param("status") String status);

    /**
     * 获取地点使用统计信息
     *
     * @param locationId 地点ID
     * @param days       统计天数
     * @return 统计信息
     */
    Map<String, Object> selectLocationUsageStats(@Param("locationId") Long locationId,
                                                 @Param("days") Integer days);
}
