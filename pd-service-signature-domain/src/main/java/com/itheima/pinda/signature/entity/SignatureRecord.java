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
 * 签收记录实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_signature_record")
@ApiModel(value = "SignatureRecord", description = "签收记录")
public class SignatureRecord extends SuperEntity<Long> {

    @ApiModelProperty(value = "记录编号")
    @NotBlank(message = "记录编号不能为空")
    private String recordCode;

    @ApiModelProperty(value = "签收ID")
    @NotNull(message = "签收ID不能为空")
    private Long signatureId;

    @ApiModelProperty(value = "签收单号")
    private String signatureCode;

    @ApiModelProperty(value = "操作类型：CREATE-创建，SIGN-签收，REJECT-拒绝，AUDIT-审核，UPLOAD-上传云端")
    @NotBlank(message = "操作类型不能为空")
    private String operationType;

    @ApiModelProperty(value = "操作人ID")
    private Long operatorId;

    @ApiModelProperty(value = "操作人姓名")
    private String operatorName;

    @ApiModelProperty(value = "操作人手机号")
    private String operatorPhone;

    @ApiModelProperty(value = "操作时间")
    @NotNull(message = "操作时间不能为空")
    private LocalDateTime operationTime;

    @ApiModelProperty(value = "操作前状态")
    private String beforeStatus;

    @ApiModelProperty(value = "操作后状态")
    private String afterStatus;

    @ApiModelProperty(value = "操作备注")
    private String operationRemark;

    @ApiModelProperty(value = "操作IP地址")
    private String ipAddress;

    @ApiModelProperty(value = "操作设备信息")
    private String deviceInfo;

    @ApiModelProperty(value = "操作结果：SUCCESS-成功，FAIL-失败")
    private String operationResult;

    @ApiModelProperty(value = "失败原因")
    private String failReason;

    @ApiModelProperty(value = "相关文件路径")
    private String relatedFilePath;

    @ApiModelProperty(value = "相关文件名称")
    private String relatedFileName;
}
