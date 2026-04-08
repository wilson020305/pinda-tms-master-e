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
 * 地点信息实体类
 * 用于管理仓库、客户地址等地理信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_location")
public class Location extends SuperEntity<Long> {

    private static final long serialVersionUID = 1L;

    // 重写setId方法以匹配SuperEntity的泛型签名
    @Override
    public Location setId(Long id) {
        super.setId(id);
        return this;
    }

    /**
     * 地点ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 地点名称
     */
    @NotBlank(message = "地点名称不能为空")
    private String name;

    /**
     * 地点类型：WAREHOUSE-仓库，CUSTOMER_ADDRESS-客户地址，DELIVERY_POINT-配送点
     */
    @NotBlank(message = "地点类型不能为空")
    private String type;

    /**
     * 详细地址
     */
    @NotBlank(message = "详细地址不能为空")
    private String address;

    /**
     * 省份
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 区县
     */
    private String district;

    /**
     * 邮政编码
     */
    private String postalCode;

    /**
     * 经度
     */
    @NotNull(message = "经度不能为空")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @NotNull(message = "纬度不能为空")
    private BigDecimal latitude;

    /**
     * 联系人姓名
     */
    private String contactName;

    /**
     * 联系人电话
     */
    private String contactPhone;

    /**
     * 营业时间开始
     */
    private String businessHoursStart;

    /**
     * 营业时间结束
     */
    private String businessHoursEnd;

    /**
     * 装卸要求
     */
    private String loadingRequirements;

    /**
     * 特殊要求
     */
    private String specialRequirements;

    /**
     * 状态：ENABLED-启用，DISABLED-禁用
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 所属客户ID（客户地址时使用）
     */
    private Long customerId;

    /**
     * 所属仓库ID（配送点时使用）
     */
    private Long warehouseId;
}
