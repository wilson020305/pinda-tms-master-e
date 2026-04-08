package com.itheima.pinda.performance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 报表记录实体
 */
@Data
@TableName("pd_report_record")
@ApiModel(value = "ReportRecord", description = "报表记录")
public class ReportRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("报表记录编码")
    @NotBlank(message = "报表记录编码不能为空")
    private String reportRecordCode;

    @ApiModelProperty("报表模板编码")
    @NotBlank(message = "报表模板编码不能为空")
    private String templateCode;

    @ApiModelProperty("报表名称")
    @NotBlank(message = "报表名称不能为空")
    private String reportName;

    @ApiModelProperty("报表类型")
    @NotBlank(message = "报表类型不能为空")
    private String reportType; // PERFORMANCE-绩效报表, OPERATION-运营报表, FINANCIAL-财务报表, CUSTOMER-客户报表

    @ApiModelProperty("报表格式")
    @NotBlank(message = "报表格式不能为空")
    private String reportFormat; // EXCEL, PDF, HTML, CSV

    @ApiModelProperty("生成参数")
    private String generationParams;

    @ApiModelProperty("报表文件路径")
    private String reportFilePath;

    @ApiModelProperty("报表文件大小")
    private Long fileSize;

    @ApiModelProperty("生成状态")
    @NotBlank(message = "生成状态不能为空")
    private String generationStatus; // PENDING-待生成, PROCESSING-生成中, COMPLETED-已完成, FAILED-失败

    @ApiModelProperty("生成时间")
    private LocalDateTime generationTime;

    @ApiModelProperty("生成人")
    private String generationUser;

    @ApiModelProperty("下载次数")
    private Integer downloadCount;

    @ApiModelProperty("最后下载时间")
    private LocalDateTime lastDownloadTime;

    @ApiModelProperty("最后下载人")
    private String lastDownloadUser;

    @ApiModelProperty("过期时间")
    private LocalDateTime expireTime;

    @ApiModelProperty("备注")
    private String remark;
}
