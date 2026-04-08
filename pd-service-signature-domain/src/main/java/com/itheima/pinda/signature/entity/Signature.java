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
 * 电子签收实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_signature")
@ApiModel(value = "Signature", description = "电子签收")
public class Signature extends SuperEntity<Long> {

    @ApiModelProperty(value = "签收单号")
    @NotBlank(message = "签收单号不能为空")
    private String signatureCode;

    @ApiModelProperty(value = "任务ID")
    @NotNull(message = "任务ID不能为空")
    private Long taskId;

    @ApiModelProperty(value = "任务编号")
    private String taskCode;

    @ApiModelProperty(value = "车辆ID")
    private Long vehicleId;

    @ApiModelProperty(value = "车牌号")
    private String plateNumber;

    @ApiModelProperty(value = "司机ID")
    private Long driverId;

    @ApiModelProperty(value = "司机姓名")
    private String driverName;

    @ApiModelProperty(value = "司机手机号")
    private String driverPhone;

    @ApiModelProperty(value = "客户ID")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "客户联系人")
    private String customerContact;

    @ApiModelProperty(value = "客户联系电话")
    private String customerPhone;

    @ApiModelProperty(value = "签收地址")
    private String signatureAddress;

    @ApiModelProperty(value = "签收经度")
    private Double longitude;

    @ApiModelProperty(value = "签收纬度")
    private Double latitude;

    @ApiModelProperty(value = "签收类型：HANDWRITTEN-手写签名，ELECTRONIC-电子印章，SCAN-扫描签收")
    @NotBlank(message = "签收类型不能为空")
    private String signatureType;

    @ApiModelProperty(value = "签收人姓名")
    @NotBlank(message = "签收人姓名不能为空")
    private String signerName;

    @ApiModelProperty(value = "签收人手机号")
    private String signerPhone;

    @ApiModelProperty(value = "签收人身份证号")
    private String signerIdCard;

    @ApiModelProperty(value = "签收凭证文件路径")
    private String signatureFilePath;

    @ApiModelProperty(value = "签收凭证文件名")
    private String signatureFileName;

    @ApiModelProperty(value = "签收凭证文件大小(字节)")
    private Long signatureFileSize;

    @ApiModelProperty(value = "签收凭证缩略图路径")
    private String signatureThumbPath;

    @ApiModelProperty(value = "签收备注")
    private String signatureRemark;

    @ApiModelProperty(value = "签收时间")
    @NotNull(message = "签收时间不能为空")
    private LocalDateTime signatureTime;

    @ApiModelProperty(value = "签收状态：PENDING-待签收，SIGNED-已签收，REJECTED-已拒绝")
    @NotBlank(message = "签收状态不能为空")
    private String signatureStatus;

    @ApiModelProperty(value = "拒绝原因")
    private String rejectReason;

    @ApiModelProperty(value = "签收设备类型：MOBILE-手机，TABLET-平板，PC-电脑")
    private String deviceType;

    @ApiModelProperty(value = "签收设备信息")
    private String deviceInfo;

    @ApiModelProperty(value = "IP地址")
    private String ipAddress;

    @ApiModelProperty(value = "用户代理")
    private String userAgent;

    @ApiModelProperty(value = "是否上传云端：0-否，1-是")
    private Integer cloudUploaded;

    @ApiModelProperty(value = "云端存储路径")
    private String cloudPath;

    @ApiModelProperty(value = "云端文件ID")
    private String cloudFileId;

    @ApiModelProperty(value = "云端上传时间")
    private LocalDateTime cloudUploadTime;

    @ApiModelProperty(value = "审核状态：PENDING-待审核，APPROVED-已通过，REJECTED-已拒绝")
    private String auditStatus;

    @ApiModelProperty(value = "审核人ID")
    private Long auditUserId;

    @ApiModelProperty(value = "审核人姓名")
    private String auditUserName;

    @ApiModelProperty(value = "审核时间")
    private LocalDateTime auditTime;

    @ApiModelProperty(value = "审核备注")
    private String auditRemark;
}
