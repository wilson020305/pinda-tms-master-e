# 车辆与驾驶员管理模块API接口文档

## 概述

本文档描述了车辆与驾驶员管理模块的完整REST API接口，包括车队管理、车辆管理、司机管理、设备管理和车辆司机分配管理。

## 基础信息

- **基础URL**: `/api/resource`
- **请求格式**: JSON
- **响应格式**: JSON
- **认证方式**: Bearer Token

## 统一响应格式

### 成功响应
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {},
  "success": true
}
```

### 分页响应
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "page": 1,
    "pagesize": 10,
    "counts": 100,
    "pages": 10,
    "items": []
  },
  "success": true
}
```

### 错误响应
```json
{
  "code": 400,
  "message": "错误信息",
  "data": null,
  "success": false
}
```

## 车队管理API

### 1. 分页查询车队
- **接口**: `GET /fleet/page`
- **描述**: 分页查询车队列表，支持多条件筛选
- **参数**:
  - `current`: 页码（默认1）
  - `size`: 页大小（默认10）
  - `fleetName`: 车队名称（可选）
  - `fleetCode`: 车队编码（可选）
  - `fleetType`: 车队类型（可选）
  - `status`: 状态（可选）

### 2. 创建车队
- **接口**: `POST /fleet`
- **描述**: 创建新的车队
- **请求体**: Fleet对象

### 3. 更新车队
- **接口**: `PUT /fleet`
- **描述**: 更新车队信息
- **请求体**: Fleet对象

### 4. 删除车队
- **接口**: `DELETE /fleet/{id}`
- **描述**: 删除指定车队
- **参数**: `id` - 车队ID

### 5. 查询车队详情
- **接口**: `GET /fleet/{id}`
- **描述**: 根据ID查询车队详情
- **参数**: `id` - 车队ID

### 6. 查询可用车队
- **接口**: `GET /fleet/available`
- **描述**: 查询所有可用的车队

### 7. 车队统计信息
- **接口**: `GET /fleet/statistics`
- **描述**: 查询车队统计信息

### 8. 批量更新车队状态
- **接口**: `POST /fleet/batch-update-status`
- **描述**: 批量更新车队状态
- **参数**: 
  - `fleetIds`: 车队ID列表（请求体）
  - `status`: 新状态

### 9. 根据营业执照号查询
- **接口**: `GET /fleet/business-license/{businessLicense}`
- **描述**: 根据营业执照号查询车队
- **参数**: `businessLicense` - 营业执照号

### 10. 根据地区查询车队
- **接口**: `GET /fleet/location`
- **描述**: 根据地区查询车队
- **参数**:
  - `province`: 省份（可选）
  - `city`: 城市（可选）
  - `district`: 区县（可选）

## 车辆管理API

### 1. 分页查询车辆
- **接口**: `GET /vehicle/page`
- **描述**: 分页查询车辆列表，支持多条件筛选
- **参数**:
  - `current`: 页码（默认1）
  - `size`: 页大小（默认10）
  - `plateNumber`: 车牌号（可选）
  - `vehicleType`: 车辆类型（可选）
  - `status`: 状态（可选）
  - `fleetId`: 车队ID（可选）

### 2. 创建车辆
- **接口**: `POST /vehicle`
- **描述**: 创建新的车辆
- **请求体**: Vehicle对象

### 3. 更新车辆
- **接口**: `PUT /vehicle`
- **描述**: 更新车辆信息
- **请求体**: Vehicle对象

### 4. 删除车辆
- **接口**: `DELETE /vehicle/{id}`
- **描述**: 删除指定车辆
- **参数**: `id` - 车辆ID

### 5. 根据车牌号查询
- **接口**: `GET /vehicle/plate/{plateNumber}`
- **描述**: 根据车牌号查询车辆
- **参数**: `plateNumber` - 车牌号

