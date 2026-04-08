# 价格计算引擎API文档

## 概述

价格计算引擎是TMS系统的核心组件，负责计算订单的各种费用，包括基础运费、距离费用、重量费用、体积费用、特殊要求费用、加急费用等。本文档详细说明了价格计算引擎的API接口使用方法。

## 基础信息

- **服务名称**: 价格计算引擎
- **基础路径**: `/price-engine`
- **服务版本**: 1.0.0
- **接口类型**: REST API
- **数据格式**: JSON

## 接口列表

### 1. 计算订单价格

**接口名称**: 计算订单价格  
**功能描述**: 根据订单参数计算完整的订单价格，包括各项费用明细  
**接口地址**: `/price-engine/calculate`  
**请求方式**: POST

#### 请求参数

```json
{
  "orderCode": "ORD202501140001",
  "taskCode": "TASK202501140001",
  "startLocationCode": "BJ001",
  "startLocationName": "北京市朝阳区",
  "endLocationCode": "SH001",
  "endLocationName": "上海市浦东新区",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2,
  "vehicleTypeCode": "TRUCK_01",
  "vehicleTypeName": "厢式货车",
  "cargoTypeCode": "CARGO_01",
  "cargoTypeName": "普通货物",
  "customerLevel": 2,
  "isUrgent": 1,
  "specialRequirement": 1,
  "orderSource": 1,
  "priceTemplateId": "TEMPLATE_001",
  "declaredValue": 5000.00,
  "packagingType": 2
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "calculationCode": "CALC1705123456789",
    "orderCode": "ORD202501140001",
    "taskCode": "TASK202501140001",
    "baseFreight": 3001.25,
    "distanceFee": 3001.25,
    "weightFee": 1250.00,
    "volumeFee": 360.00,
    "specialRequirementFee": 300.13,
    "urgentFee": 600.25,
    "fuelSurcharge": 360.15,
    "serviceFee": 300.13,
    "insuranceFee": 10.00,
    "packagingFee": 250.00,
    "customerDiscount": 150.06,
    "regionalAdjustment": 0.00,
    "seasonalAdjustment": 0.00,
    "specialTimeFee": 0.00,
    "holidayFee": 0.00,
    "additionalFee": 0.00,
    "totalAmount": 6082.07,
    "usedRuleCode": "RULE_001",
    "calculationDetails": {
      "calculationMethod": "标准计算",
      "applicableRules": ["RULE_001", "RULE_002"],
      "calculationParams": {...},
      "calculationTime": "2025-01-14T10:30:00"
    },
    "calculationTime": "2025-01-14T10:30:00",
    "calculationStatus": "SUCCESS",
    "remark": "价格计算成功"
  },
  "message": "价格计算成功",
  "success": true
}
```

### 2. 根据价格模板计算订单价格

**接口名称**: 根据价格模板计算订单价格  
**功能描述**: 使用指定的价格模板计算订单价格  
**接口地址**: `/price-engine/calculate/template/{templateId}`  
**请求方式**: POST

#### 路径参数

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| templateId | string | 是 | 价格模板ID |

#### 请求参数

同"计算订单价格"接口

#### 响应参数

同"计算订单价格"接口

### 3. 重新计算订单价格

**接口名称**: 重新计算订单价格  
**功能描述**: 重新计算指定订单的价格，通常用于订单参数变更后的价格调整  
**接口地址**: `/price-engine/recalculate/{orderId}`  
**请求方式**: POST

#### 路径参数

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderId | string | 是 | 订单ID |

#### 请求参数

同"计算订单价格"接口

#### 响应参数

同"计算订单价格"接口

### 4. 批量计算多个订单价格

**接口名称**: 批量计算多个订单价格  
**功能描述**: 批量计算多个订单的价格，提高计算效率  
**接口地址**: `/price-engine/batch-calculate`  
**请求方式**: POST

#### 请求参数

