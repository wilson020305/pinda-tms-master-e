package com.itheima.pinda.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import com.itheima.pinda.annotation.RequirePermission;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 字典管理控制器
 * 
 * @author pinda-tms
 */
@Slf4j
@Api(tags = "字典管理")
@RestController
@RequestMapping("/authority/dictionary")
@RequirePermission("system:dict:manage")
public class DictionaryController {

    /**
     * 分页查询字典列表
     */
    @ApiOperation(value = "分页查询字典列表", notes = "根据条件分页查询字典信息")
    @GetMapping("/page")
    public Map<String, Object> getDictionaryPage(
            @ApiParam(value = "页码", required = true) @RequestParam(defaultValue = "1") Integer current,
            @ApiParam(value = "每页大小", required = true) @RequestParam(defaultValue = "10") Integer size,
            @ApiParam(value = "字典名称") @RequestParam(required = false) String name,
            @ApiParam(value = "字典编码") @RequestParam(required = false) String code) {
        
        log.info("分页查询字典列表，页码: {}, 每页大小: {}, 字典名称: {}, 字典编码: {}", current, size, name, code);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        
        // 模拟分页数据
        Map<String, Object> data = new HashMap<>();
        data.put("current", current);
        data.put("size", size);
        data.put("total", 2);
        data.put("pages", 1);
        
        // 模拟字典列表数据
        data.put("records", new Object[]{
            new HashMap<String, Object>() {{
                put("id", "1");
                put("name", "用户状态");
                put("code", "user_status");
                put("description", "用户状态字典");
                put("status", "active");
                put("createTime", System.currentTimeMillis());
            }},
            new HashMap<String, Object>() {{
                put("id", "2");
                put("name", "角色状态");
                put("code", "role_status");
                put("description", "角色状态字典");
                put("status", "active");
                put("createTime", System.currentTimeMillis());
            }}
        });
        
        result.put("data", data);
        return result;
    }

    /**
     * 创建字典
     */
    @ApiOperation(value = "创建字典", notes = "创建新字典")
    @PostMapping
    public Map<String, Object> createDictionary(@RequestBody Map<String, Object> dictionaryData) {
        log.info("创建字典，字典数据: {}", dictionaryData);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "字典创建成功");
        result.put("data", new HashMap<String, Object>() {{
            put("id", "3");
            put("name", dictionaryData.get("name"));
            put("code", dictionaryData.get("code"));
            put("description", dictionaryData.get("description"));
            put("status", "active");
            put("createTime", System.currentTimeMillis());
        }});
        
        return result;
    }

    /**
     * 更新字典
     */
    @ApiOperation(value = "更新字典", notes = "更新现有字典信息")
    @PutMapping
    public Map<String, Object> updateDictionary(@RequestBody Map<String, Object> dictionaryData) {
        log.info("更新字典，字典数据: {}", dictionaryData);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "字典更新成功");
        result.put("data", dictionaryData);
        
        return result;
    }

    /**
     * 删除字典
     */
    @ApiOperation(value = "删除字典", notes = "根据ID删除字典")
    @DeleteMapping
    public Map<String, Object> deleteDictionary(@RequestBody Map<String, Object> requestData) {
        String id = (String) requestData.get("id");
        log.info("删除字典，字典ID: {}", id);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "字典删除成功");
        result.put("data", null);
        
        return result;
    }

    /**
     * 根据ID查询字典详情
     */
    @ApiOperation(value = "查询字典详情", notes = "根据ID查询字典详细信息")
    @GetMapping("/{id}")
    public Map<String, Object> getDictionaryById(@PathVariable String id) {
        log.info("查询字典详情，字典ID: {}", id);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", new HashMap<String, Object>() {{
            put("id", id);
            put("name", "用户状态");
            put("code", "user_status");
            put("description", "用户状态字典");
            put("status", "active");
            put("createTime", System.currentTimeMillis());
        }});
        
        return result;
    }
}
