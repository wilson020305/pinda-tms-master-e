package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.cargo.entity.CargoCategory;
import com.itheima.pinda.cargo.service.ICargoCategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 货物分类管理控制器
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/cargo/category")
@Api(tags = "货物分类管理")
public class CargoCategoryController {
    
    @Autowired
    private ICargoCategoryService cargoCategoryService;
    
    @ApiOperation("分页查询货物分类")
    @GetMapping("/page")
    public Result selectCategoryPage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("分类名称") @RequestParam(required = false) String name,
            @ApiParam("分类编码") @RequestParam(required = false) String code,
            @ApiParam("父级分类ID") @RequestParam(required = false) Long parentId,
            @ApiParam("状态") @RequestParam(required = false) String status) {
        
        Page<CargoCategory> page = new Page<>(current, size);
        IPage<CargoCategory> result = cargoCategoryService.selectCategoryPage(page, name, code, parentId, status);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("获取货物分类树")
    @GetMapping("/tree")
    public Result selectCategoryTree(
            @ApiParam("父级分类ID") @RequestParam(required = false) Long parentId) {
        List<CargoCategory> tree = cargoCategoryService.selectCategoryTree(parentId);
        return Result.ok().put("data", tree);
    }
    
    @ApiOperation("获取所有货物分类")
    @GetMapping("/list")
    public Result selectAllCategories() {
        List<CargoCategory> categories = cargoCategoryService.selectAllCategories();
        return Result.ok().put("data", categories);
    }
    
    @ApiOperation("根据ID查询货物分类")
    @GetMapping("/{id}")
    public Result selectById(@ApiParam("分类ID") @PathVariable Long id) {
        CargoCategory category = cargoCategoryService.getById(id);
        return Result.ok().put("data", category);
    }
    
    @ApiOperation("新增货物分类")
    @PostMapping
    public Result saveCategory(@Valid @RequestBody CargoCategory category) {
        boolean result = cargoCategoryService.saveCategory(category);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("更新货物分类")
    @PutMapping("/{id}")
    public Result updateCategory(@ApiParam("分类ID") @PathVariable Long id, @Valid @RequestBody CargoCategory category) {
        // 确保分类ID与路径参数一致
        category.setId(id);
        boolean result = cargoCategoryService.updateCategory(category);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("删除货物分类")
    @DeleteMapping("/{id}")
    public Result deleteCategory(@ApiParam("分类ID") @PathVariable Long id) {
        boolean result = cargoCategoryService.deleteCategory(id);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("批量删除货物分类")
    @DeleteMapping("/batch")
    public Result batchDeleteCategories(@ApiParam("分类ID列表") @RequestBody List<Long> ids) {
        boolean result = cargoCategoryService.batchDeleteCategories(ids);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("更新分类状态")
    @PutMapping("/{id}/status")
    public Result updateStatus(@ApiParam("分类ID") @PathVariable Long id,
                                  @ApiParam("状态") @RequestParam String status) {
        boolean result = cargoCategoryService.updateStatus(id, status);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("获取危险品分类")
    @GetMapping("/dangerous")
    public Result selectDangerousCategories() {
        List<CargoCategory> categories = cargoCategoryService.selectDangerousCategories();
        return Result.ok().put("data", categories);
    }
    
    @ApiOperation("验证分类编码唯一性")
    @GetMapping("/validate/code")
    public Result validateCode(@ApiParam("分类编码") @RequestParam String code,
                                  @ApiParam("排除的分类ID") @RequestParam(required = false) Long excludeId) {
        boolean isValid = cargoCategoryService.validateCode(code, excludeId);
        return Result.ok().put("data", isValid);
    }
}
