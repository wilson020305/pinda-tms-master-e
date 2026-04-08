package com.itheima.pinda.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * 地点详情VO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "LocationDetailVO", description = "地点详情信息")
public class LocationDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 地点ID
     */
    @ApiModelProperty(value = "地点ID", example = "1")
    private Long id;

    /**
     * 地点名称
     */
    @ApiModelProperty(value = "地点名称", example = "北京总仓")
    private String name;

    /**
     * 地点类型
     */
    @ApiModelProperty(value = "地点类型", example = "WAREHOUSE")
    private String type;

    /**
     * 地点类型文本
     */
    @ApiModelProperty(value = "地点类型文本", example = "仓库")
    private String typeText;

    /**
     * 详细地址
     */
    @ApiModelProperty(value = "详细地址", example = "北京市朝阳区建国路88号")
    private String address;

    /**
     * 完整地址
     */
    @ApiModelProperty(value = "完整地址", example = "北京市北京市朝阳区建国路88号")
    private String fullAddress;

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
     * 邮政编码
     */
    @ApiModelProperty(value = "邮政编码", example = "100000")
    private String postalCode;

    /**
     * 经度
     */
    @ApiModelProperty(value = "经度", example = "116.4074")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度", example = "39.9042")
    private BigDecimal latitude;

    /**
     * 联系人姓名
     */
    @ApiModelProperty(value = "联系人姓名", example = "张三")
    private String contactName;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话", example = "13800138000")
    private String contactPhone;

    /**
     * 营业开始时间
     */
    @ApiModelProperty(value = "营业开始时间", example = "08:00:00")
    private LocalTime businessHoursStart;

    /**
     * 营业结束时间
     */
    @ApiModelProperty(value = "营业结束时间", example = "18:00:00")
    private LocalTime businessHoursEnd;

    /**
     * 营业时间文本
     */
    @ApiModelProperty(value = "营业时间文本", example = "08:00-18:00")
    private String businessHoursText;

    /**
     * 描述信息
     */
    @ApiModelProperty(value = "描述信息", example = "主要仓库，负责华北地区配送")
    private String description;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态", example = "ACTIVE")
    private String status;

    /**
     * 状态文本
     */
    @ApiModelProperty(value = "状态文本", example = "正常")
    private String statusText;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", example = "2025-01-14 09:00:00")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", example = "2025-01-14 15:30:00")
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人", example = "admin")
    private String createUser;

    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人", example = "admin")
    private String updateUser;

    /**
     * 附近地点列表
     */
    @ApiModelProperty(value = "附近地点列表")
    private List<LocationVO> nearbyLocations;

    /**
     * 相关订单数量
     */
    @ApiModelProperty(value = "相关订单数量", example = "150")
    private Integer relatedOrderCount;

    /**
     * 相关运单数量
     */
    @ApiModelProperty(value = "相关运单数量", example = "85")
    private Integer relatedTransportOrderCount;

    /**
     * 使用频率（最近30天）
     */
    @ApiModelProperty(value = "使用频率", example = "45")
    private Integer usageFrequency;

    /**
     * 设置类型文本
     */
    public void setTypeText() {
        if (this.type != null) {
            switch (this.type) {
                case "WAREHOUSE":
                    this.typeText = "仓库";
                    break;
                case "DISTRIBUTION_CENTER":
                    this.typeText = "配送中心";
                    break;
                case "PICKUP_POINT":
                    this.typeText = "取货点";
                    break;
                case "DELIVERY_POINT":
                    this.typeText = "送货点";
                    break;
                case "TRANSIT_POINT":
                    this.typeText = "中转点";
                    break;
                case "CUSTOMER_LOCATION":
                    this.typeText = "客户地址";
                    break;
                default:
                    this.typeText = "其他";
                    break;
            }
        }
    }

    /**
     * 设置状态文本
     */
    public void setStatusText() {
        if (this.status != null) {
            switch (this.status) {
                case "ACTIVE":
                    this.statusText = "正常";
                    break;
                case "INACTIVE":
                    this.statusText = "停用";
                    break;
                case "MAINTENANCE":
                    this.statusText = "维护中";
                    break;
                case "CLOSED":
                    this.statusText = "已关闭";
                    break;
                default:
                    this.statusText = "未知";
                    break;
            }
        }
    }

    /**
     * 设置营业时间文本
     */
    public void setBusinessHoursText() {
        if (this.businessHoursStart != null && this.businessHoursEnd != null) {
            this.businessHoursText = this.businessHoursStart.toString() + "-" + this.businessHoursEnd.toString();
        } else {
            this.businessHoursText = "24小时";
        }
    }

    /**
     * 设置完整地址
     */
    public void setFullAddress() {
        StringBuilder fullAddr = new StringBuilder();
        if (province != null) fullAddr.append(province);
        if (city != null) fullAddr.append(city);
        if (district != null) fullAddr.append(district);
        if (address != null) fullAddr.append(address);
        this.fullAddress = fullAddr.toString();
    }

    /**
     * 获取坐标字符串
     */
    public String getCoordinatesText() {
        if (longitude != null && latitude != null) {
            return latitude + "," + longitude;
        }
        return null;
    }

    /**
     * 检查是否在营业时间内
     */
    public boolean isBusinessHours() {
        if (businessHoursStart == null || businessHoursEnd == null) {
            return true; // 24小时营业
        }
        
        LocalTime now = LocalTime.now();
        return !now.isBefore(businessHoursStart) && !now.isAfter(businessHoursEnd);
    }

    /**
     * 获取使用频率等级
     */
    public String getUsageLevel() {
        if (usageFrequency == null) {
            return "未知";
        }
        
        if (usageFrequency >= 100) {
            return "高频";
        } else if (usageFrequency >= 50) {
            return "中频";
        } else if (usageFrequency >= 10) {
            return "低频";
        } else {
            return "很少使用";
        }
    }
}
