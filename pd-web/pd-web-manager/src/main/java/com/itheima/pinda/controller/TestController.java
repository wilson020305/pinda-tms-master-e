package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.webManager.TransportOrderQueryDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.feign.webManager.WebManagerFeign;
import feign.FeignException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 测试控制器
 * 用于验证WebManagerFeign连接和配置
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
@Slf4j
@RestController
@RequestMapping("/test")
@Api(tags = "测试接口")
public class TestController {

    @Autowired
    private WebManagerFeign webManagerFeign;

    @ApiOperation("测试WebManagerFeign连接")
    @GetMapping("/feign")
    public Map<String, Object> testFeign() {
        Map<String, Object> result = new HashMap<>();
        try {
            log.info("开始测试WebManagerFeign连接...");
            
            TransportOrderQueryDTO dto = new TransportOrderQueryDTO();
            dto.setPage(1);
            dto.setPageSize(1);
            
            PageResponse response = webManagerFeign.findTransportOrderByPage(dto);
            
            result.put("success", true);
            result.put("message", "WebManagerFeign连接成功");
            result.put("data", response);
            
            log.info("WebManagerFeign连接测试成功");
            
        } catch (FeignException e) {
            log.error("WebManagerFeign连接测试失败(Feign异常): status={}, message={}", e.status(), e.getMessage(), e);
            result.put("success", false);
            result.put("message", "WebManagerFeign连接失败: " + e.getMessage());
            result.put("error", "FeignException");
            result.put("status", e.status());
        } catch (Exception e) {
            log.error("WebManagerFeign连接测试失败: {}", e.getMessage(), e);
            result.put("success", false);
            result.put("message", "WebManagerFeign连接失败: " + e.getMessage());
            result.put("error", e.getClass().getSimpleName());
        }
        
        return result;
    }

    @ApiOperation("健康检查")
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("timestamp", System.currentTimeMillis());
        result.put("service", "pd-web-manager");
        return result;
    }

    @ApiOperation("测试运单分页接口")
    @PostMapping("/transport-order/page")
    public Map<String, Object> testTransportOrderPage() {
        Map<String, Object> result = new HashMap<>();
        try {
            log.info("开始测试运单分页接口...");
            
            TransportOrderQueryDTO dto = new TransportOrderQueryDTO();
            dto.setPage(1);
            dto.setPageSize(10);
            
            PageResponse response = webManagerFeign.findTransportOrderByPage(dto);
            
            result.put("success", true);
            result.put("message", "运单分页接口测试成功");
            result.put("totalCount", response.getCounts());
            result.put("itemSize", response.getItems() != null ? response.getItems().size() : 0);
            
            log.info("运单分页接口测试成功，总数: {}", response.getCounts());
            
        } catch (FeignException e) {
            log.error("运单分页接口测试失败(Feign异常): status={}, message={}", e.status(), e.getMessage(), e);
            result.put("success", false);
            result.put("message", "运单分页接口测试失败: " + e.getMessage());
            result.put("error", "FeignException");
            result.put("status", e.status());
        } catch (Exception e) {
            log.error("运单分页接口测试失败: {}", e.getMessage(), e);
            result.put("success", false);
            result.put("message", "运单分页接口测试失败: " + e.getMessage());
            result.put("error", e.getClass().getSimpleName());
        }
        
        return result;
    }
}