### 6. 查询可用车辆
- **接口**: `GET /vehicle/available`
- **描述**: 查询所有可用的车辆

### 7. 根据车队查询车辆
- **接口**: `GET /vehicle/fleet/{fleetId}`
- **描述**: 根据车队ID查询车辆
- **参数**: `fleetId` - 车队ID

### 8. 更新车辆状态
- **接口**: `PUT /vehicle/{id}/status`
- **描述**: 更新车辆状态
- **参数**: 
  - `id`: 车辆ID
  - `status`: 新状态

### 9. 分配司机到车辆
- **接口**: `PUT /vehicle/{vehicleId}/assign-driver`
- **描述**: 分配司机到车辆
- **参数**: 
  - `vehicleId`: 车辆ID
  - `driverId`: 司机ID

### 10. 检查车辆可用性
- **接口**: `GET /vehicle/{id}/available`
- **描述**: 检查车辆是否可用
- **参数**: `id` - 车辆ID

### 11. 即将到期的保险车辆
- **接口**: `GET /vehicle/insurance-expiring`
- **描述**: 查询即将到期的保险车辆
- **参数**: `days` - 天数（默认30）

### 12. 即将到期的年检车辆
- **接口**: `GET /vehicle/inspection-expiring`
- **描述**: 查询即将到期的年检车辆
- **参数**: `days` - 天数（默认30）

### 13. 需要维护的车辆
- **接口**: `GET /vehicle/maintenance-required`
- **描述**: 查询需要维护的车辆

### 14. 车辆统计信息
- **接口**: `GET /vehicle/statistics`
- **描述**: 查询车辆统计信息

### 15. 批量更新车辆状态
- **接口**: `POST /vehicle/batch-update-status`
- **描述**: 批量更新车辆状态
- **参数**: 
  - `vehicleIds`: 车辆ID列表（请求体）
  - `status`: 新状态

### 16. 根据车架号查询
- **接口**: `GET /vehicle/frame/{frameNumber}`
- **描述**: 根据车架号查询车辆
- **参数**: `frameNumber` - 车架号

### 17. 根据发动机号查询
- **接口**: `GET /vehicle/engine/{engineNumber}`
- **描述**: 根据发动机号查询车辆
- **参数**: `engineNumber` - 发动机号

### 18. 更新车辆总里程
- **接口**: `PUT /vehicle/{vehicleId}/mileage`
- **描述**: 更新车辆总里程
- **参数**: 
  - `vehicleId`: 车辆ID
  - `totalMileage`: 总里程

## 司机管理API

### 1. 分页查询司机
- **接口**: `GET /driver/page`
- **描述**: 分页查询司机列表，支持多条件筛选
- **参数**:
  - `current`: 页码（默认1）
  - `size`: 页大小（默认10）
  - `name`: 司机姓名（可选）
  - `phone`: 手机号（可选）
  - `status`: 状态（可选）
  - `fleetId`: 车队ID（可选）

### 2. 创建司机
- **接口**: `POST /driver`
- **描述**: 创建新的司机
- **请求体**: Driver对象

### 3. 更新司机
- **接口**: `PUT /driver`
- **描述**: 更新司机信息
- **请求体**: Driver对象

### 4. 删除司机
- **接口**: `DELETE /driver/{id}`
- **描述**: 删除指定司机
- **参数**: `id` - 司机ID

### 5. 根据手机号查询
- **接口**: `GET /driver/phone/{phone}`
- **描述**: 根据手机号查询司机
- **参数**: `phone` - 手机号

### 6. 根据身份证号查询
- **接口**: `GET /driver/id-number/{idNumber}`
- **描述**: 根据身份证号查询司机
- **参数**: `idNumber` - 身份证号

### 7. 查询在职司机
- **接口**: `GET /driver/active`
- **描述**: 查询所有在职司机

### 8. 根据车队查询司机
- **接口**: `GET /driver/fleet/{fleetId}`
- **描述**: 根据车队ID查询司机
- **参数**: `fleetId` - 车队ID

