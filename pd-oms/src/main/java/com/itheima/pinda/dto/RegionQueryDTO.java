package com.itheima.pinda.dto;

import lombok.Data;

/**
 * 地区查询数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
public class RegionQueryDTO {

    /**
     * 页码
     */
    private Integer page = 1;

    /**
     * 页大小
     */
    private Integer pageSize = 10;

    /**
     * 地区名称
     */
    private String regionName;

    /**
     * 地区编码
     */
    private String regionCode;

    /**
     * 父级地区ID
     */
    private String parentId;

    /**
     * 地区级别：1-省，2-市，3-区县
     */
    private Integer level;

    /**
     * 状态：1-正常，0-禁用
     */
    private Integer status;
}