```json
[
  {
    "orderCode": "ORD202501140001",
    "startLocationCode": "BJ001",
    "endLocationCode": "SH001",
    "distance": 1200.5,
    "weight": 2.5,
    "volume": 1.2
  },
  {
    "orderCode": "ORD202501140002",
    "startLocationCode": "BJ001",
    "endLocationCode": "GZ001",
    "distance": 2000.0,
    "weight": 1.8,
    "volume": 0.8
  }
]
```

#### 响应参数

```json
{
  "error": 0,
  "body": [
    {
      "calculationCode": "CALC1705123456789",
      "orderCode": "ORD202501140001",
      "totalAmount": 6082.07,
      "calculationStatus": "SUCCESS"
    },
    {
      "calculationCode": "CALC1705123456790",
      "orderCode": "ORD202501140002",
      "totalAmount": 8500.00,
      "calculationStatus": "SUCCESS"
    }
  ],
  "message": "批量计算成功",
  "success": true
}
```

### 5. 获取价格计算规则

**接口名称**: 获取价格计算规则  
**功能描述**: 获取适用于指定订单的价格计算规则信息  
**接口地址**: `/price-engine/rules`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "vehicleTypeCode": "TRUCK_01",
  "cargoTypeCode": "CARGO_01"
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": "使用规则：北京到上海路线费率(RULE_001), 厢式货车费率(RULE_002)",
  "message": "获取规则成功",
  "success": true
}
```

### 6. 验证价格计算参数

**接口名称**: 验证价格计算参数  
**功能描述**: 验证价格计算请求参数的完整性和有效性  
**接口地址**: `/price-engine/validate`  
**请求方式**: POST

#### 请求参数

同"计算订单价格"接口

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "valid": true,
    "message": "参数验证通过"
  },
  "message": "验证成功",
  "success": true
}
```

### 7. 获取价格计算引擎状态

**接口名称**: 获取价格计算引擎状态  
**功能描述**: 获取价格计算引擎的运行状态和统计信息  
**接口地址**: `/price-engine/status`  
**请求方式**: GET

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "engineName": "TMS价格计算引擎",
    "version": "1.0.0",
    "status": "RUNNING",
    "startTime": "2025-01-14T08:00:00",
    "totalCalculations": 1250,
    "successRate": 99.8
  },
  "message": "获取状态成功",
  "success": true
}
```

### 8. 计算基础运费

**接口名称**: 计算基础运费  
**功能描述**: 计算订单的基础运费，不包含其他附加费用  
**接口地址**: `/price-engine/base-freight`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "baseFreight": 3001.25,
    "distance": 1200.5,
    "rate": 2.5
  },
  "message": "计算成功",
  "success": true
}
```

### 9. 计算距离费用

**接口名称**: 计算距离费用  
**功能描述**: 根据距离计算距离费用  
**接口地址**: `/price-engine/distance-fee`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "distanceFee": 3001.25,
    "distance": 1200.5,
    "rate": 2.5
  },
  "message": "计算成功",
  "success": true
}
```

### 10. 计算重量费用

**接口名称**: 计算重量费用  
**功能描述**: 根据货物重量计算重量费用  
**接口地址**: `/price-engine/weight-fee`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "weightFee": 1250.00,
    "weight": 2.5,
    "rate": 500.0
  },
  "message": "计算成功",
  "success": true
}
```

### 11. 计算体积费用

**接口名称**: 计算体积费用  
**功能描述**: 根据货物体积计算体积费用  
**接口地址**: `/price-engine/volume-fee`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "volumeFee": 360.00,
    "volume": 1.2,
    "rate": 300.0
  },
  "message": "计算成功",
  "success": true
}
```

### 12. 计算特殊要求费用

**接口名称**: 计算特殊要求费用  
**功能描述**: 根据特殊要求类型计算额外费用  
**接口地址**: `/price-engine/special-requirement-fee`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2,
  "specialRequirement": 1
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "specialRequirementFee": 300.13,
    "specialRequirement": 1,
    "hasSpecialRequirement": true
  },
  "message": "计算成功",
  "success": true
}
```

