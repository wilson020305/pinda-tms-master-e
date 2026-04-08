# TMS系统数据库脚本说明文档

## 概述
本文档描述了TMS（运输管理系统）的数据库结构设计，包含所有必要的表结构和初始数据。

## 脚本文件列表

### 1. 主执行脚本
- **00_execute_all.sql** - 主执行脚本，按顺序执行所有数据库脚本

### 2. 基础数据库
- **01_create_database.sql** - 创建基础数据库 `pinda_tms`

### 3. 用户权限管理
- **02_user_permission_tables.sql** - 用户、角色、权限等相关表
  - `pd_user` - 用户表
  - `pd_role` - 角色表
  - `pd_permission` - 权限表
  - `pd_user_role` - 用户角色关联表
  - `pd_role_permission` - 角色权限关联表

### 4. 订单管理
- **03_order_management_tables.sql** - 订单、地址、货物等相关表
  - `pd_order` - 订单表
  - `pd_address` - 地址表
  - `pd_cargo` - 货物表

### 5. 调度任务管理
- **04_dispatch_task_tables.sql** - 调度任务相关表
  - `schedule_job` - 调度任务表
  - `schedule_job_log` - 调度任务日志表
  - `pd_order_classify` - 订单分类表
  - `pd_order_classify_order` - 订单分类订单关联表
  - `pd_order_classify_attach` - 订单分类附件表

### 6. 运输任务管理
- **05_transport_task_tables.sql** - 运输任务相关表
  - `pd_task_transport` - 运输任务表
  - `pd_driver_job` - 司机作业单表
  - `pd_task_pickup_dispatch` - 取派件任务表
  - `pd_transport_order` - 运单表

### 7. 基础数据管理
- **06_basic_data_tables.sql** - 基础数据相关表
  - `pd_agency` - 机构网点表
  - `pd_truck` - 车辆信息表
  - `pd_driver` - 司机信息表
  - `pd_courier` - 快递员信息表
  - `pd_transport_line` - 线路信息表

### 8. 数据插入脚本
- **08_simple_data_insert.sql** - 使用REPLACE INTO安全插入初始数据

### 9. 问题修复脚本
- **99_fix_data_issue.sql** - 修复数据插入问题，清理重复数据并重新插入

## 执行顺序
1. 执行 `00_execute_all.sql` 主脚本
2. 或者按顺序单独执行各个脚本
3. 如果遇到数据插入问题，可以执行 `99_fix_data_issue.sql` 修复脚本

## 数据插入问题解决方案

### 问题描述
如果执行脚本时遇到 "Duplicate entry" 错误，说明数据已经存在。

### 解决方案
1. **使用修复脚本**：执行 `99_fix_data_issue.sql` 清理重复数据并重新插入
2. **手动清理**：手动删除相关表中的重复数据，然后重新执行插入脚本
3. **使用REPLACE INTO**：修改脚本使用 `REPLACE INTO` 替代 `INSERT INTO`

### 修复脚本使用方法
```sql
-- 连接到数据库
mysql -u root -p pinda_tms

-- 执行修复脚本
source 99_fix_data_issue.sql;
```

## 数据库连接信息
- 数据库名：`pinda_tms`
- 字符集：`utf8mb4`
- 排序规则：`utf8mb4_unicode_ci`

## 默认数据
- 默认管理员用户：`admin` / `123456`
- 默认角色：系统管理员、普通用户、快递员、司机
- 默认权限：系统管理、订单管理、用户管理、角色管理

## 注意事项
1. 执行脚本前请确保MySQL服务已启动
2. 确保有足够的权限创建数据库和表
3. 建议在测试环境中先执行脚本
4. 生产环境执行前请备份现有数据
5. 如果遇到数据插入错误，使用修复脚本解决

## 表结构特点
- 所有表都使用 `varchar(64)` 作为主键ID
- 统一的时间字段命名：`create_time`、`update_time`
- 统一的状态字段：`status`（1-正常，0-禁用）
- 合理的索引设计，提高查询性能
- 完整的字段注释，便于维护

## 技术支持
如有问题，请查看代码中的实体类定义，确保表结构与代码匹配。
