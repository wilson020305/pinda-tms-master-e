package com.itheima.pinda.controller;

import com.itheima.pinda.common.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 扩展API控制器
 * 提供额外的API接口用于测试和功能扩展
 */
@Slf4j
@RestController
@RequestMapping("")
@Api(tags = "扩展API接口")
public class ExtendedApiController {

    /**
     * 地址管理-地址列表
     */
    @GetMapping("/address/list")
    @ApiOperation("获取地址列表")
    public Result<Map<String, Object>> getAddressList(
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("页大小") @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            List<Map<String, Object>> addresses = new ArrayList<>();
            
            // 模拟地址数据
            Map<String, Object> address1 = new HashMap<>();
            address1.put("id", "addr_001");
            address1.put("name", "张三");
            address1.put("phone", "13800138000");
            address1.put("province", "北京市");
            address1.put("city", "北京市");
            address1.put("district", "朝阳区");
            address1.put("address", "建国门外大街1号");
            address1.put("isDefault", true);
            addresses.add(address1);
            
            Map<String, Object> address2 = new HashMap<>();
            address2.put("id", "addr_002");
            address2.put("name", "李四");
            address2.put("phone", "13800138001");
            address2.put("province", "上海市");
            address2.put("city", "上海市");
            address2.put("district", "浦东新区");
            address2.put("address", "陆家嘴金融中心");
            address2.put("isDefault", false);
            addresses.add(address2);
            
            Map<String, Object> result = new HashMap<>();
            result.put("records", addresses);
            result.put("total", addresses.size());
            result.put("current", page);
            result.put("size", pageSize);
            result.put("pages", 1);
            
            return Result.success("获取地址列表成功", result);
        } catch (Exception e) {
            log.error("获取地址列表失败", e);
            return Result.error("获取地址列表失败: " + e.getMessage());
        }
    }

    /**
     * 地址管理-添加地址
     */
    @PostMapping("/address/add")
    @ApiOperation("添加地址")
    public Result<Map<String, Object>> addAddress(
            @ApiParam("姓名") @RequestParam String name,
            @ApiParam("电话") @RequestParam String phone,
            @ApiParam("省份") @RequestParam String province,
            @ApiParam("城市") @RequestParam String city,
            @ApiParam("区县") @RequestParam String district,
            @ApiParam("详细地址") @RequestParam String address,
            @ApiParam("是否默认") @RequestParam(defaultValue = "false") Boolean isDefault) {
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("id", "addr_" + System.currentTimeMillis());
            result.put("name", name);
            result.put("phone", phone);
            result.put("province", province);
            result.put("city", city);
            result.put("district", district);
            result.put("address", address);
            result.put("isDefault", isDefault);
            result.put("createTime", new Date());
            result.put("success", true);
            
            return Result.success("添加地址成功", result);
        } catch (Exception e) {
            log.error("添加地址失败", e);
            return Result.error("添加地址失败: " + e.getMessage());
        }
    }

    /**
     * 系统配置信息
     */
    @GetMapping("/system/config")
    @ApiOperation("获取系统配置信息")
    public Result<Map<String, Object>> getSystemConfig() {
        try {
            Map<String, Object> config = new HashMap<>();
            config.put("appName", "TMS运输管理系统");
            config.put("version", "1.0.0");
            config.put("environment", "development");
            config.put("maxFileSize", "10MB");
            config.put("supportedFileTypes", Arrays.asList("jpg", "png", "pdf", "doc", "docx"));
            config.put("defaultPageSize", 10);
            config.put("maxPageSize", 100);
            config.put("timezone", "Asia/Shanghai");
            config.put("currency", "CNY");
            config.put("timestamp", System.currentTimeMillis());
            
            return Result.success("获取系统配置成功", config);
        } catch (Exception e) {
            log.error("获取系统配置失败", e);
            return Result.error("获取系统配置失败: " + e.getMessage());
        }
    }

    /**
     * 文件上传测试
     */
    @PostMapping("/file/upload-test")
    @ApiOperation("文件上传测试")
    public Result<Map<String, Object>> testFileUpload(
            @ApiParam("文件名") @RequestParam(defaultValue = "test.jpg") String fileName,
            @ApiParam("文件大小") @RequestParam(defaultValue = "1024") Long fileSize,
            @ApiParam("文件类型") @RequestParam(defaultValue = "image/jpeg") String fileType) {
        try {
            Map<String, Object> result = new HashMap<>();
            
            // 模拟文件上传验证
            boolean isValidType = Arrays.asList("image/jpeg", "image/png", "application/pdf").contains(fileType);
            boolean isValidSize = fileSize <= 10 * 1024 * 1024; // 10MB
            
            result.put("fileName", fileName);
            result.put("fileSize", fileSize);
            result.put("fileType", fileType);
            result.put("isValidType", isValidType);
            result.put("isValidSize", isValidSize);
            result.put("uploadPath", "/uploads/" + System.currentTimeMillis() + "_" + fileName);
            result.put("success", isValidType && isValidSize);
            result.put("timestamp", System.currentTimeMillis());
            
            return Result.success("文件上传测试完成", result);
        } catch (Exception e) {
            log.error("文件上传测试失败", e);
            return Result.error("文件上传测试失败: " + e.getMessage());
        }
    }

    /**
     * 订单轨迹查询
     */
    @GetMapping("/order-tracking/{orderId}/trace")
    @ApiOperation("查询订单轨迹")
    public Result<Map<String, Object>> getOrderTrace(@PathVariable String orderId) {
        try {
            List<Map<String, Object>> traces = new ArrayList<>();
            
            // 模拟轨迹数据
            Map<String, Object> trace1 = new HashMap<>();
            trace1.put("time", "2025-08-19 09:00:00");
            trace1.put("location", "北京市朝阳区");
            trace1.put("status", "已揽收");
            trace1.put("description", "快递员已收件");
            traces.add(trace1);
            
            Map<String, Object> trace2 = new HashMap<>();
            trace2.put("time", "2025-08-19 12:00:00");
            trace2.put("location", "北京转运中心");
            trace2.put("status", "运输中");
            trace2.put("description", "快件已到达转运中心");
            traces.add(trace2);
            
            Map<String, Object> result = new HashMap<>();
            result.put("orderId", orderId);
            result.put("traces", traces);
            result.put("currentStatus", "运输中");
            result.put("estimatedDelivery", "2025-08-20 18:00:00");
            
            return Result.success("获取订单轨迹成功", result);
        } catch (Exception e) {
            log.error("获取订单轨迹失败", e);
            return Result.error("获取订单轨迹失败: " + e.getMessage());
        }
    }

    /**
     * 快递公司列表
     */
    @GetMapping("/express/companies")
    @ApiOperation("获取快递公司列表")
    public Result<List<Map<String, Object>>> getExpressCompanies() {
        try {
            List<Map<String, Object>> companies = new ArrayList<>();
            
            String[] companyNames = {"顺丰速运", "圆通速递", "中通快递", "申通快递", "韵达速递", "百世快递", "德邦物流", "京东物流"};
            String[] companyCodes = {"SF", "YTO", "ZTO", "STO", "YD", "BEST", "DBL", "JD"};
            
            for (int i = 0; i < companyNames.length; i++) {
                Map<String, Object> company = new HashMap<>();
                company.put("id", i + 1);
                company.put("name", companyNames[i]);
                company.put("code", companyCodes[i]);
                company.put("status", "active");
                companies.add(company);
            }
            
            return Result.success("获取快递公司列表成功", companies);
        } catch (Exception e) {
            log.error("获取快递公司列表失败", e);
            return Result.error("获取快递公司列表失败: " + e.getMessage());
        }
    }

    /**
     * 价格模板查询
     */
    @GetMapping("/pricing/templates")
    @ApiOperation("获取价格模板")
    public Result<List<Map<String, Object>>> getPricingTemplates() {
        try {
            List<Map<String, Object>> templates = new ArrayList<>();
            
            Map<String, Object> template1 = new HashMap<>();
            template1.put("id", 1);
            template1.put("name", "标准计费");
            template1.put("basePrice", "10.00");
            template1.put("weightRate", "2.00");
            template1.put("volumeRate", "5.00");
            template1.put("distanceRate", "0.50");
            template1.put("isDefault", true);
            templates.add(template1);
            
            Map<String, Object> template2 = new HashMap<>();
            template2.put("id", 2);
            template2.put("name", "快速计费");
            template2.put("basePrice", "15.00");
            template2.put("weightRate", "3.00");
            template2.put("volumeRate", "8.00");
            template2.put("distanceRate", "0.80");
            template2.put("isDefault", false);
            templates.add(template2);
            
            return Result.success("获取价格模板成功", templates);
        } catch (Exception e) {
            log.error("获取价格模板失败", e);
            return Result.error("获取价格模板失败: " + e.getMessage());
        }
    }

    /**
     * 获取省份列表
     */
    @GetMapping("/common/provinces")
    @ApiOperation("获取省份列表")
    public Result<List<Map<String, Object>>> getProvinces() {
        try {
            List<Map<String, Object>> provinces = new ArrayList<>();

            // 添加主要省份数据
            String[] provinceData = {
                "110000,北京市", "120000,天津市", "130000,河北省", "140000,山西省",
                "150000,内蒙古自治区", "210000,辽宁省", "220000,吉林省", "230000,黑龙江省",
                "310000,上海市", "320000,江苏省", "330000,浙江省", "340000,安徽省",
                "350000,福建省", "360000,江西省", "370000,山东省", "410000,河南省",
                "420000,湖北省", "430000,湖南省", "440000,广东省", "450000,广西壮族自治区",
                "460000,海南省", "500000,重庆市", "510000,四川省", "520000,贵州省",
                "530000,云南省", "540000,西藏自治区", "610000,陕西省", "620000,甘肃省",
                "630000,青海省", "640000,宁夏回族自治区", "650000,新疆维吾尔自治区"
            };

            for (String data : provinceData) {
                String[] parts = data.split(",");
                Map<String, Object> province = new HashMap<>();
                province.put("code", parts[0]);
                province.put("name", parts[1]);
                province.put("id", parts[0]);
                provinces.add(province);
            }

            return Result.success(provinces);
        } catch (Exception e) {
            log.error("获取省份列表失败", e);
            return Result.error("获取省份列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取城市列表
     */
    @GetMapping("/common/cities/{provinceCode}")
    @ApiOperation("获取城市列表")
    public Result<List<Map<String, Object>>> getCities(@PathVariable String provinceCode) {
        try {
            List<Map<String, Object>> cities = new ArrayList<>();

            // 根据省份代码返回对应城市（简化版）
            if ("110000".equals(provinceCode)) {
                Map<String, Object> city = new HashMap<>();
                city.put("code", "110100");
                city.put("name", "北京市");
                city.put("id", "110100");
                cities.add(city);
            } else if ("310000".equals(provinceCode)) {
                Map<String, Object> city = new HashMap<>();
                city.put("code", "310100");
                city.put("name", "上海市");
                city.put("id", "310100");
                cities.add(city);
            } else if ("440000".equals(provinceCode)) {
                Map<String, Object> city1 = new HashMap<>();
                city1.put("code", "440100");
                city1.put("name", "广州市");
                city1.put("id", "440100");
                cities.add(city1);

                Map<String, Object> city2 = new HashMap<>();
                city2.put("code", "440300");
                city2.put("name", "深圳市");
                city2.put("id", "440300");
                cities.add(city2);
            } else {
                // 默认返回省会城市
                Map<String, Object> city = new HashMap<>();
                city.put("code", provinceCode.substring(0, 4) + "00");
                city.put("name", "省会城市");
                city.put("id", provinceCode.substring(0, 4) + "00");
                cities.add(city);
            }

            return Result.success(cities);
        } catch (Exception e) {
            log.error("获取城市列表失败", e);
            return Result.error("获取城市列表失败: " + e.getMessage());
        }
    }
}
