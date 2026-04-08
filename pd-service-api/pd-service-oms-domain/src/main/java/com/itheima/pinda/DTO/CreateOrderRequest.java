package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 创建订单请求DTO
 * @author pinda
 * @since 2025-08-12
 */
@Data
@ApiModel(value = "创建订单请求")
public class CreateOrderRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "订单类型：1-同城订单，2-城际订单", required = true)
    @NotNull(message = "订单类型不能为空")
    private Integer orderType;

    @ApiModelProperty(value = "取件类型：1-上门取件，2-到店取件", required = true)
    @NotNull(message = "取件类型不能为空")
    private Integer pickupType;

    @ApiModelProperty(value = "付款方式：1-预结，2-到付", required = true)
    @NotNull(message = "付款方式不能为空")
    private Integer paymentMethod;

    // 发货人信息
    @ApiModelProperty(value = "发货人姓名", required = true)
    @NotBlank(message = "发货人姓名不能为空")
    private String senderName;

    @ApiModelProperty(value = "发货人电话", required = true)
    @NotBlank(message = "发货人电话不能为空")
    private String senderPhone;

    @ApiModelProperty(value = "发货人省份ID", required = true)
    @NotBlank(message = "发货人省份不能为空")
    private String senderProvinceId;

    @ApiModelProperty(value = "发货人城市ID", required = true)
    @NotBlank(message = "发货人城市不能为空")
    private String senderCityId;

    @ApiModelProperty(value = "发货人区县ID", required = true)
    @NotBlank(message = "发货人区县不能为空")
    private String senderCountyId;

    @ApiModelProperty(value = "发货人详细地址", required = true)
    @NotBlank(message = "发货人详细地址不能为空")
    private String senderAddress;

    // 收货人信息
    @ApiModelProperty(value = "收货人姓名", required = true)
    @NotBlank(message = "收货人姓名不能为空")
    private String receiverName;

    @ApiModelProperty(value = "收货人电话", required = true)
    @NotBlank(message = "收货人电话不能为空")
    private String receiverPhone;

    @ApiModelProperty(value = "收货人省份ID", required = true)
    @NotBlank(message = "收货人省份不能为空")
    private String receiverProvinceId;

    @ApiModelProperty(value = "收货人城市ID", required = true)
    @NotBlank(message = "收货人城市不能为空")
    private String receiverCityId;

    @ApiModelProperty(value = "收货人区县ID", required = true)
    @NotBlank(message = "收货人区县不能为空")
    private String receiverCountyId;

    @ApiModelProperty(value = "收货人详细地址", required = true)
    @NotBlank(message = "收货人详细地址不能为空")
    private String receiverAddress;

    // 货物信息
    @ApiModelProperty(value = "货物重量(kg)", required = true)
    @NotNull(message = "货物重量不能为空")
    private BigDecimal weight;

    @ApiModelProperty(value = "货物体积(m³)")
    private BigDecimal volume;

    @ApiModelProperty(value = "货物数量", required = true)
    @NotNull(message = "货物数量不能为空")
    private Integer quantity;

    @ApiModelProperty(value = "货物类型", required = true)
    @NotBlank(message = "货物类型不能为空")
    private String cargoType;

    @ApiModelProperty(value = "货物描述")
    private String cargoDescription;

    @ApiModelProperty(value = "特殊要求")
    private String specialRequirements;

    @ApiModelProperty(value = "预计送达时间")
    private LocalDateTime expectedDeliveryTime;

    @ApiModelProperty(value = "备注")
    private String remark;

    public Integer getOrderType() {
        return orderType;
    }

    public void setOrderType(Integer orderType) {
        this.orderType = orderType;
    }

    public Integer getPickupType() {
        return pickupType;
    }

    public void setPickupType(Integer pickupType) {
        this.pickupType = pickupType;
    }

    public Integer getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(Integer paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderPhone() {
        return senderPhone;
    }

    public void setSenderPhone(String senderPhone) {
        this.senderPhone = senderPhone;
    }

    public String getSenderProvinceId() {
        return senderProvinceId;
    }

    public void setSenderProvinceId(String senderProvinceId) {
        this.senderProvinceId = senderProvinceId;
    }

    public String getSenderCityId() {
        return senderCityId;
    }

    public void setSenderCityId(String senderCityId) {
        this.senderCityId = senderCityId;
    }

    public String getSenderCountyId() {
        return senderCountyId;
    }

    public void setSenderCountyId(String senderCountyId) {
        this.senderCountyId = senderCountyId;
    }

    public String getSenderAddress() {
        return senderAddress;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public String getReceiverProvinceId() {
        return receiverProvinceId;
    }

    public void setReceiverProvinceId(String receiverProvinceId) {
        this.receiverProvinceId = receiverProvinceId;
    }

    public String getReceiverCityId() {
        return receiverCityId;
    }

    public void setReceiverCityId(String receiverCityId) {
        this.receiverCityId = receiverCityId;
    }

    public String getReceiverCountyId() {
        return receiverCountyId;
    }

    public void setReceiverCountyId(String receiverCountyId) {
        this.receiverCountyId = receiverCountyId;
    }

    public String getReceiverAddress() {
        return receiverAddress;
    }

    public void setReceiverAddress(String receiverAddress) {
        this.receiverAddress = receiverAddress;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getVolume() {
        return volume;
    }

    public void setVolume(BigDecimal volume) {
        this.volume = volume;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCargoType() {
        return cargoType;
    }

    public void setCargoType(String cargoType) {
        this.cargoType = cargoType;
    }

    public String getCargoDescription() {
        return cargoDescription;
    }

    public void setCargoDescription(String cargoDescription) {
        this.cargoDescription = cargoDescription;
    }

    public String getSpecialRequirements() {
        return specialRequirements;
    }

    public void setSpecialRequirements(String specialRequirements) {
        this.specialRequirements = specialRequirements;
    }

    public LocalDateTime getExpectedDeliveryTime() {
        return expectedDeliveryTime;
    }

    public void setExpectedDeliveryTime(LocalDateTime expectedDeliveryTime) {
        this.expectedDeliveryTime = expectedDeliveryTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
