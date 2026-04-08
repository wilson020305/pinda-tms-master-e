package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.annotation.RequirePermission;
import com.itheima.pinda.entity.DataFixTask;
import com.itheima.pinda.service.IDataFixTaskService;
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
@Api(tags = "数据维护")
@RestController
@RequestMapping("/authority/dataFix")
@RequirePermission("system:data:fix")
public class DataFixController {

    @Autowired
    private IDataFixTaskService dataFixTaskService;

    @ApiOperation(value = "分页查询数据维护记录", notes = "根据条件分页查询数据维护记录")
    @GetMapping("/page")
    public Map<String, Object> getFixPage(
            @ApiParam(value = "页码", required = true) @RequestParam(defaultValue = "1") Integer current,
            @ApiParam(value = "每页大小", required = true) @RequestParam(defaultValue = "10") Integer size,
            @ApiParam(value = "关键字") @RequestParam(required = false) String keyword) {
        try {
            LambdaQueryWrapper<DataFixTask> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(DataFixTask::getIsDeleted, 0);
            if (StringUtils.hasText(keyword)) {
                String value = keyword.trim();
                wrapper.and(query -> query.like(DataFixTask::getTaskCode, value)
                        .or().like(DataFixTask::getType, value)
                        .or().like(DataFixTask::getBusinessKey, value)
                        .or().like(DataFixTask::getDescription, value));
            }
            IPage<DataFixTask> page = dataFixTaskService.page(new Page<>(current, size), wrapper);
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
            log.error("数据维护分页查询失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "查询失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "提交数据维护任务", notes = "提交数据维护任务")
    @PostMapping
    public Map<String, Object> createFix(@RequestBody DataFixTask fixData) {
        try {
            LocalDateTime now = LocalDateTime.now();
            fixData.setCreateTime(now);
            fixData.setUpdateTime(now);
            if (!StringUtils.hasText(fixData.getTaskCode())) {
                fixData.setTaskCode("DF" + System.currentTimeMillis());
            }
            if (!StringUtils.hasText(fixData.getStatus())) {
                fixData.setStatus("PENDING");
            }
            if (fixData.getIsDeleted() == null) {
                fixData.setIsDeleted(0);
            }
            dataFixTaskService.save(fixData);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "数据维护任务创建成功");
            result.put("data", fixData);
            return result;
        } catch (Exception e) {
            log.error("数据维护任务创建失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "创建失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "更新数据维护任务", notes = "更新数据维护任务")
    @PutMapping
    public Map<String, Object> updateFix(@RequestBody DataFixTask fixData) {
        try {
            fixData.setUpdateTime(LocalDateTime.now());
            dataFixTaskService.updateById(fixData);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "数据维护任务更新成功");
            result.put("data", fixData);
            return result;
        } catch (Exception e) {
            log.error("数据维护任务更新失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "更新失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "删除数据维护任务", notes = "根据ID删除数据维护任务")
    @DeleteMapping
    public Map<String, Object> deleteFix(@RequestBody Map<String, Object> requestData) {
        try {
            Object id = requestData.get("id");
            if (id != null) {
                DataFixTask task = new DataFixTask();
                task.setId(Long.valueOf(id.toString()));
                task.setIsDeleted(1);
                task.setUpdateTime(LocalDateTime.now());
                dataFixTaskService.updateById(task);
            }
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "数据维护任务删除成功");
            result.put("data", null);
            return result;
        } catch (Exception e) {
            log.error("数据维护任务删除失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "删除失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }

    @ApiOperation(value = "查询数据维护详情", notes = "根据ID查询数据维护详情")
    @GetMapping("/{id}")
    public Map<String, Object> getFixById(@PathVariable String id) {
        try {
            DataFixTask task = dataFixTaskService.getById(id);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "查询成功");
            result.put("data", task);
            return result;
        } catch (Exception e) {
            log.error("数据维护详情查询失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "查询失败: " + e.getMessage());
            result.put("data", null);
            return result;
        }
    }
}
