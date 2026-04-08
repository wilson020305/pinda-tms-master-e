package com.itheima.pinda.cargo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.cargo.entity.CargoCategory;
import com.itheima.pinda.cargo.mapper.CargoCategoryMapper;
import com.itheima.pinda.cargo.service.ICargoCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 货物分类服务实现类
 */
@Slf4j
@Service
public class CargoCategoryServiceImpl extends ServiceImpl<CargoCategoryMapper, CargoCategory> implements ICargoCategoryService {
    
    @Override
    public IPage<CargoCategory> selectCategoryPage(Page<CargoCategory> page, String name, String code, Long parentId, String status) {
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(name)) {
            wrapper.like(CargoCategory::getName, name);
        }
        if (StringUtils.hasText(code)) {
            wrapper.like(CargoCategory::getCode, code);
        }
        if (parentId != null) {
            wrapper.eq(CargoCategory::getParentId, parentId);
        }
        if (StringUtils.hasText(status)) {
            wrapper.eq(CargoCategory::getStatus, status);
        }
        
        wrapper.orderByAsc(CargoCategory::getSortOrder);
        return this.page(page, wrapper);
    }
    
    @Override
    public List<CargoCategory> selectCategoryTree(Long parentId) {
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        if (parentId != null) {
            wrapper.eq(CargoCategory::getParentId, parentId);
        } else {
            wrapper.isNull(CargoCategory::getParentId);
        }
        wrapper.eq(CargoCategory::getStatus, "ACTIVE");
        wrapper.orderByAsc(CargoCategory::getSortOrder);
        
        List<CargoCategory> categories = this.list(wrapper);
        return buildCategoryTree(categories, parentId);
    }
    
    @Override
    public List<CargoCategory> selectAllCategories() {
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CargoCategory::getStatus, "ACTIVE");
        wrapper.orderByAsc(CargoCategory::getSortOrder);
        return this.list(wrapper);
    }
    
    @Override
    public boolean saveCategory(CargoCategory category) {
        // 设置默认值
        if (category.getStatus() == null) {
            category.setStatus("ACTIVE");
        }
        if (category.getLevel() == null) {
            category.setLevel(1);
        }
        if (category.getSortOrder() == null) {
            category.setSortOrder(0);
        }
        if (category.getIsDangerous() == null) {
            category.setIsDangerous(false);
        }
        
        return this.save(category);
    }
    
    @Override
    public boolean updateCategory(CargoCategory category) {
        return this.updateById(category);
    }
    
    @Override
    public boolean deleteCategory(Long id) {
        // 检查是否有子分类
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CargoCategory::getParentId, id);
        long childCount = this.count(wrapper);
        
        if (childCount > 0) {
            throw new RuntimeException("该分类下还有子分类，无法删除");
        }
        
        return this.removeById(id);
    }
    
    @Override
    public boolean batchDeleteCategories(List<Long> ids) {
        // 检查是否有子分类
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(CargoCategory::getParentId, ids);
        long childCount = this.count(wrapper);
        
        if (childCount > 0) {
            throw new RuntimeException("选中的分类中还有子分类，无法删除");
        }
        
        return this.removeByIds(ids);
    }
    
    @Override
    public boolean updateStatus(Long id, String status) {
        CargoCategory category = new CargoCategory();
        category.setId(id);
        category.setStatus(status);
        return this.updateById(category);
    }
    
    @Override
    public List<CargoCategory> selectDangerousCategories() {
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CargoCategory::getIsDangerous, true);
        wrapper.eq(CargoCategory::getStatus, "ACTIVE");
        wrapper.orderByAsc(CargoCategory::getSortOrder);
        return this.list(wrapper);
    }
    
    @Override
    public boolean validateCode(String code, Long excludeId) {
        LambdaQueryWrapper<CargoCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CargoCategory::getCode, code);
        if (excludeId != null) {
            wrapper.ne(CargoCategory::getId, excludeId);
        }
        return this.count(wrapper) == 0;
    }
    
    /**
     * 构建分类树
     */
    private List<CargoCategory> buildCategoryTree(List<CargoCategory> categories, Long parentId) {
        List<CargoCategory> tree = new ArrayList<>();
        
        for (CargoCategory category : categories) {
            if ((parentId == null && category.getParentId() == null) || 
                (parentId != null && parentId.equals(category.getParentId()))) {
                
                // 递归查找子分类
                List<CargoCategory> children = buildCategoryTree(categories, category.getId());
                // 这里可以设置children属性，如果实体类有的话
                
                tree.add(category);
            }
        }
        
        return tree;
    }
}
