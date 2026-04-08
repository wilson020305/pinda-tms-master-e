package com.itheima.pinda.signature.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 电子印章实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_electronic_seal")
@ApiModel(value = "ElectronicSeal", description = "电子印章")
public class ElectronicSeal extends SuperEntity<Long> {

    @ApiModelProperty(value = "印章编号")
    @NotBlank(message = "印章编号不能为空")
    private String sealCode;

    @ApiModelProperty(value = "印章名称")
    @NotBlank(message = "印章名称不能为空")
    private String sealName;

    @ApiModelProperty(value = "印章类型：COMPANY-公司印章，PERSONAL-个人印章，CUSTOM-自定义印章")
    @NotBlank(message = "印章类型不能为空")
    private String sealType;

    @ApiModelProperty(value = "印章样式：CIRCLE-圆形，SQUARE-方形，OVAL-椭圆形")
    private String sealStyle;

    @ApiModelProperty(value = "印章颜色")
    private String sealColor;

    @ApiModelProperty(value = "印章大小")
    private Integer sealSize;

    @ApiModelProperty(value = "印章文字")
    private String sealText;

    @ApiModelProperty(value = "印章字体")
    private String sealFont;

    @ApiModelProperty(value = "印章图片路径")
    private String sealImagePath;

    @ApiModelProperty(value = "印章图片文件名")
    private String sealImageName;

    @ApiModelProperty(value = "印章图片大小(字节)")
    private Long sealImageSize;

    @ApiModelProperty(value = "所属公司ID")
    private Long companyId;

    @ApiModelProperty(value = "所属公司名称")
    private String companyName;

    @ApiModelProperty(value = "所属部门ID")
    private Long departmentId;

    @ApiModelProperty(value = "所属部门名称")
    private String departmentName;

    @ApiModelProperty(value = "创建人ID")
    private Long creatorId;

    @ApiModelProperty(value = "创建人姓名")
    private String creatorName;

    @ApiModelProperty(value = "使用权限：PUBLIC-公开，PRIVATE-私有，DEPARTMENT-部门")
    private String usagePermission;

    @ApiModelProperty(value = "授权用户ID列表")
    private String authorizedUserIds;

    @ApiModelProperty(value = "授权部门ID列表")
    private String authorizedDepartmentIds;

    @ApiModelProperty(value = "印章状态：ENABLED-启用，DISABLED-禁用")
    @NotBlank(message = "印章状态不能为空")
    private String sealStatus;

    @ApiModelProperty(value = "启用时间")
    private LocalDateTime enableTime;

    @ApiModelProperty(value = "禁用时间")
    private LocalDateTime disableTime;

    @ApiModelProperty(value = "禁用原因")
    private String disableReason;

    @ApiModelProperty(value = "使用次数")
    private Integer usageCount;

    @ApiModelProperty(value = "最后使用时间")
    private LocalDateTime lastUsageTime;

    @ApiModelProperty(value = "备注")
    private String remark;
}
