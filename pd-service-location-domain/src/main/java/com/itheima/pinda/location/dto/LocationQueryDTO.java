package com.itheima.pinda.location.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 地点查询DTO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "LocationQueryDTO", description = "地点查询参数")
public class LocationQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    @ApiModelProperty(value = "页码", example = "1")
    private Long current = 1L;

    /**
     * 每页大小
     */
    @ApiModelProperty(value = "每页大小", example = "10")
    private Long size = 10L;

    /**
     * 地点名称（模糊查询）
     */
    @ApiModelProperty(value = "地点名称", example = "北京")
    private String name;

    /**
     * 地点类型
     */
    @ApiModelProperty(value = "地点类型", example = "WAREHOUSE")
    private String type;

    /**
     * 省份
     */
    @ApiModelProperty(value = "省份", example = "北京市")
    private String province;

    /**
     * 城市
     */
    @ApiModelProperty(value = "城市", example = "北京市")
    private String city;

    /**
     * 区县
     */
    @ApiModelProperty(value = "区县", example = "朝阳区")
    private String district;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态", example = "ACTIVE")
    private String status;

    /**
     * 关键词搜索（名称、地址、联系人）
     */
    @ApiModelProperty(value = "关键词搜索", example = "仓库")
    private String keyword;

    /**
     * 中心点经度（用于附近地点查询）
     */
    @ApiModelProperty(value = "中心点经度", example = "116.4074")
    private BigDecimal centerLongitude;

    /**
     * 中心点纬度（用于附近地点查询）
     */
    @ApiModelProperty(value = "中心点纬度", example = "39.9042")
    private BigDecimal centerLatitude;

    /**
     * 搜索半径（公里）
     */
    @ApiModelProperty(value = "搜索半径", example = "10")
    private BigDecimal radius;

    /**
     * 最小经度（矩形范围查询）
     */
    @ApiModelProperty(value = "最小经度", example = "116.0")
    private BigDecimal minLongitude;

    /**
     * 最大经度（矩形范围查询）
     */
    @ApiModelProperty(value = "最大经度", example = "117.0")
    private BigDecimal maxLongitude;

    /**
     * 最小纬度（矩形范围查询）
     */
    @ApiModelProperty(value = "最小纬度", example = "39.0")
    private BigDecimal minLatitude;

    /**
     * 最大纬度（矩形范围查询）
     */
    @ApiModelProperty(value = "最大纬度", example = "40.0")
    private BigDecimal maxLatitude;

    /**
     * 是否包含已删除的记录
     */
    @ApiModelProperty(value = "是否包含已删除的记录", example = "false")
    private Boolean includeDeleted = false;

    /**
     * 排序字段
     */
    @ApiModelProperty(value = "排序字段", example = "create_time")
    private String orderBy = "create_time";

    /**
     * 排序方向
     */
    @ApiModelProperty(value = "排序方向", example = "DESC")
    private String orderDirection = "DESC";

    /**
     * 检查是否为附近地点查询
     */
    public boolean isNearbyQuery() {
        return centerLongitude != null && centerLatitude != null && radius != null;
    }

    /**
     * 检查是否为矩形范围查询
     */
    public boolean isRangeQuery() {
        return minLongitude != null && maxLongitude != null && 
               minLatitude != null && maxLatitude != null;
    }

    /**
     * 检查是否为地理位置查询
     */
    public boolean isGeographicQuery() {
        return isNearbyQuery() || isRangeQuery();
    }
}
