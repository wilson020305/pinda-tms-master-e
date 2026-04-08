# TMS系统数据库初始化脚本执行顺序

## 概述
本文档说明了TMS系统数据库初始化脚本的正确执行顺序，确保数据库结构完整和数据一致性。

## 脚本执行顺序

### 1. 主执行脚本（推荐方式）
```sql
-- 使用主执行脚本，自动按顺序执行所有脚本
SOURCE 00_execute_all.sql;
```

### 2. 手动执行顺序（如果需要单独执行）

#### 第一步：创建数据库
```sql
SOURCE 01_create_database.sql;
```
- 创建 `pinda_tms` 数据库
- 设置字符集为 `utf8mb4`
- 设置排序规则为 `utf8mb4_unicode_ci`

#### 第二步：创建用户权限表
```sql
SOURCE 02_user_permission_tables.sql;
```
- 用户表 (`pd_user`)
- 角色表 (`pd_role`)
- 权限表 (`pd_permission`)
- 用户角色关联表 (`pd_user_role`)
- 角色权限关联表 (`pd_role_permission`)

#### 第三步：创建订单管理表
```sql
SOURCE 03_order_management_tables.sql;
```
- 订单表 (`pd_order`)
- 地址表 (`pd_address`)
- 货物表 (`pd_cargo`)

#### 第四步：创建调度任务表
```sql
SOURCE 04_dispatch_task_tables.sql;
```
- 调度任务表 (`schedule_job`)
- 调度任务日志表 (`schedule_job_log`)
- 订单分类表 (`pd_order_classify`)
- 订单分类订单关联表 (`pd_order_classify_order`)
- 订单分类附件表 (`pd_order_classify_attach`)

#### 第五步：创建运输任务表
```sql
SOURCE 05_transport_task_tables.sql;
```
- 运输任务表 (`pd_task_transport`)
- 司机作业单表 (`pd_driver_job`)
- 取派件任务表 (`pd_task_pickup_dispatch`)
- 运单表 (`pd_transport_order`)

#### 第六步：创建基础数据表
```sql
SOURCE 06_basic_data_tables.sql;
```
- 机构网点表 (`pd_agency`)
- 车辆信息表 (`pd_truck`)
- 司机信息表 (`pd_driver`)
- 快递员信息表 (`pd_courier`)
- 线路信息表 (`pd_transport_line`)

#### 第七步：创建客户和合作伙伴表
```sql
SOURCE 07_customer_partner_tables.sql;
```
- 客户表 (`pd_customer`)
- 合作伙伴表 (`pd_partner`)
- 客户地址表 (`pd_customer_address`)
- 客户联系人表 (`pd_customer_contact`)
- 客户合同表 (`pd_customer_contract`)
- 客户账户表 (`pd_customer_account`)
- 合作伙伴服务表 (`pd_partner_service`)
- 客户合作伙伴关联表 (`pd_customer_partner`)
- 客户标签表 (`pd_customer_tag`)
- 客户标签关联表 (`pd_customer_tag_relation`)
- 客户操作日志表 (`pd_customer_operation_log`)

#### 第八步：插入初始数据
```sql
SOURCE 08_simple_data_insert.sql;
```
- 使用 `REPLACE INTO` 安全插入初始数据
- 包含默认用户、角色、权限等基础数据

## Docker环境中的自动执行

在Docker环境中，数据库初始化脚本会自动按顺序执行：

```yaml
volumes:
  - ./database:/docker-entrypoint-initdb.d
```

Docker会按照文件名的字母顺序执行 `/docker-entrypoint-initdb.d` 目录下的脚本：
1. `00_execute_all.sql` - 主执行脚本
2. `01_create_database.sql` - 创建数据库
3. `02_user_permission_tables.sql` - 用户权限表
4. `03_order_management_tables.sql` - 订单管理表
5. `04_dispatch_task_tables.sql` - 调度任务表
6. `05_transport_task_tables.sql` - 运输任务表
7. `06_basic_data_tables.sql` - 基础数据表
8. `08_simple_data_insert.sql` - 初始数据

## 注意事项

### 1. 执行环境要求
- MySQL 8.0+
- 支持 `utf8mb4` 字符集
- 足够的权限创建数据库和表

### 2. 数据安全
- 生产环境执行前请备份现有数据
- 建议先在测试环境验证脚本
- 确保脚本执行权限正确

### 3. 常见问题处理
如果遇到数据插入错误（如重复键），可以执行修复脚本：
```sql
SOURCE 99_fix_data_issue.sql;
```

### 4. 验证执行结果
执行完成后，可以验证数据库结构：
```sql
-- 查看所有表
SHOW TABLES;

-- 查看表结构
DESCRIBE pd_user;
DESCRIBE pd_role;
DESCRIBE pd_permission;

-- 查看初始数据
SELECT * FROM pd_user;
SELECT * FROM pd_role;
SELECT * FROM pd_permission;
```

## 技术支持

如有问题，请检查：
1. MySQL版本兼容性
2. 字符集设置
3. 权限配置
4. 脚本语法

联系技术支持：research-maint@itcast.cn
