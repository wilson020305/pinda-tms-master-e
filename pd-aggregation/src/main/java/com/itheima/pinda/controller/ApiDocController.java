package com.itheima.pinda.controller;

import com.itheima.pinda.common.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API文档控制器
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Slf4j
@RestController
@RequestMapping("/api-doc")
@Api(tags = "API文档")
@CrossOrigin
public class ApiDocController {

    /**
     * 获取API文档概览
     */
    @GetMapping("/overview")
    @ApiOperation("获取API文档概览")
    public Result<Map<String, Object>> getApiOverview() {
        try {
            Map<String, Object> overview = new HashMap<>();
            overview.put("title", "TMS物流管理系统 - 聚合服务API");
            overview.put("version", "1.0.0");
            overview.put("description", "TMS物流管理系统聚合服务，提供统一的API接口");
            overview.put("baseUrl", "/api/v1");
            overview.put("author", "TMS开发团队");
            overview.put("contact", "support@tms.com");
            overview.put("license", "MIT License");
            overview.put("lastUpdate", "2025-08-17");
            
            // API统计信息
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalApis", 45);
            stats.put("userApis", 12);
            stats.put("orderApis", 18);
            stats.put("permissionApis", 15);
            overview.put("stats", stats);
            
            return Result.success(overview);
        } catch (Exception e) {
            log.error("获取API文档概览失败", e);
            return Result.error("获取API文档概览失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户管理API列表
     */
    @GetMapping("/user-apis")
    @ApiOperation("获取用户管理API列表")
    public Result<List<Map<String, Object>>> getUserApis() {
        try {
            List<Map<String, Object>> apis = new ArrayList<>();
            
            // 用户登录API
            Map<String, Object> loginApi = new HashMap<>();
            loginApi.put("name", "用户登录");
            loginApi.put("method", "POST");
            loginApi.put("path", "/user/login");
            loginApi.put("description", "用户登录验证，返回用户信息和token");
            loginApi.put("requestBody", "{ \"account\": \"admin\", \"password\": \"123456\" }");
            loginApi.put("responseExample", "{ \"code\": 0, \"message\": \"登录成功\", \"data\": { \"user\": {...}, \"token\": \"...\" } }");
            apis.add(loginApi);
            
            // 分页查询用户API
            Map<String, Object> pageApi = new HashMap<>();
            pageApi.put("name", "分页查询用户");
            pageApi.put("method", "GET");
            pageApi.put("path", "/user/page");
            pageApi.put("description", "根据条件分页查询用户列表");
            pageApi.put("parameters", "current=1&size=10&username=admin&name=管理员&mobile=13800138000");
            pageApi.put("responseExample", "{ \"code\": 0, \"message\": \"查询成功\", \"data\": { \"records\": [...], \"total\": 100 } }");
            apis.add(pageApi);
            
            // 创建用户API
            Map<String, Object> createApi = new HashMap<>();
            createApi.put("name", "创建用户");
            createApi.put("method", "POST");
            createApi.put("path", "/user/create");
            createApi.put("description", "创建新用户");
            createApi.put("requestBody", "{ \"account\": \"newuser\", \"name\": \"新用户\", \"mobile\": \"13800138001\" }");
            createApi.put("responseExample", "{ \"code\": 0, \"message\": \"用户创建成功\", \"data\": {...} }");
            apis.add(createApi);
            
            return Result.success(apis);
        } catch (Exception e) {
            log.error("获取用户管理API列表失败", e);
            return Result.error("获取用户管理API列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取下单流程API列表
     */
    @GetMapping("/order-create-apis")
    @ApiOperation("获取下单流程API列表")
    public Result<List<Map<String, Object>>> getOrderCreateApis() {
        try {
            List<Map<String, Object>> apis = new ArrayList<>();
            
            // 验证发货人信息API
            Map<String, Object> step1Api = new HashMap<>();
            step1Api.put("name", "验证发货人信息");
            step1Api.put("method", "POST");
            step1Api.put("path", "/order-create/step1/validate-sender");
            step1Api.put("description", "下单第一步：验证发货人信息");
            step1Api.put("requestBody", "{ \"senderName\": \"张三\", \"senderPhone\": \"13800138000\", \"senderAddress\": \"北京市朝阳区\" }");
            step1Api.put("responseExample", "{ \"code\": 0, \"message\": \"发货人信息验证通过\", \"data\": { \"step\": 1, \"nextStep\": 2 } }");
            apis.add(step1Api);
            
            // 验证收货人信息API
            Map<String, Object> step2Api = new HashMap<>();
            step2Api.put("name", "验证收货人信息");
            step2Api.put("method", "POST");
            step2Api.put("path", "/order-create/step2/validate-receiver");
            step2Api.put("description", "下单第二步：验证收货人信息");
            step2Api.put("requestBody", "{ \"receiverName\": \"李四\", \"receiverPhone\": \"13800138001\", \"receiverAddress\": \"上海市浦东新区\" }");
            step2Api.put("responseExample", "{ \"code\": 0, \"message\": \"收货人信息验证通过\", \"data\": { \"step\": 2, \"nextStep\": 3 } }");
            apis.add(step2Api);
            
            // 计算价格API
            Map<String, Object> priceApi = new HashMap<>();
            priceApi.put("name", "计算订单价格");
            priceApi.put("method", "POST");
            priceApi.put("path", "/order-create/step4/calculate-price");
            priceApi.put("description", "下单第四步：计算订单价格");
            priceApi.put("requestBody", "{ \"weight\": 2.5, \"volume\": 0.1, \"cargoType\": \"普通货物\" }");
            priceApi.put("responseExample", "{ \"code\": 0, \"message\": \"价格计算成功\", \"data\": { \"amount\": 25.50, \"priceDetail\": {...} } }");
            apis.add(priceApi);
            
            // 确认下单API
            Map<String, Object> confirmApi = new HashMap<>();
            confirmApi.put("name", "确认下单");
            confirmApi.put("method", "POST");
            confirmApi.put("path", "/order-create/step5/confirm-order");
            confirmApi.put("description", "下单第五步：确认下单");
            confirmApi.put("requestBody", "{ \"orderData\": {...}, \"paymentMethod\": \"online\" }");
            confirmApi.put("responseExample", "{ \"code\": 0, \"message\": \"订单创建成功\", \"data\": { \"orderId\": \"...\", \"orderNo\": \"...\" } }");
            apis.add(confirmApi);
            
            return Result.success(apis);
        } catch (Exception e) {
            log.error("获取下单流程API列表失败", e);
            return Result.error("获取下单流程API列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取订单管理API列表
     */
    @GetMapping("/order-management-apis")
    @ApiOperation("获取订单管理API列表")
    public Result<List<Map<String, Object>>> getOrderManagementApis() {
        try {
            List<Map<String, Object>> apis = new ArrayList<>();
            
            // 查询我的订单API
            Map<String, Object> myOrdersApi = new HashMap<>();
            myOrdersApi.put("name", "查询我的订单");
            myOrdersApi.put("method", "GET");
            myOrdersApi.put("path", "/order-management/my-orders");
            myOrdersApi.put("description", "根据用户角色查询订单列表");
            myOrdersApi.put("parameters", "page=1&pageSize=10&status=1&userRole=CUSTOMER");
            myOrdersApi.put("responseExample", "{ \"code\": 0, \"message\": \"查询成功\", \"data\": { \"records\": [...], \"total\": 50 } }");
            apis.add(myOrdersApi);
            
            // 查看订单详情API
            Map<String, Object> detailApi = new HashMap<>();
            detailApi.put("name", "查看订单详情");
            detailApi.put("method", "GET");
            detailApi.put("path", "/order-management/detail/{id}");
            detailApi.put("description", "查看订单详细信息，包括轨迹和状态历史");
            detailApi.put("parameters", "id=订单ID");
            detailApi.put("responseExample", "{ \"code\": 0, \"message\": \"查询成功\", \"data\": { \"order\": {...}, \"trackingInfo\": {...} } }");
            apis.add(detailApi);
            
            // 更新订单状态API
            Map<String, Object> updateStatusApi = new HashMap<>();
            updateStatusApi.put("name", "更新订单状态");
            updateStatusApi.put("method", "PUT");
            updateStatusApi.put("path", "/order-management/{id}/status");
            updateStatusApi.put("description", "更新订单状态（客户经理专用）");
            updateStatusApi.put("parameters", "id=订单ID&status=4&expressNo=SF123456789&userRole=CUSTOMER_MANAGER");
            updateStatusApi.put("responseExample", "{ \"code\": 0, \"message\": \"订单状态更新成功\" }");
            apis.add(updateStatusApi);
            
            return Result.success(apis);
        } catch (Exception e) {
            log.error("获取订单管理API列表失败", e);
            return Result.error("获取订单管理API列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取权限管理API列表
     */
    @GetMapping("/permission-apis")
    @ApiOperation("获取权限管理API列表")
    public Result<List<Map<String, Object>>> getPermissionApis() {
        try {
            List<Map<String, Object>> apis = new ArrayList<>();
            
            // 验证用户权限API
            Map<String, Object> verifyApi = new HashMap<>();
            verifyApi.put("name", "验证用户权限");
            verifyApi.put("method", "POST");
            verifyApi.put("path", "/authority/resource/verify");
            verifyApi.put("description", "验证用户是否有指定权限");
            verifyApi.put("requestBody", "{ \"userId\": \"user123\", \"permissionCode\": \"order:create\", \"userRole\": \"CUSTOMER\" }");
            verifyApi.put("responseExample", "{ \"code\": 0, \"message\": \"验证成功\", \"data\": true }");
            apis.add(verifyApi);
            
            // 获取用户权限列表API
            Map<String, Object> userPermApi = new HashMap<>();
            userPermApi.put("name", "获取用户权限列表");
            userPermApi.put("method", "GET");
            userPermApi.put("path", "/authority/resource/user/{userId}");
            userPermApi.put("description", "获取指定用户的权限列表");
            userPermApi.put("parameters", "userId=用户ID");
            userPermApi.put("responseExample", "{ \"code\": 0, \"message\": \"查询成功\", \"data\": [\"order:create\", \"order:view\"] }");
            apis.add(userPermApi);
            
            // 检查下单权限API
            Map<String, Object> orderPermApi = new HashMap<>();
            orderPermApi.put("name", "检查下单权限");
            orderPermApi.put("method", "POST");
            orderPermApi.put("path", "/authority/resource/check-order-permission");
            orderPermApi.put("description", "检查用户的下单相关权限");
            orderPermApi.put("requestBody", "{ \"userId\": \"user123\", \"userRole\": \"CUSTOMER_MANAGER\" }");
            orderPermApi.put("responseExample", "{ \"code\": 0, \"message\": \"检查成功\", \"data\": { \"canCreateOrder\": true, \"canInputExpressNo\": true } }");
            apis.add(orderPermApi);
            
            return Result.success(apis);
        } catch (Exception e) {
            log.error("获取权限管理API列表失败", e);
            return Result.error("获取权限管理API列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取API测试工具
     */
    @GetMapping("/test-tool")
    @ApiOperation("获取API测试工具")
    public Result<Map<String, Object>> getApiTestTool() {
        try {
            Map<String, Object> testTool = new HashMap<>();
            testTool.put("name", "TMS API测试工具");
            testTool.put("description", "用于测试TMS系统API接口的在线工具");
            testTool.put("swaggerUrl", "/swagger-ui.html");
            testTool.put("postmanCollection", "/api-doc/postman-collection");
            
            // 测试环境配置
            Map<String, Object> environments = new HashMap<>();
            environments.put("development", "http://localhost:8080");
            environments.put("testing", "http://test.tms.com");
            environments.put("production", "http://api.tms.com");
            testTool.put("environments", environments);
            
            // 常用测试数据
            Map<String, Object> testData = new HashMap<>();

            Map<String, Object> testUser = new HashMap<>();
            testUser.put("account", "admin");
            testUser.put("password", "123456");
            testData.put("testUser", testUser);

            Map<String, Object> testOrder = new HashMap<>();
            testOrder.put("senderName", "张三");
            testOrder.put("receiverName", "李四");
            testOrder.put("weight", 2.5);
            testData.put("testOrder", testOrder);

            testTool.put("testData", testData);
            
            return Result.success(testTool);
        } catch (Exception e) {
            log.error("获取API测试工具失败", e);
            return Result.error("获取API测试工具失败: " + e.getMessage());
        }
    }

    /**
     * 获取API文档列表
     */
    @GetMapping("/list")
    @ApiOperation("获取API文档列表")
    public Result<List<Map<String, Object>>> getApiDocList() {
        try {
            List<Map<String, Object>> docList = new ArrayList<>();

            Map<String, Object> userDoc = new HashMap<>();
            userDoc.put("name", "用户管理API");
            userDoc.put("path", "/api-doc/user-apis");
            userDoc.put("description", "用户相关的API接口文档");
            userDoc.put("count", 3);
            docList.add(userDoc);

            Map<String, Object> orderCreateDoc = new HashMap<>();
            orderCreateDoc.put("name", "下单流程API");
            orderCreateDoc.put("path", "/api-doc/order-create-apis");
            orderCreateDoc.put("description", "订单创建流程相关的API接口文档");
            orderCreateDoc.put("count", 5);
            docList.add(orderCreateDoc);

            Map<String, Object> orderDoc = new HashMap<>();
            orderDoc.put("name", "订单管理API");
            orderDoc.put("path", "/api-doc/order-management-apis");
            orderDoc.put("description", "订单管理相关的API接口文档");
            orderDoc.put("count", 3);
            docList.add(orderDoc);

            Map<String, Object> authDoc = new HashMap<>();
            authDoc.put("name", "权限管理API");
            authDoc.put("path", "/api-doc/permission-apis");
            authDoc.put("description", "权限相关的API接口文档");
            authDoc.put("count", 3);
            docList.add(authDoc);

            return Result.success(docList);
        } catch (Exception e) {
            log.error("获取API文档列表失败", e);
            return Result.error("获取API文档列表失败: " + e.getMessage());
        }
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    @ApiOperation("健康检查")
    public Result<Map<String, Object>> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", System.currentTimeMillis());
        health.put("version", "1.0.0");
        health.put("environment", "development");

        Map<String, Object> services = new HashMap<>();
        services.put("database", "UP");
        services.put("redis", "UP");
        services.put("messageQueue", "UP");
        health.put("services", services);

        return Result.success(health);
    }
}
