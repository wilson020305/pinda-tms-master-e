package com.itheima.pinda.location.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 地理围栏实体类
 * 用于定义和管理地理围栏
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_geofence")
public class Geofence extends SuperEntity<Long> {

    // 重写setId方法以匹配SuperEntity的泛型签名
    @Override
    public Geofence setId(Long id) {
        super.setId(id);
        return this;
    }

    private static final long serialVersionUID = 1L;

    /**
     * 围栏ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 围栏名称
     */
    @NotBlank(message = "围栏名称不能为空")
    private String name;

    /**
     * 围栏类型：CIRCLE-圆形，POLYGON-多边形，ROUTE-路线围栏
     */
    @NotBlank(message = "围栏类型不能为空")
    private String type;

    /**
     * 围栏描述
     */
    private String description;

    /**
     * 中心点经度（圆形围栏时使用）
     */
    private BigDecimal centerLongitude;

    /**
     * 中心点纬度（圆形围栏时使用）
     */
    private BigDecimal centerLatitude;

    /**
     * 半径（米，圆形围栏时使用）
     */
    private Integer radius;

    /**
     * 围栏坐标点（多边形围栏时使用，JSON格式存储）
     */
    private String coordinates;

    /**
     * 路线围栏路径（路线围栏时使用，JSON格式存储）
     */
    private String routePath;

    /**
     * 路线围栏宽度（米，路线围栏时使用）
     */
    private Integer routeWidth;

    /**
     * 触发事件：ENTER-进入，EXIT-离开，BOTH-进入和离开
     */
    @NotBlank(message = "触发事件不能为空")
    private String triggerEvent;

    /**
     * 停留超时时间（秒，0表示不检查停留时间）
     */
    private Integer stayTimeout;

    /**
     * 通知方式：SMS-短信，PUSH-APP推送，EMAIL-邮件，ALL-全部
     */
    @NotBlank(message = "通知方式不能为空")
    private String notifyType;

    /**
     * 通知接收人（JSON格式存储）
     */
    private String notifyReceivers;

    /**
     * 状态：ENABLED-启用，DISABLED-禁用
     */
    private String status;

    /**
     * 关联地点ID
     */
    private Long locationId;

    /**
     * 备注
     */
    private String remark;
}
