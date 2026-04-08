package com.itheima.pinda.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 货物查询数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
public class CargoQueryDTO {

    /**
     * 页码
     */
    private Integer page = 1;

    /**
     * 页大小
     */
    private Integer pageSize = 10;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 货物类型ID
     */
    private String cargoTypeId;

    /**
     * 货物名称
     */
    private String cargoName;

    /**
     * 最小重量(kg)
     */
    private BigDecimal minWeight;

    /**
     * 最大重量(kg)
     */
    private BigDecimal maxWeight;

    /**
     * 最小体积(m³)
     */
    private BigDecimal minVolume;

    /**
     * 最大体积(m³)
     */
    private BigDecimal maxVolume;
}