### 13. 计算加急费用

**接口名称**: 计算加急费用  
**功能描述**: 根据加急等级计算加急费用  
**接口地址**: `/price-engine/urgent-fee`  
**请求方式**: POST

#### 请求参数

```json
{
  "startLocationCode": "BJ001",
  "endLocationCode": "SH001",
  "distance": 1200.5,
  "weight": 2.5,
  "volume": 1.2,
  "isUrgent": 1
}
```

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "urgentFee": 600.25,
    "isUrgent": 1,
    "hasUrgent": true
  },
  "message": "计算成功",
  "success": true
}
```

### 14. 应用客户等级优惠

**接口名称**: 应用客户等级优惠  
**功能描述**: 根据客户等级应用相应的价格优惠  
**接口地址**: `/price-engine/customer-discount`  
**请求方式**: POST

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| totalPrice | string | 是 | 总价格 |
| customerLevel | integer | 是 | 客户等级 |

#### 响应参数

```json
{
  "error": 0,
  "body": {
    "originalPrice": "6082.07",
    "discountAmount": 150.06,
    "finalPrice": 5932.01,
    "customerLevel": 2
  },
  "message": "应用优惠成功",
  "success": true
}
```

## 数据模型

### PriceCalculationRequest (价格计算请求)

| 字段名 | 类型 | 必填 | 说明 | 示例值 |
|--------|------|------|------|--------|
| orderCode | string | 否 | 订单编码 | ORD202501140001 |
| taskCode | string | 否 | 任务编码 | TASK202501140001 |
| startLocationCode | string | 是 | 起始地点编码 | BJ001 |
| startLocationName | string | 否 | 起始地点名称 | 北京市朝阳区 |
| endLocationCode | string | 是 | 目的地点编码 | SH001 |
| endLocationName | string | 否 | 目的地点名称 | 上海市浦东新区 |
| distance | BigDecimal | 是 | 距离(公里) | 1200.5 |
| weight | BigDecimal | 是 | 重量(吨) | 2.5 |
| volume | BigDecimal | 是 | 体积(立方米) | 1.2 |
| vehicleTypeCode | string | 否 | 车型编码 | TRUCK_01 |
| vehicleTypeName | string | 否 | 车型名称 | 厢式货车 |
| cargoTypeCode | string | 否 | 货物类型编码 | CARGO_01 |
| cargoTypeName | string | 否 | 货物类型名称 | 普通货物 |
| customerLevel | integer | 否 | 客户等级 | 2 |
| isUrgent | integer | 否 | 是否加急 | 1 |
| specialRequirement | integer | 否 | 特殊要求 | 1 |
| orderSource | integer | 否 | 订单来源 | 1 |
| priceTemplateId | string | 否 | 价格模板ID | TEMPLATE_001 |
| declaredValue | BigDecimal | 否 | 申报价值 | 5000.00 |
| packagingType | integer | 否 | 包装类型 | 2 |

### PriceCalculationResult (价格计算结果)

| 字段名 | 类型 | 说明 | 示例值 |
|--------|------|------|--------|
| calculationCode | string | 计算记录编码 | CALC1705123456789 |
| orderCode | string | 订单编码 | ORD202501140001 |
| taskCode | string | 任务编码 | TASK202501140001 |
| baseFreight | BigDecimal | 基础运费 | 3001.25 |
| distanceFee | BigDecimal | 距离费用 | 3001.25 |
| weightFee | BigDecimal | 重量费用 | 1250.00 |
| volumeFee | BigDecimal | 体积费用 | 360.00 |
| specialRequirementFee | BigDecimal | 特殊要求费用 | 300.13 |
| urgentFee | BigDecimal | 加急费用 | 600.25 |
| fuelSurcharge | BigDecimal | 燃油附加费 | 360.15 |
| serviceFee | BigDecimal | 服务费 | 300.13 |
| insuranceFee | BigDecimal | 保险费 | 10.00 |
| packagingFee | BigDecimal | 包装费 | 250.00 |
| customerDiscount | BigDecimal | 客户等级优惠 | 150.06 |
| regionalAdjustment | BigDecimal | 地区差异定价调整 | 0.00 |
| seasonalAdjustment | BigDecimal | 季节性价格调整 | 0.00 |
| specialTimeFee | BigDecimal | 特殊时段费用 | 0.00 |
| holidayFee | BigDecimal | 节假日费用 | 0.00 |
| additionalFee | BigDecimal | 附加费用 | 0.00 |
| totalAmount | BigDecimal | 总费用 | 6082.07 |
| usedRuleCode | string | 使用的费率规则编码 | RULE_001 |
| calculationDetails | Map | 计算详情 | {...} |
| calculationTime | LocalDateTime | 计算时间 | 2025-01-14T10:30:00 |
| calculationStatus | string | 计算状态 | SUCCESS |
| remark | string | 备注 | 价格计算成功 |

## 错误码说明

| 错误码 | 说明 | 解决方案 |
|--------|------|----------|
| 0 | 成功 | - |
| 1001 | 参数验证失败 | 检查请求参数是否完整和有效 |
| 1002 | 费率规则不存在 | 检查费率规则配置 |
| 1003 | 计算引擎异常 | 联系系统管理员 |
| 1004 | 数据库连接失败 | 检查数据库连接状态 |
| 1005 | 权限不足 | 检查用户权限配置 |

## 使用示例

### Java客户端示例

```java
@RestController
public class OrderController {
    
