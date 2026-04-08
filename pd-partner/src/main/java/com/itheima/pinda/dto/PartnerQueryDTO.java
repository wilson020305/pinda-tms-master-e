package com.itheima.pinda.dto;

import com.itheima.pinda.enums.PartnerStatus;
import com.itheima.pinda.enums.PartnerType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 合作伙伴查询DTO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PartnerQueryDTO", description = "合作伙伴查询参数")
public class PartnerQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    @ApiModelProperty(value = "页码", example = "1")
    private Long current = 1L;

    /**
     * 每页大小
     */
    @ApiModelProperty(value = "每页大小", example = "10")
    private Long size = 10L;

    /**
     * 合作伙伴类型
     */
    @ApiModelProperty(value = "合作伙伴类型", example = "CUSTOMER")
    private PartnerType partnerType;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态", example = "ACTIVE")
    private PartnerStatus status;

    /**
     * 关键词搜索（名称、联系人、电话）
     */
    @ApiModelProperty(value = "关键词搜索", example = "北京")
    private String keyword;

    /**
     * 省份
     */
    @ApiModelProperty(value = "省份", example = "北京市")
    private String province;

    /**
     * 城市
     */
    @ApiModelProperty(value = "城市", example = "北京市")
    private String city;

    /**
     * 信用等级
     */
    @ApiModelProperty(value = "信用等级", example = "A")
    private String creditLevel;

    /**
     * 开始时间（创建时间范围查询）
     */
    @ApiModelProperty(value = "开始时间", example = "2025-01-01")
    private String startTime;

    /**
     * 结束时间（创建时间范围查询）
     */
    @ApiModelProperty(value = "结束时间", example = "2025-01-31")
    private String endTime;
}
