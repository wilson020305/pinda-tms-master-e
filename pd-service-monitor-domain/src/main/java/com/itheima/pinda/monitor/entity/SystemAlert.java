package com.itheima.pinda.monitor.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 系统告警实体
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_system_alert")
public class SystemAlert {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 告警编码
     */
    private String alertCode;

    /**
     * 告警名称
     */
    private String alertName;

    /**
     * 告警类型
     */
    private String alertType;

    /**
     * 告警级别：1-低，2-中，3-高，4-紧急
     */
    private Integer alertLevel;

    /**
     * 告警来源
     */
    private String alertSource;

    /**
     * 告警内容
     */
    private String alertContent;

    /**
     * 告警详情
     */
    private String alertDetail;

    /**
     * 告警状态：1-未处理，2-处理中，3-已处理，4-已忽略
     */
    private Integer status;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 处理时间
     */
    private LocalDateTime handleTime;

    /**
     * 处理结果
     */
    private String handleResult;

    /**
     * 通知状态：1-未通知，2-已通知
     */
    private Integer notifyStatus;

    /**
     * 通知方式：EMAIL,SMS,DINGTALK,WECHAT
     */
    private String notifyType;

    /**
     * 通知时间
     */
    private LocalDateTime notifyTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
