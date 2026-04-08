package com.itheima.pinda.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 地区数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
public class RegionDTO {

    /**
     * 主键ID
     */
    private String id;

    /**
     * 地区名称
     */
    @NotBlank(message = "地区名称不能为空")
    @Size(max = 50, message = "地区名称长度不能超过50个字符")
    private String regionName;

    /**
     * 地区编码
     */
    @Size(max = 20, message = "地区编码长度不能超过20个字符")
    private String regionCode;

    /**
     * 父级地区ID
     */
    private String parentId;

    /**
     * 地区级别：1-省，2-市，3-区县
     */
    @NotNull(message = "地区级别不能为空")
    private Integer level;

    /**
     * 排序
     */
    private Integer sortOrder;

    /**
     * 状态：1-正常，0-禁用
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private String createUser;

    /**
     * 更新人
     */
    private String updateUser;
}
