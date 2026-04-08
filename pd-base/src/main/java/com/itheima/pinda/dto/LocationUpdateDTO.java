package com.itheima.pinda.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * 地点更新DTO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "LocationUpdateDTO", description = "地点更新参数")
public class LocationUpdateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 地点名称
     */
    @ApiModelProperty(value = "地点名称", example = "北京总仓")
    @Size(max = 255, message = "地点名称长度不能超过255个字符")
    private String name;

    /**
     * 地点类型
     */
    @ApiModelProperty(value = "地点类型", example = "WAREHOUSE")
    private String type;

    /**
     * 详细地址
     */
    @ApiModelProperty(value = "详细地址", example = "北京市朝阳区建国路88号")
    @Size(max = 500, message = "详细地址长度不能超过500个字符")
    private String address;

    /**
     * 省份
     */
    @ApiModelProperty(value = "省份", example = "北京市")
    @Size(max = 100, message = "省份长度不能超过100个字符")
    private String province;

    /**
     * 城市
     */
    @ApiModelProperty(value = "城市", example = "北京市")
    @Size(max = 100, message = "城市长度不能超过100个字符")
    private String city;

    /**
     * 区县
     */
    @ApiModelProperty(value = "区县", example = "朝阳区")
    @Size(max = 100, message = "区县长度不能超过100个字符")
    private String district;

    /**
     * 邮政编码
     */
    @ApiModelProperty(value = "邮政编码", example = "100000")
    @Pattern(regexp = "^\\d{6}$", message = "邮政编码格式不正确")
    private String postalCode;

    /**
     * 经度
     */
    @ApiModelProperty(value = "经度", example = "116.4074")
    @DecimalMin(value = "-180.0", message = "经度必须在-180到180之间")
    @DecimalMax(value = "180.0", message = "经度必须在-180到180之间")
    @Digits(integer = 3, fraction = 7, message = "经度格式不正确")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度", example = "39.9042")
    @DecimalMin(value = "-90.0", message = "纬度必须在-90到90之间")
    @DecimalMax(value = "90.0", message = "纬度必须在-90到90之间")
    @Digits(integer = 2, fraction = 7, message = "纬度格式不正确")
    private BigDecimal latitude;

    /**
     * 联系人姓名
     */
    @ApiModelProperty(value = "联系人姓名", example = "张三")
    @Size(max = 100, message = "联系人姓名长度不能超过100个字符")
    private String contactName;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话", example = "13800138000")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "联系电话格式不正确")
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
     * 描述信息
     */
    @ApiModelProperty(value = "描述信息", example = "主要仓库，负责华北地区配送")
    @Size(max = 1000, message = "描述信息长度不能超过1000个字符")
    private String description;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态", example = "ACTIVE")
    private String status;

    /**
     * 获取完整地址
     */
    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder();
        if (province != null) fullAddress.append(province);
        if (city != null) fullAddress.append(city);
        if (district != null) fullAddress.append(district);
        if (address != null) fullAddress.append(address);
        return fullAddress.toString();
    }

    /**
     * 验证营业时间
     */
    public boolean isValidBusinessHours() {
        if (businessHoursStart == null || businessHoursEnd == null) {
            return true; // 允许为空
        }
        return businessHoursStart.isBefore(businessHoursEnd);
    }

    /**
     * 检查是否有字段需要更新
     */
    public boolean hasFieldsToUpdate() {
        return name != null || type != null || address != null || 
               province != null || city != null || district != null ||
               postalCode != null || longitude != null || latitude != null ||
               contactName != null || contactPhone != null ||
               businessHoursStart != null || businessHoursEnd != null ||
               description != null || status != null;
    }
}