    @Autowired
    private RestTemplate restTemplate;
    
    public PriceCalculationResult calculateOrderPrice(PriceCalculationRequest request) {
        String url = "http://localhost:8080/price-engine/calculate";
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<PriceCalculationRequest> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<ApiResponse<PriceCalculationResult>> response = restTemplate.exchange(
            url, HttpMethod.POST, entity, 
            new ParameterizedTypeReference<ApiResponse<PriceCalculationResult>>() {}
        );
        
        return response.getBody().getBody();
    }
}
```

### JavaScript客户端示例

```javascript
async function calculateOrderPrice(requestData) {
    try {
        const response = await fetch('/price-engine/calculate', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(requestData)
        });
        
        const result = await response.json();
        
        if (result.success) {
            return result.body;
        } else {
            throw new Error(result.message);
        }
    } catch (error) {
        console.error('价格计算失败:', error);
        throw error;
    }
}

// 使用示例
const request = {
    startLocationCode: 'BJ001',
    endLocationCode: 'SH001',
    distance: 1200.5,
    weight: 2.5,
    volume: 1.2
};

calculateOrderPrice(request)
    .then(result => {
        console.log('计算成功:', result.totalAmount);
    })
    .catch(error => {
        console.error('计算失败:', error);
    });
```

## 注意事项

1. **参数验证**: 所有必填参数必须提供，系统会自动验证参数的有效性
2. **费率规则**: 价格计算基于配置的费率规则，确保相关规则已正确配置
3. **异步处理**: 批量计算接口支持异步处理，避免长时间等待
4. **错误处理**: 建议实现完善的错误处理机制，处理各种异常情况
5. **性能优化**: 对于频繁的价格计算请求，建议使用缓存机制
6. **日志记录**: 系统会自动记录所有价格计算操作，便于审计和问题排查

## 更新日志

| 版本 | 日期 | 更新内容 |
|------|------|----------|
| 1.0.0 | 2025-01-14 | 初始版本，包含基础价格计算功能 |
| 1.1.0 | 待定 | 计划添加价格模板支持 |
| 1.2.0 | 待定 | 计划添加批量计算优化 |
