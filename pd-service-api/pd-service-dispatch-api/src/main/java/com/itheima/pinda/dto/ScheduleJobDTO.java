package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 定时任务DTO
 * 由于没有引入 Mybatis-Plus 和 Entity，这里简化定义，仅保留传输所需字段
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "定时任务")
public class ScheduleJobDTO implements Serializable {

    private String id;
    private Long creator;
    private Date createDate;
    private String beanName;
    private String params;
    private String cronExpression;
    private Integer status;
    private String remark;
    private String businessId;
    private Long updater;
    private Date updateDate;

}
