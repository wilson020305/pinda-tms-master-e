package com.itheima.pinda.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * 合作伙伴统计VO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PartnerStatisticsVO", description = "合作伙伴统计信息")
public class PartnerStatisticsVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 总数量
     */
    @ApiModelProperty(value = "总数量", example = "150")
    private Integer totalCount;

    /**
     * 正常数量
     */
    @ApiModelProperty(value = "正常数量", example = "120")
    private Integer activeCount;

    /**
     * 暂停数量
     */
    @ApiModelProperty(value = "暂停数量", example = "20")
    private Integer suspendedCount;

    /**
     * 黑名单数量
     */
    @ApiModelProperty(value = "黑名单数量", example = "10")
    private Integer blacklistCount;

    /**
     * 客户数量
     */
    @ApiModelProperty(value = "客户数量", example = "80")
    private Integer customerCount;

    /**
     * 承运商数量
     */
    @ApiModelProperty(value = "承运商数量", example = "50")
    private Integer carrierCount;

    /**
     * 供应商数量
     */
    @ApiModelProperty(value = "供应商数量", example = "20")
    private Integer supplierCount;

    /**
     * 月度新增数量
     */
    @ApiModelProperty(value = "月度新增数量", example = "15")
    private Integer monthlyGrowth;

    /**
     * 类型统计
     */
    @ApiModelProperty(value = "类型统计")
    private Map<String, Integer> typeStatistics;

    /**
     * 状态统计
     */
    @ApiModelProperty(value = "状态统计")
    private Map<String, Integer> statusStatistics;
}
