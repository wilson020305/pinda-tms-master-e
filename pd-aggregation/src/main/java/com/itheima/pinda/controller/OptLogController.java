package com.itheima.pinda.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 操作日志控制器
 * 
 * @author pinda-tms
 */
@Slf4j
@Api(tags = "操作日志")
@RestController
@RequestMapping("/authority/optLog")
public class OptLogController {

    /**
     * 分页查询操作日志
     */
    @ApiOperation(value = "分页查询操作日志", notes = "根据条件分页查询操作日志信息")
    @GetMapping("/page")
    public Map<String, Object> getOptLogPage(
            @ApiParam(value = "页码", required = true) @RequestParam(defaultValue = "1") Integer current,
            @ApiParam(value = "每页大小", required = true) @RequestParam(defaultValue = "10") Integer size,
            @ApiParam(value = "操作人") @RequestParam(required = false) String operator,
            @ApiParam(value = "操作类型") @RequestParam(required = false) String type) {
        
        log.info("分页查询操作日志，页码: {}, 每页大小: {}, 操作人: {}, 操作类型: {}", current, size, operator, type);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        
        // 模拟分页数据
        Map<String, Object> data = new HashMap<>();
        data.put("current", current);
        data.put("size", size);
        data.put("total", 2);
        data.put("pages", 1);
        
        // 模拟操作日志数据
        data.put("records", new Object[]{
            new HashMap<String, Object>() {{
                put("id", "1");
                put("operator", "admin");
                put("type", "新增");
                put("description", "新增用户：张三");
                put("ip", "192.168.1.100");
                put("optTime", System.currentTimeMillis());
            }},
            new HashMap<String, Object>() {{
                put("id", "2");
                put("operator", "user1");
                put("type", "修改");
                put("description", "修改角色：普通用户");
                put("ip", "192.168.1.101");
                put("optTime", System.currentTimeMillis());
            }}
        });
        
        result.put("data", data);
        return result;
    }

    /**
     * 清空操作日志
     */
    @ApiOperation(value = "清空操作日志", notes = "清空所有操作日志")
    @DeleteMapping("/clear")
    public Map<String, Object> clearOptLog() {
        log.info("清空操作日志");
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "操作日志清空成功");
        result.put("data", null);
        
        return result;
    }
}
