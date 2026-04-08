package com.itheima.pinda.cargo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.cargo.entity.CargoCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 货物分类Mapper
 */
@Mapper
public interface CargoCategoryMapper extends BaseMapper<CargoCategory> {
    
    /**
     * 分页查询货物分类
     */
    IPage<CargoCategory> selectCategoryPage(Page<CargoCategory> page,
                                           @Param("name") String name,
                                           @Param("code") String code,
                                           @Param("parentId") Long parentId,
                                           @Param("status") String status);
    
    /**
     * 根据父分类ID查询子分类
     */
    List<CargoCategory> selectByParentId(@Param("parentId") Long parentId);
    
    /**
     * 查询所有启用状态的分类
     */
    List<CargoCategory> selectEnabledCategories();
    
    /**
     * 查询分类树结构
     */
    List<CargoCategory> selectCategoryTree();
    
    /**
     * 根据层级查询分类
     */
    List<CargoCategory> selectByLevel(@Param("level") Integer level);
    
    /**
     * 查询危险品分类
     */
    List<CargoCategory> selectDangerousCategories();
}
