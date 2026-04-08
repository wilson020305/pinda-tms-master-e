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

/**
 * 报表模板实体
 */
@Data
@TableName("pd_report_template")
@ApiModel(value = "ReportTemplate", description = "报表模板")
public class ReportTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("报表模板编码")
    @NotBlank(message = "报表模板编码不能为空")
    private String templateCode;

    @ApiModelProperty("模板名称")
    @NotBlank(message = "模板名称不能为空")
    private String templateName;

    @ApiModelProperty("模板类型")
    @NotBlank(message = "模板类型不能为空")
    private String templateType; // EXCEL-Excel报表, PDF-PDF报表, CHART-图表报表

    @ApiModelProperty("报表类型")
    @NotBlank(message = "报表类型不能为空")
    private String reportType; // PERFORMANCE-绩效报表, OPERATION-运营报表, FINANCIAL-财务报表, CUSTOMER-客户报表

    @ApiModelProperty("模板描述")
    private String description;

    @ApiModelProperty("模板文件路径")
    private String templateFilePath;

    @ApiModelProperty("模板内容")
    private String templateContent;

    @ApiModelProperty("数据源配置")
    private String dataSourceConfig;

    @ApiModelProperty("参数配置")
    private String parameterConfig;

    @ApiModelProperty("样式配置")
    private String styleConfig;

    @ApiModelProperty("是否启用")
    @NotNull(message = "是否启用不能为空")
    private Boolean enabled;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("备注")
    private String remark;
}
