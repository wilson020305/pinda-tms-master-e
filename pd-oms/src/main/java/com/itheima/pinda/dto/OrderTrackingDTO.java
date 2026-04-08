package com.itheima.pinda.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单跟踪DTO
 * 用于前端展示订单跟踪信息
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
@ApiModel(value = "订单跟踪DTO")
public class OrderTrackingDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "跟踪ID")
    private String id;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "跟踪类型")
    private Integer trackingType;

    @ApiModelProperty(value = "跟踪类型名称")
    private String trackingTypeName;

    @ApiModelProperty(value = "跟踪描述")
    private String description;

    @ApiModelProperty(value = "当前位置经度")
    private BigDecimal longitude;

    @ApiModelProperty(value = "当前位置纬度")
    private BigDecimal latitude;

    @ApiModelProperty(value = "当前位置地址")
    private String locationAddress;

    @ApiModelProperty(value = "当前位置城市")
    private String city;

    @ApiModelProperty(value = "当前位置省份")
    private String province;

    @ApiModelProperty(value = "当前位置区县")
    private String district;

    @ApiModelProperty(value = "操作人ID")
    private String operatorId;

    @ApiModelProperty(value = "操作人姓名")
    private String operatorName;

    @ApiModelProperty(value = "操作人角色")
    private String operatorRole;

    @ApiModelProperty(value = "操作时间")
    private LocalDateTime operateTime;

    @ApiModelProperty(value = "备注信息")
    private String remark;

    @ApiModelProperty(value = "是否有效")
    private Boolean isValid;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "订单状态")
    private Integer orderStatus;

    @ApiModelProperty(value = "订单状态名称")
    private String orderStatusName;

    @ApiModelProperty(value = "预计到达时间")
    private LocalDateTime estimatedArrivalTime;
}
