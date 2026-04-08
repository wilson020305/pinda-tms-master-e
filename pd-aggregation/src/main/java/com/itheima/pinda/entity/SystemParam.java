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
@TableName("pd_system_param")
@ApiModel(value = "SystemParam", description = "系统参数")
public class SystemParam implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("参数ID")
    private Long id;

    @TableField("name")
    @ApiModelProperty("参数名称")
    private String name;

    @TableField("code")
    @ApiModelProperty("参数编码")
    private String code;

    @TableField("value")
    @ApiModelProperty("参数值")
    private String value;

    @TableField("description")
    @ApiModelProperty("描述")
    private String description;

    @TableField("status")
    @ApiModelProperty("状态")
    private String status;

    @TableField("create_user")
    @ApiModelProperty("创建人")
    private Long createUser;

    @TableField("update_user")
    @ApiModelProperty("更新人")
    private Long updateUser;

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
