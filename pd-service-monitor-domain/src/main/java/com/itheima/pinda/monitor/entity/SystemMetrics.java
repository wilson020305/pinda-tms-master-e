package com.itheima.pinda.monitor.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 系统指标实体
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_system_metrics")
public class SystemMetrics {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 指标编码
     */
    private String metricsCode;

    /**
     * 指标名称
     */
    private String metricsName;

    /**
     * 指标类型：CPU,MEMORY,DISK,NETWORK,APPLICATION
     */
    private String metricsType;

    /**
     * 指标值
     */
    private Double metricsValue;

    /**
     * 指标单位
     */
    private String unit;

    /**
     * 阈值上限
     */
    private Double thresholdMax;

    /**
     * 阈值下限
     */
    private Double thresholdMin;

    /**
     * 告警状态：1-正常，2-警告，3-严重
     */
    private Integer alertStatus;

    /**
     * 服务名称
     */
    private String serviceName;

    /**
     * 实例ID
     */
    private String instanceId;

    /**
     * 采集时间
     */
    private LocalDateTime collectTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
