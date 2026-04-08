package com.itheima.pinda.resource.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.Entity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 车队管理实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_fleet")
@ApiModel(value = "Fleet", description = "车队管理")
public class Fleet extends Entity<Long> {

    @ApiModelProperty(value = "车队名称")
    @NotBlank(message = "车队名称不能为空")
    @Size(max = 100, message = "车队名称长度不能超过100个字符")
    private String fleetName;

    @ApiModelProperty(value = "车队编码")
    @NotBlank(message = "车队编码不能为空")
    @Size(max = 50, message = "车队编码长度不能超过50个字符")
    private String fleetCode;

    @ApiModelProperty(value = "车队类型：OWN-自有车队，CONTRACT-合同车队")
    @NotBlank(message = "车队类型不能为空")
    private String fleetType;

    @ApiModelProperty(value = "负责人姓名")
    @Size(max = 50, message = "负责人姓名长度不能超过50个字符")
    private String managerName;

    @ApiModelProperty(value = "负责人电话")
    @Size(max = 20, message = "负责人电话长度不能超过20个字符")
    private String managerPhone;

    @ApiModelProperty(value = "负责人邮箱")
    @Size(max = 100, message = "负责人邮箱长度不能超过100个字符")
    private String managerEmail;

    @ApiModelProperty(value = "车队地址")
    @Size(max = 200, message = "车队地址长度不能超过200个字符")
    private String address;

    @ApiModelProperty(value = "省份")
    @Size(max = 50, message = "省份长度不能超过50个字符")
    private String province;

    @ApiModelProperty(value = "城市")
    @Size(max = 50, message = "城市长度不能超过50个字符")
    private String city;

    @ApiModelProperty(value = "区县")
    @Size(max = 50, message = "区县长度不能超过50个字符")
    private String district;

    @ApiModelProperty(value = "车队状态：ACTIVE-正常，INACTIVE-停用")
    @NotBlank(message = "车队状态不能为空")
    private String status;

    @ApiModelProperty(value = "车辆数量")
    private Integer vehicleCount;

    @ApiModelProperty(value = "司机数量")
    private Integer driverCount;

    @ApiModelProperty(value = "营业执照号")
    @Size(max = 100, message = "营业执照号长度不能超过100个字符")
    private String businessLicense;

    @ApiModelProperty(value = "税务登记号")
    @Size(max = 100, message = "税务登记号长度不能超过100个字符")
    private String taxNumber;

    @ApiModelProperty(value = "备注")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;

    /**
     * 车队类型枚举
     */
    public enum FleetType {
        OWN("自有车队"),
        CONTRACT("合同车队");

        private final String description;

        FleetType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 车队状态枚举
     */
    public enum FleetStatus {
        ACTIVE("正常"),
        INACTIVE("停用");

        private final String description;

        FleetStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
