package com.itheima.pinda.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 货物类型数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
public class CargoTypeDTO {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 货物类型编码
     */
    @NotBlank(message = "货物类型编码不能为空")
    @Size(max = 50, message = "货物类型编码长度不能超过50个字符")
    private String typeCode;

    /**
     * 货物类型名称
     */
    @NotBlank(message = "货物类型名称不能为空")
    @Size(max = 100, message = "货物类型名称长度不能超过100个字符")
    private String typeName;

    /**
     * 货物分类
     */
    @NotBlank(message = "货物分类不能为空")
    @Size(max = 20, message = "货物分类长度不能超过20个字符")
    private String category;

    /**
     * 父类型ID
     */
    private Long parentId;

    /**
     * 类型层级
     */
    @NotNull(message = "类型层级不能为空")
    private Integer level;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 类型描述
     */
    @Size(max = 500, message = "类型描述长度不能超过500个字符")
    private String description;

    /**
     * 是否危险品
     */
    private Boolean isDangerous;

    /**
     * 运输要求
     */
    @Size(max = 200, message = "运输要求长度不能超过200个字符")
    private String transportRequirements;

    /**
     * 存储要求
     */
    @Size(max = 200, message = "存储要求长度不能超过200个字符")
    private String storageRequirements;

    /**
     * 状态
     */
    private String status;

    /**
     * 备注
     */
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;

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
    private Long createUser;

    /**
     * 更新人
     */
    private Long updateUser;
}
