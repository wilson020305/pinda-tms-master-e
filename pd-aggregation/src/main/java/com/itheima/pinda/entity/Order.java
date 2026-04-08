package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_order")
@ApiModel(value = "Order", description = "订单")
public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    @ApiModelProperty("订单ID")
    private String id;

    /**
     * 订单编号
     */
    @TableField("order_no")
    @ApiModelProperty("订单编号")
    private String orderNo;

    /**
     * 订单类型，1为同城订单，2为城际订单
     */
    @TableField("order_type")
    @ApiModelProperty("订单类型，1为同城订单，2为城际订单")
    private Integer orderType;

    /**
     * 取件类型，1为同城订单，2为城际订单
     */
    @TableField("pickup_type")
    @ApiModelProperty("取件类型，1为同城订单，2为城际订单")
    private Integer pickupType;

    /**
     * 下单时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @ApiModelProperty("下单时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @ApiModelProperty("更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 发货时间
     */
    @TableField("ship_time")
    @ApiModelProperty("发货时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime shipTime;

    /**
     * 取消时间
     */
    @TableField("cancel_time")
    @ApiModelProperty("取消时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime cancelTime;

    /**
     * 客户ID
     */
    @TableField("member_id")
    @ApiModelProperty("客户ID")
    private String memberId;

    /**
     * 收件人省份ID
     */
    @TableField("receiver_province_id")
    @ApiModelProperty("收件人省份ID")
    private String receiverProvinceId;

    /**
     * 收件人城市ID
     */
    @TableField("receiver_city_id")
    @ApiModelProperty("收件人城市ID")
    private String receiverCityId;

    /**
     * 收件人区县ID
     */
    @TableField("receiver_county_id")
    @ApiModelProperty("收件人区县ID")
    private String receiverCountyId;

    /**
     * 收件人详细地址
     */
    @TableField("receiver_address")
    @ApiModelProperty("收件人详细地址")
    private String receiverAddress;

    /**
     * 收件人地址ID
     */
    @TableField("receiver_address_id")
    @ApiModelProperty("收件人地址ID")
    private String receiverAddressId;

    /**
     * 收件人姓名
     */
    @TableField("receiver_name")
    @ApiModelProperty("收件人姓名")
    private String receiverName;

    /**
     * 收件人电话
     */
    @TableField("receiver_phone")
    @ApiModelProperty("收件人电话")
    private String receiverPhone;

    /**
     * 发件人省份ID
     */
    @TableField("sender_province_id")
    @ApiModelProperty("发件人省份ID")
    private String senderProvinceId;

    /**
     * 发件人城市ID
     */
    @TableField("sender_city_id")
    @ApiModelProperty("发件人城市ID")
    private String senderCityId;

    /**
     * 发件人区县ID
     */
    @TableField("sender_county_id")
    @ApiModelProperty("发件人区县ID")
    private String senderCountyId;

    /**
     * 发件人详细地址
     */
    @TableField("sender_address")
    @ApiModelProperty("发件人详细地址")
    private String senderAddress;

    /**
     * 发件人地址ID
     */
    @TableField("sender_address_id")
    @ApiModelProperty("发件人地址ID")
    private String senderAddressId;

    /**
     * 发件人姓名
     */
    @TableField("sender_name")
    @ApiModelProperty("发件人姓名")
    private String senderName;

    /**
     * 发件人电话
     */
    @TableField("sender_phone")
    @ApiModelProperty("发件人电话")
    private String senderPhone;

    /**
     * 当前所在机构ID
     */
    @TableField("current_agency_id")
    @ApiModelProperty("当前所在机构ID")
    private String currentAgencyId;

    /**
     * 付款方式,1.预结2到付
     */
    @TableField("payment_method")
    @ApiModelProperty("付款方式,1.预结2到付")
    private Integer paymentMethod;

    /**
     * 付款状态,1.未付2已付
     */
    @TableField("payment_status")
    @ApiModelProperty("付款状态,1.未付2已付")
    private Integer paymentStatus;

    /**
     * 金额
     */
    @TableField("amount")
    @ApiModelProperty("金额")
    private BigDecimal amount;

    /**
     * 预计到达时间
     */
    @TableField("estimated_arrival_time")
    @ApiModelProperty("预计到达时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedArrivalTime;

    /**
     * 距离
     */
    @TableField("distance")
    @ApiModelProperty("距离")
    private BigDecimal distance;

    /**
     * 订单状态
     * 1-待处理，2-已确认，3-已取件，4-运输中，5-已到达，6-派送中，7-已签收，8-已评价，9-已取消
     */
    @TableField("status")
    @ApiModelProperty("订单状态")
    private Integer status;

    /**
     * 快递公司单号
     */
    @TableField("express_no")
    @ApiModelProperty("快递公司单号")
    private String expressNo;

    /**
     * 货物重量(kg)
     */
    @TableField("weight")
    @ApiModelProperty("货物重量(kg)")
    private BigDecimal weight;

    /**
     * 货物体积(m³)
     */
    @TableField("volume")
    @ApiModelProperty("货物体积(m³)")
    private BigDecimal volume;

    /**
     * 货物数量
     */
    @TableField("quantity")
    @ApiModelProperty("货物数量")
    private Integer quantity;

    /**
     * 货物类型
     */
    @TableField("cargo_type")
    @ApiModelProperty("货物类型")
    private String cargoType;

    /**
     * 货物描述
     */
    @TableField("cargo_description")
    @ApiModelProperty("货物描述")
    private String cargoDescription;

    /**
     * 特殊要求
     */
    @TableField("special_requirements")
    @ApiModelProperty("特殊要求")
    private String specialRequirements;

    /**
     * 备注
     */
    @TableField("remark")
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 创建人ID
     */
    @TableField("create_user")
    @ApiModelProperty("创建人ID")
    private String createUser;

    /**
     * 更新人ID
     */
    @TableField("update_user")
    @ApiModelProperty("更新人ID")
    private String updateUser;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    @TableField("is_deleted")
    @TableLogic
    @ApiModelProperty("是否删除：0-未删除，1-已删除")
    private Integer isDeleted;
}
