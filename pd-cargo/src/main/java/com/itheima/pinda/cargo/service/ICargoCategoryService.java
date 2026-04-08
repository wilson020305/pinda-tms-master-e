package com.itheima.pinda.cargo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.cargo.entity.CargoCategory;

import java.util.List;

/**
 * 货物分类服务接口
 */
public interface ICargoCategoryService extends IService<CargoCategory> {
    
    /**
     * 分页查询货物分类
     */
    IPage<CargoCategory> selectCategoryPage(Page<CargoCategory> page, String name, String code, Long parentId, String status);
    
    /**
     * 获取货物分类树
     */
    List<CargoCategory> selectCategoryTree(Long parentId);
    
    /**
     * 获取所有货物分类
     */
    List<CargoCategory> selectAllCategories();
    
    /**
     * 新增货物分类
     */
    boolean saveCategory(CargoCategory category);
    
    /**
     * 更新货物分类
     */
    boolean updateCategory(CargoCategory category);
    
    /**
     * 删除货物分类
     */
    boolean deleteCategory(Long id);
    
    /**
     * 批量删除货物分类
     */
    boolean batchDeleteCategories(List<Long> ids);
    
    /**
     * 更新分类状态
     */
    boolean updateStatus(Long id, String status);
    
    /**
     * 获取危险品分类
     */
    List<CargoCategory> selectDangerousCategories();
    
    /**
     * 验证分类编码唯一性
     */
    boolean validateCode(String code, Long excludeId);
}
