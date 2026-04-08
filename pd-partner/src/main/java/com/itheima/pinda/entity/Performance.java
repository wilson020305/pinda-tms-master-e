package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.PerformanceLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_partner_performance")
public class Performance implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("partner_id")
    private Long partnerId;

    @TableField("evaluation_period")
    private String evaluationPeriod; // yyyy-MM

    @TableField("overall_score")
    private java.math.BigDecimal overallScore;

    @TableField("service_quality_score")
    private java.math.BigDecimal serviceQualityScore;

    @TableField("delivery_timeliness_score")
    private java.math.BigDecimal deliveryTimelinessScore;

    @TableField("cost_effectiveness_score")
    private java.math.BigDecimal costEffectivenessScore;

    @TableField("cooperation_attitude_score")
    private java.math.BigDecimal cooperationAttitudeScore;

    @TableField("evaluation_level")
    private PerformanceLevel evaluationLevel;

    @TableField("evaluation_comment")
    private String evaluationComment;

    @TableField("evaluator_id")
    private Long evaluatorId;

    @TableField("evaluation_time")
    private LocalDateTime evaluationTime;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}

