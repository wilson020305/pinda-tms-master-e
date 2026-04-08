package com.itheima.pinda.dto;

import lombok.Data;

/**
 * 地址查询数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
public class AddressQueryDTO {

    /**
     * 页码
     */
    private Integer page = 1;

    /**
     * 页大小
     */
    private Integer pageSize = 10;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 地址类型：1-发货地址，2-收货地址
     */
    private Integer addressType;

    /**
     * 联系人姓名
     */
    private String contactName;

    /**
     * 联系人电话
     */
    private String contactPhone;

    /**
     * 省份ID
     */
    private String provinceId;

    /**
     * 城市ID
     */
    private String cityId;

    /**
     * 区县ID
     */
    private String countyId;

    /**
     * 是否默认地址：1-是，0-否
     */
    private Integer isDefault;

    /**
     * 状态：1-正常，0-禁用
     */
    private Integer status;
}
