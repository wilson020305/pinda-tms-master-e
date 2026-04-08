package com.itheima.pinda.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

/**
 * 货物类型查询数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
public class CargoTypeQueryDTO {

    /**
     * 页码
     */
    @Min(value = 1, message = "页码必须大于0")
    private Integer page = 1;

    /**
     * 页大小
     */
    @Min(value = 1, message = "页大小必须大于0")
    private Integer pageSize = 10;

    /**
     * 类型编码
     */
    @Size(max = 50, message = "类型编码长度不能超过50个字符")
    private String typeCode;

    /**
     * 类型名称
     */
    @Size(max = 100, message = "类型名称长度不能超过100个字符")
    private String typeName;

    /**
     * 货物分类
     */
    @Size(max = 20, message = "货物分类长度不能超过20个字符")
    private String category;

    /**
     * 状态
     */
    @Size(max = 20, message = "状态长度不能超过20个字符")
    private String status;

    /**
     * 父类型ID
     */
    private Long parentId;

    /**
     * 类型层级
     */
    private Integer level;

    /**
     * 是否危险品
     */
    private Boolean isDangerous;

    /**
     * 排序字段
     */
    private String sortField = "sort";

    /**
     * 排序方向
     */
    private String sortOrder = "asc";
}
