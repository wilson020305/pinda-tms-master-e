package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.annotation.RequirePermission;
import com.itheima.pinda.entity.SystemParam;
import com.itheima.pinda.service.ISystemParamService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Api(tags = "系统参数管理")
@RestController
@RequestMapping("/authority/systemParam")
@RequirePermission("system:param:manage")
public class SystemParamController {

    @Autowired
    private ISystemParamService systemParamService;

    @ApiOperation(value = "分页查询系统参数", notes = "根据条件分页查询系统参数")
    @GetMapping("/page")
    public Map<String, Object> getParamPage(
            @ApiParam(value = "页码", required = true) @RequestParam(defaultValue = "1") Integer current,
            @ApiParam(value = "每页大小", required = true) @RequestParam(defaultValue = "10") Integer size,
            @ApiParam(value = "参数名称") @RequestParam(required = false) String name,
            @ApiParam(value = "参数编码") @RequestParam(required = false) String code) {
        try {
            LambdaQueryWrapper<SystemParam> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(SystemParam::getIsDeleted, 0);
            if (StringUtils.hasText(name)) {
                wrapper.like(SystemParam::getName, name.trim());
            }
            if (StringUtils.hasText(code)) {
                wrapper.like(SystemParam::getCode, code.trim());
            }
            IPage<SystemParam> page = systemParamService.page(new Page<>(current, size), wrapper);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "查询成功");
            Map<String, Object> data = new HashMap<>();
            data.put("current", current);
            data.put("size", size);
            data.put("total", page.getTotal());
            data.put("pages", page.getPages());
            data.put("records", page.getRecords());
            result.put("data", data);
            return result;
        } catch (Exception e) {
            log.error("系统参数分页查询失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "查询失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "创建系统参数", notes = "创建系统参数")
    @PostMapping
    public Map<String, Object> createParam(@RequestBody SystemParam paramData) {
        try {
            LocalDateTime now = LocalDateTime.now();
            paramData.setCreateTime(now);
            paramData.setUpdateTime(now);
            if (!StringUtils.hasText(paramData.getStatus())) {
                paramData.setStatus("ACTIVE");
            }
            if (paramData.getIsDeleted() == null) {
                paramData.setIsDeleted(0);
            }
            systemParamService.save(paramData);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "系统参数创建成功");
            result.put("data", paramData);
            return result;
        } catch (Exception e) {
            log.error("系统参数创建失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "创建失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "更新系统参数", notes = "更新系统参数")
    @PutMapping
    public Map<String, Object> updateParam(@RequestBody SystemParam paramData) {
        try {
            paramData.setUpdateTime(LocalDateTime.now());
            systemParamService.updateById(paramData);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "系统参数更新成功");
            result.put("data", paramData);
            return result;
        } catch (Exception e) {
            log.error("系统参数更新失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "更新失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "删除系统参数", notes = "根据ID删除系统参数")
    @DeleteMapping
    public Map<String, Object> deleteParam(@RequestBody Map<String, Object> requestData) {
        try {
            Object id = requestData.get("id");
            if (id != null) {
                SystemParam param = new SystemParam();
                param.setId(Long.valueOf(id.toString()));
                param.setIsDeleted(1);
                param.setUpdateTime(LocalDateTime.now());
                systemParamService.updateById(param);
            }
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "系统参数删除成功");
            result.put("data", null);
            return result;
        } catch (Exception e) {
            log.error("系统参数删除失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "删除失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "查询系统参数详情", notes = "根据ID查询系统参数")
    @GetMapping("/{id}")
    public Map<String, Object> getParamById(@PathVariable String id) {
        try {
            SystemParam param = systemParamService.getById(id);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "查询成功");
            result.put("data", param);
            return result;
        } catch (Exception e) {
            log.error("系统参数详情查询失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "查询失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }
}
