package com.itheima.pinda.resource.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.Entity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 司机档案实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_driver")
@ApiModel(value = "Driver", description = "司机档案")
public class Driver extends Entity<Long> {

    @ApiModelProperty(value = "司机姓名")
    @NotBlank(message = "司机姓名不能为空")
    @Size(max = 50, message = "司机姓名长度不能超过50个字符")
    private String name;

    @ApiModelProperty(value = "身份证号")
    @NotBlank(message = "身份证号不能为空")
    @Pattern(regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$",
             message = "身份证号格式不正确")
    private String idNumber;

    @ApiModelProperty(value = "驾驶证号")
    @NotBlank(message = "驾驶证号不能为空")
    @Size(max = 50, message = "驾驶证号长度不能超过50个字符")
    private String driverLicenseNumber;

    @ApiModelProperty(value = "驾驶证类型：A1、A2、B1、B2、C1等")
    @NotBlank(message = "驾驶证类型不能为空")
    private String driverLicenseType;

    @ApiModelProperty(value = "驾驶证发证日期")
    private LocalDate driverLicenseIssueDate;

    @ApiModelProperty(value = "驾驶证到期日期")
    private LocalDate driverLicenseExpiryDate;

    @ApiModelProperty(value = "从业资格证号")
    @Size(max = 50, message = "从业资格证号长度不能超过50个字符")
    private String qualificationNumber;

    @ApiModelProperty(value = "从业资格证到期日期")
    private LocalDate qualificationExpiryDate;

    @ApiModelProperty(value = "手机号码")
    @NotBlank(message = "手机号码不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号码格式不正确")
    private String phone;

    @ApiModelProperty(value = "邮箱")
    @Email(message = "邮箱格式不正确")
    @Size(max = 100, message = "邮箱长度不能超过100个字符")
    private String email;

    @ApiModelProperty(value = "性别：MALE-男，FEMALE-女")
    private String gender;

    @ApiModelProperty(value = "出生日期")
    private LocalDate birthDate;

    @ApiModelProperty(value = "国籍")
    @Size(max = 50, message = "国籍长度不能超过50个字符")
    private String nationality;

    @ApiModelProperty(value = "家庭住址")
    @Size(max = 200, message = "家庭住址长度不能超过200个字符")
    private String address;

    @ApiModelProperty(value = "紧急联系人")
    @Size(max = 50, message = "紧急联系人长度不能超过50个字符")
    private String emergencyContact;

    @ApiModelProperty(value = "紧急联系人电话")
    @Pattern(regexp = "^$|^1[3-9]\\d{9}$", message = "紧急联系人电话格式不正确")
    private String emergencyPhone;

    @ApiModelProperty(value = "紧急联系人关系")
    @Size(max = 20, message = "紧急联系人关系长度不能超过20个字符")
    private String emergencyRelationship;

    @ApiModelProperty(value = "入职日期")
    private LocalDate hireDate;

    @ApiModelProperty(value = "合同开始日期")
    private LocalDate contractStartDate;

    @ApiModelProperty(value = "合同结束日期")
    private LocalDate contractEndDate;

    @ApiModelProperty(value = "基本工资(元)")
    private BigDecimal salary;

    @ApiModelProperty(value = "司机状态：ACTIVE-在职，INACTIVE-离职，SUSPENDED-停职")
    @NotBlank(message = "司机状态不能为空")
    private String status;

    @ApiModelProperty(value = "所属车队ID")
    private Long fleetId;

    @ApiModelProperty(value = "当前车辆ID")
    private Long currentVehicleId;

    @ApiModelProperty(value = "驾驶经验(年)")
    private Integer drivingExperience;

    @ApiModelProperty(value = "安全评分")
    private BigDecimal safetyScore;

    @ApiModelProperty(value = "服务评分")
    private BigDecimal serviceScore;

    @ApiModelProperty(value = "总驾驶里程(公里)")
    private Integer totalMileage;

    @ApiModelProperty(value = "事故次数")
    private Integer accidentCount;

    @ApiModelProperty(value = "违章次数")
    private Integer violationCount;

    @ApiModelProperty(value = "最后体检日期")
    private LocalDate lastMedicalExamDate;

    @ApiModelProperty(value = "下次体检日期")
    private LocalDate nextMedicalExamDate;

    @ApiModelProperty(value = "备注")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;

    /**
     * 司机状态枚举
     */
    public enum DriverStatus {
        ACTIVE("在职"),
        INACTIVE("离职"),
        SUSPENDED("停职");

        private final String description;

        DriverStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 性别枚举
     */
    public enum Gender {
        MALE("男"),
        FEMALE("女");

        private final String description;

        Gender(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 驾驶证类型枚举
     */
    public enum LicenseType {
        A1("大型客车"),
        A2("牵引车"),
        A3("城市公交车"),
        B1("中型客车"),
        B2("大型货车"),
        C1("小型汽车"),
        C2("小型自动挡汽车"),
        C3("低速载货汽车"),
        C4("三轮汽车");

        private final String description;

        LicenseType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