### 9. 查询可用司机
- **接口**: `GET /driver/available`
- **描述**: 查询所有可用司机

### 10. 根据驾驶证类型查询
- **接口**: `GET /driver/license-type/{licenseType}`
- **描述**: 根据驾驶证类型查询司机
- **参数**: `licenseType` - 驾驶证类型

### 11. 需要体检的司机
- **接口**: `GET /driver/medical-exam-required`
- **描述**: 查询需要体检的司机

### 12. 司机统计信息
- **接口**: `GET /driver/statistics`
- **描述**: 查询司机统计信息

### 13. 批量更新司机状态
- **接口**: `POST /driver/batch-update-status`
- **描述**: 批量更新司机状态
- **参数**: 
  - `driverIds`: 司机ID列表（请求体）
  - `status`: 新状态

### 14. 根据驾驶证号查询
- **接口**: `GET /driver/license/{licenseNumber}`
- **描述**: 根据驾驶证号查询司机
- **参数**: `licenseNumber` - 驾驶证号

### 15. 更新安全评分
- **接口**: `PUT /driver/{driverId}/safety-score`
- **描述**: 更新司机安全评分
- **参数**: 
  - `driverId`: 司机ID
  - `safetyScore`: 安全评分

### 16. 更新服务评分
- **接口**: `PUT /driver/{driverId}/service-score`
- **描述**: 更新司机服务评分
- **参数**: 
  - `driverId`: 司机ID
  - `serviceScore`: 服务评分

### 17. 更新总里程
- **接口**: `PUT /driver/{driverId}/mileage`
- **描述**: 更新司机总里程
- **参数**: 
  - `driverId`: 司机ID
  - `totalMileage`: 总里程

### 18. 增加事故次数
- **接口**: `POST /driver/{driverId}/accident`
- **描述**: 增加司机事故次数
- **参数**: `driverId` - 司机ID

### 19. 增加违章次数
- **接口**: `POST /driver/{driverId}/violation`
- **描述**: 增加司机违章次数
- **参数**: `driverId` - 司机ID

### 20. 根据安全评分范围查询
- **接口**: `GET /driver/safety-score-range`
- **描述**: 根据安全评分范围查询司机
- **参数**: 
  - `minScore`: 最小评分
  - `maxScore`: 最大评分

### 21. 根据年龄范围查询
- **接口**: `GET /driver/age-range`
- **描述**: 根据年龄范围查询司机
- **参数**: 
  - `minAge`: 最小年龄
  - `maxAge`: 最大年龄

## 车辆司机分配管理API

### 1. 分页查询分配记录
- **接口**: `GET /assignment/page`
- **描述**: 分页查询车辆司机分配记录
- **参数**:
  - `current`: 页码（默认1）
  - `size`: 页大小（默认10）
  - `vehicleId`: 车辆ID（可选）
  - `driverId`: 司机ID（可选）
  - `status`: 状态（可选）
  - `fleetId`: 车队ID（可选）

### 2. 分配车辆给司机
- **接口**: `POST /assignment/assign`
- **描述**: 分配车辆给司机
- **参数**: 
  - `vehicleId`: 车辆ID
  - `driverId`: 司机ID
  - `assignmentDate`: 分配日期（可选）
  - `remark`: 备注（可选）

### 3. 取消车辆司机分配
- **接口**: `POST /assignment/unassign`
- **描述**: 取消车辆司机分配
- **参数**: 
  - `vehicleId`: 车辆ID
  - `driverId`: 司机ID

### 4. 转移车辆分配
- **接口**: `POST /assignment/transfer`
- **描述**: 转移车辆分配
- **参数**: 
  - `vehicleId`: 车辆ID
  - `fromDriverId`: 原司机ID
  - `toDriverId`: 新司机ID
  - `transferDate`: 转移日期（可选）
  - `remark`: 备注（可选）

