package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_data_fix_task")
@ApiModel(value = "DataFixTask", description = "数据维护任务")
public class DataFixTask implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("任务ID")
    private Long id;

    @TableField("task_code")
    @ApiModelProperty("任务编码")
    private String taskCode;

    @TableField("type")
    @ApiModelProperty("任务类型")
    private String type;

    @TableField("business_key")
    @ApiModelProperty("业务主键")
    private String businessKey;

    @TableField("description")
    @ApiModelProperty("描述")
    private String description;

    @TableField("payload")
    @ApiModelProperty("任务数据")
    private String payload;

    @TableField("status")
    @ApiModelProperty("状态")
    private String status;

    @TableField("result")
    @ApiModelProperty("结果信息")
    private String result;

    @TableField("operator_id")
    @ApiModelProperty("操作人")
    private Long operatorId;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @ApiModelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @ApiModelProperty("更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField("is_deleted")
    @TableLogic
    @ApiModelProperty("是否删除")
    private Integer isDeleted;
}
