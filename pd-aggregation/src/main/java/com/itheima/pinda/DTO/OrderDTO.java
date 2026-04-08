package com.itheima.pinda.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Data
@ApiModel(value = "OrderDTO", description = "订单数据传输对象")
public class OrderDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("订单ID")
    private String id;

    @ApiModelProperty("订单编号")
    private String orderNo;

    @ApiModelProperty("订单类型，1为同城订单，2为城际订单")
    private Integer orderType;

    @ApiModelProperty("取件类型，1为同城订单，2为城际订单")
    private Integer pickupType;

    @ApiModelProperty("下单时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @ApiModelProperty("更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @ApiModelProperty("发货时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime shipTime;

    @ApiModelProperty("取消时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime cancelTime;

    @ApiModelProperty("客户ID")
    private String memberId;

    @ApiModelProperty("收件人省份ID")
    private String receiverProvinceId;

    @ApiModelProperty("收件人城市ID")
    private String receiverCityId;

    @ApiModelProperty("收件人区县ID")
    private String receiverCountyId;

    @ApiModelProperty("收件人详细地址")
    @NotBlank(message = "收件人地址不能为空")
    private String receiverAddress;

    @ApiModelProperty("收件人地址ID")
    private String receiverAddressId;

    @ApiModelProperty("收件人姓名")
    @NotBlank(message = "收件人姓名不能为空")
    private String receiverName;

    @ApiModelProperty("收件人电话")
    @NotBlank(message = "收件人电话不能为空")
    private String receiverPhone;

    @ApiModelProperty("发件人省份ID")
    private String senderProvinceId;

    @ApiModelProperty("发件人城市ID")
    private String senderCityId;

    @ApiModelProperty("发件人区县ID")
    private String senderCountyId;

    @ApiModelProperty("发件人详细地址")
    @NotBlank(message = "发件人地址不能为空")
    private String senderAddress;

    @ApiModelProperty("发件人地址ID")
    private String senderAddressId;

    @ApiModelProperty("发件人姓名")
    @NotBlank(message = "发件人姓名不能为空")
    private String senderName;

    @ApiModelProperty("发件人电话")
    @NotBlank(message = "发件人电话不能为空")
    private String senderPhone;

    @ApiModelProperty("当前所在机构ID")
    private String currentAgencyId;

    @ApiModelProperty("付款方式,1.预结2到付")
    private Integer paymentMethod;

    @ApiModelProperty("付款状态,1.未付2已付")
    private Integer paymentStatus;

    @ApiModelProperty("金额")
    private BigDecimal amount;

    @ApiModelProperty("预计到达时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedArrivalTime;

    @ApiModelProperty("距离")
    private BigDecimal distance;

    @ApiModelProperty("订单状态")
    private Integer status;

    @ApiModelProperty("快递公司单号")
    private String expressNo;

    @ApiModelProperty("货物重量(kg)")
    @NotNull(message = "货物重量不能为空")
    private BigDecimal weight;

    @ApiModelProperty("货物体积(m³)")
    private BigDecimal volume;

    @ApiModelProperty("货物数量")
    @NotNull(message = "货物数量不能为空")
    private Integer quantity;

    @ApiModelProperty("货物类型")
    @NotBlank(message = "货物类型不能为空")
    private String cargoType;

    @ApiModelProperty("货物描述")
    private String cargoDescription;

    @ApiModelProperty("特殊要求")
    private String specialRequirements;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建人ID")
    private String createUser;

    @ApiModelProperty("更新人ID")
    private String updateUser;

    // 查询条件字段
    @ApiModelProperty("开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @ApiModelProperty("结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @ApiModelProperty("页码")
    private Integer page;

    @ApiModelProperty("页大小")
    private Integer pageSize;
}