### 5. 查询车辆当前分配
- **接口**: `GET /assignment/vehicle/{vehicleId}/current`
- **描述**: 查询车辆当前分配记录
- **参数**: `vehicleId` - 车辆ID

### 6. 查询司机当前分配
- **接口**: `GET /assignment/driver/{driverId}/current`
- **描述**: 查询司机当前分配记录
- **参数**: `driverId` - 司机ID

### 7. 查询车辆分配历史
- **接口**: `GET /assignment/vehicle/{vehicleId}/history`
- **描述**: 查询车辆分配历史
- **参数**: `vehicleId` - 车辆ID

### 8. 查询司机分配历史
- **接口**: `GET /assignment/driver/{driverId}/history`
- **描述**: 查询司机分配历史
- **参数**: `driverId` - 司机ID

### 9. 查询活跃分配记录
- **接口**: `GET /assignment/active`
- **描述**: 查询所有活跃的分配记录

### 10. 分配统计信息
- **接口**: `GET /assignment/statistics`
- **描述**: 查询分配统计信息

### 11. 自动分配车辆
- **接口**: `POST /assignment/auto-assign`
- **描述**: 自动分配车辆给司机
- **参数**: 
  - `driverId`: 司机ID
  - `vehicleType`: 车辆类型（可选）
  - `loadCapacityMin`: 最小载重（可选）

### 12. 创建分配记录
- **接口**: `POST /assignment`
- **描述**: 创建分配记录
- **请求体**: VehicleDriverAssignment对象

### 13. 更新分配记录
- **接口**: `PUT /assignment`
- **描述**: 更新分配记录
- **请求体**: VehicleDriverAssignment对象

### 14. 删除分配记录
- **接口**: `DELETE /assignment/{id}`
- **描述**: 删除分配记录
- **参数**: `id` - 分配记录ID

### 15. 结束分配关系
- **接口**: `POST /assignment/end/{id}`
- **描述**: 结束分配关系
- **参数**: 
  - `id`: 分配记录ID
  - `endDate`: 结束日期（可选）
  - `remark`: 结束原因（可选）

### 16. 即将到期的分配
- **接口**: `GET /assignment/expiring`
- **描述**: 查询即将到期的分配记录
- **参数**: `days` - 天数（默认30）

### 17. 司机车辆使用统计
- **接口**: `GET /assignment/driver/{driverId}/usage-stats`
- **描述**: 查询司机车辆使用统计
- **参数**: `driverId` - 司机ID

### 18. 车辆司机使用统计
- **接口**: `GET /assignment/vehicle/{vehicleId}/usage-stats`
- **描述**: 查询车辆司机使用统计
- **参数**: `vehicleId` - 车辆ID

## 错误码说明

| 错误码 | 说明 |
|--------|------|
| 200 | 操作成功 |
| 400 | 请求参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

## 使用示例

### 创建车队示例
```bash
curl -X POST /api/resource/fleet \
  -H "Content-Type: application/json" \
  -d '{
    "fleetName": "华东运输车队",
    "fleetCode": "HD001",
    "fleetType": "OWN",
    "managerName": "张三",
    "managerPhone": "13800138000",
    "status": "ACTIVE"
  }'
```

### 分配车辆给司机示例
```bash
curl -X POST /api/resource/assignment/assign \
  -H "Content-Type: application/json" \
  -d 'vehicleId=1&driverId=1&remark=正常分配'
```

## 注意事项

1. 所有日期格式使用 `YYYY-MM-DD`
2. 所有时间戳使用 `YYYY-MM-DD HH:mm:ss`
3. 分页查询的页码从1开始
4. 批量操作的ID列表不能为空
5. 状态值必须使用预定义的枚举值
6. 车牌号、身份证号、手机号等需要格式验证
7. 分配操作会自动检查冲突和约束条件
