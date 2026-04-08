# TMS系统数据库脚本导入指南（小白版）

## 📋 概述

本指南将手把手教您如何导入TMS运输管理系统的数据库脚本。即使您是电脑小白，按照本指南操作也能轻松完成。

## 🎯 导入目标

完成本指南后，您将拥有：
- ✅ 完整的TMS数据库结构
- ✅ 必要的测试数据
- ✅ 可以正常运行的TMS系统

## 📋 准备工作

### 1. 确认环境信息
- **数据库类型**：MySQL 8.0
- **数据库名称**：`pinda_tms`
- **用户名**：`root`
- **密码**：`123456`
- **主机**：`localhost`
- **端口**：`3306`

### 2. 确认MySQL已安装
- **MySQL安装路径**：`C:\Program Files\MySQL\MySQL Server 8.0\bin`

## 🚀 导入步骤

### 步骤1：打开命令行工具

#### 方法1：使用Windows搜索
1. 按 `Win + R` 键
2. 输入 `cmd` 
3. 按 `Enter` 键

#### 方法2：使用开始菜单
1. 点击开始菜单
2. 搜索 `命令提示符` 或 `cmd`
3. 点击打开

### 步骤2：进入项目目录

在命令行中输入以下命令（复制粘贴即可）：

```bash
cd "c:\Users\weisen\OneDrive\xwechat_files\wxid_fqy1obr7zfj432_15d9\msg\file\2025-08\tms\pinda-tms-master(1)\pinda-tms-master"
```

**💡 小贴士**：
- 直接复制上面的命令
- 在命令行中右键点击，选择"粘贴"
- 按 `Enter` 键执行

### 步骤3：连接到MySQL数据库

输入以下命令连接数据库：

```bash
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456
```

**看到这样的提示说明连接成功**：
```
mysql>
```

### 步骤4：创建数据库

在MySQL命令行中输入：

```sql
CREATE DATABASE IF NOT EXISTS pinda_tms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**💡 解释**：这条命令创建了名为 `pinda_tms` 的数据库

### 步骤5：选择数据库

```sql
USE pinda_tms;
```

**💡 解释**：这条命令告诉MySQL我们要在 `pinda_tms` 数据库中工作

### 步骤6：导入数据库脚本

#### 6.1 导入完整数据库脚本（推荐方式）

```sql
SOURCE database/tms_complete_database.sql;
```

**预期结果**：看到类似这样的输出
```
Query OK, 0 rows affected (0.01 sec)
Database changed
Query OK, 0 rows affected (0.02 sec)
Query OK, 0 rows affected (0.03 sec)
...
Query OK, 3 rows affected (0.01 sec)
Records: 3  Duplicates: 0  Warnings: 0
```

**💡 说明**：这个脚本会自动完成所有操作，包括：
- 创建数据库
- 创建所有表结构
- 插入测试数据

#### 6.2 可选：补充表结构（如果需要）

```sql
SOURCE database_complete_tables.sql;
```

**💡 注意**：只有在主脚本缺少某些表时才需要执行

#### 6.3 可选：添加测试数据（选择其中一个）

**选项1：完整测试数据**
```sql
SOURCE database_test_data.sql;
```

**选项2：简化测试数据**
```sql
SOURCE database_simple_test_data.sql;
```

**选项3：修复版测试数据**
```sql
SOURCE database_test_data_fixed.sql;
```

**💡 建议**：首次使用推荐选择 `database_simple_test_data.sql`

### 步骤7：验证导入结果

#### 7.1 查看所有表

```sql
SHOW TABLES;
```

**预期结果**：应该看到类似这样的表列表
```
+----------------------+
| Tables_in_pinda_tms  |
+----------------------+
| pd_driver_job        |
| pd_task_pickup_dispatch |
| pd_transport_order   |
| pd_task_transport    |
| pd_agency            |
| pd_driver            |
| pd_courier           |
| pd_truck             |
| pd_truck_driver      |
+----------------------+
```

#### 7.2 检查数据是否导入成功

```sql
SELECT COUNT(*) as '机构数量' FROM pd_agency;
SELECT COUNT(*) as '司机数量' FROM pd_driver;
SELECT COUNT(*) as '快递员数量' FROM pd_courier;
```

**预期结果**：应该看到有数据
```
+----------+
| 机构数量 |
+----------+
|        3 |
+----------+

+----------+
| 司机数量 |
+----------+
|        3 |
+----------+

+------------+
| 快递员数量 |
+------------+
|          3 |
+------------+
```

### 步骤8：退出MySQL

```sql
EXIT;
```

或者直接按 `Ctrl + C` 退出

## ✅ 验证导入成功

### 方法1：通过命令行验证

重新连接数据库并查询：

```bash
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456 -D pinda_tms -e "SHOW TABLES;"
```

### 方法2：通过应用程序验证

1. 启动TMS后端服务
2. 访问健康检查接口：`http://localhost:8191/tms-api/api-doc/health`
3. 如果返回200状态码，说明数据库连接正常

## 🚨 常见问题解决

### 问题1：提示"mysql不是内部或外部命令"

**解决方案**：
使用完整路径：
```bash
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456
```

### 问题2：提示"Access denied for user 'root'"

**解决方案**：
1. 确认密码是否正确（应该是123456）
2. 如果密码不对，请联系系统管理员

### 问题3：提示"Can't connect to MySQL server"

**解决方案**：
1. 确认MySQL服务是否启动
2. 按 `Win + R`，输入 `services.msc`
3. 找到 `MySQL80` 服务，确保状态为"正在运行"

### 问题4：提示"No such file or directory"

**解决方案**：
1. 确认您在正确的项目目录中
2. 重新执行步骤2的目录切换命令

### 问题5：导入过程中出现错误

**解决方案**：
1. 记录错误信息
2. 删除数据库重新开始：
```sql
DROP DATABASE IF EXISTS pinda_tms;
CREATE DATABASE pinda_tms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pinda_tms;
```

## 📝 完整操作示例

以下是完整的操作流程（复制粘贴即可）：

```bash
# 1. 进入项目目录
cd "c:\Users\weisen\OneDrive\xwechat_files\wxid_fqy1obr7zfj432_15d9\msg\file\2025-08\tms\pinda-tms-master(1)\pinda-tms-master"

# 2. 连接MySQL
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456
```

然后在MySQL命令行中执行：

```sql
-- 3. 导入完整数据库（推荐方式）
SOURCE database/tms_complete_database.sql;

-- 4. 验证导入结果
SHOW TABLES;
SELECT COUNT(*) as '用户数量' FROM pd_user;
SELECT COUNT(*) as '机构数量' FROM pd_agency;
SELECT COUNT(*) as '司机数量' FROM pd_driver;

-- 5. 退出
EXIT;
```

**或者分步执行**：
```sql
-- 3. 创建数据库
CREATE DATABASE IF NOT EXISTS pinda_tms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 4. 选择数据库
USE pinda_tms;

-- 5. 导入完整脚本
SOURCE database/tms_complete_database.sql;

-- 6. 可选：补充表结构
SOURCE database_complete_tables.sql;

-- 7. 可选：添加测试数据
SOURCE database_test_data.sql;

-- 8. 验证导入
SHOW TABLES;
SELECT COUNT(*) FROM pd_user;
SELECT COUNT(*) FROM pd_agency;

-- 9. 退出
EXIT;
```

## 🎉 导入完成

恭喜！您已经成功导入了TMS系统的数据库脚本。现在您可以：

1. ✅ 启动TMS后端服务
2. ✅ 启动前端管理系统
3. ✅ 启动微信小程序
4. ✅ 进行功能测试

## 📞 需要帮助？

如果在导入过程中遇到任何问题：

1. **仔细阅读错误信息**
2. **检查常见问题解决方案**
3. **确保按照步骤顺序执行**
4. **如果问题仍然存在，请联系技术支持**

**记住**：每一步都很重要，不要跳过任何步骤！

## 📂 数据库脚本文件说明

### 脚本文件位置
TMS系统的数据库脚本分布在以下位置：

```
pinda-tms-master/
├── database/                     # 主要数据库脚本目录
│   ├── tms_complete_database.sql     # 完整数据库脚本（推荐）
│   ├── tms_production_database.sql  # 生产环境脚本
│   └── README.md                     # 脚本说明文档
├── database_complete_tables.sql      # 补充表结构脚本
├── database_simple_test_data.sql     # 简单测试数据
└── database_test_data.sql            # 完整测试数据
```

### 主要脚本文件说明

#### 1. tms_complete_database.sql（推荐使用）
- **位置**：`database/tms_complete_database.sql`
- **作用**：一键创建完整的TMS数据库
- **包含内容**：
  - 完整的数据库结构（30+张表）
  - 丰富的测试数据
  - 用户权限管理表
  - 订单管理表
  - 运输任务表
  - 基础数据表
  - 客户和合作伙伴表

#### 2. tms_production_database.sql
- **位置**：`database/tms_production_database.sql`
- **作用**：生产环境数据库脚本
- **特点**：只包含表结构，不包含测试数据

#### 3. database_complete_tables.sql
- **位置**：根目录下
- **作用**：补充缺失的表结构
- **使用场景**：如果主脚本缺少某些表时使用

#### 4. database_test_data.sql
- **位置**：根目录下
- **作用**：插入完整的测试数据
- **包含数据**：
  - 用户和角色数据
  - 机构网点数据（北京、上海、广州）
  - 司机和快递员信息
  - 车辆和运输任务数据
  - 订单和地址数据

#### 5. database_simple_test_data.sql
- **位置**：根目录下
- **作用**：插入简化的测试数据
- **特点**：数据量较少，适合快速测试

#### 6. database_test_data_fixed.sql
- **位置**：根目录下
- **作用**：修复版的测试数据
- **特点**：解决了数据冲突问题

## 🔄 重新导入数据库

如果需要重新导入数据库（比如数据出错了），请按以下步骤：

### 1. 删除现有数据库
```sql
DROP DATABASE IF EXISTS pinda_tms;
```

### 2. 重新创建数据库
```sql
CREATE DATABASE pinda_tms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 重新导入脚本
按照上面的步骤5-6重新导入即可。

## 🛠️ 高级操作（可选）

### 备份数据库
如果您想备份当前数据库：

```bash
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysqldump" -u root -p123456 pinda_tms > backup.sql
```

### 从备份恢复
如果您想从备份恢复数据库：

```bash
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456 pinda_tms < backup.sql
```

## 📊 数据库表关系图

```
机构网点 (pd_agency)
    ↓
司机信息 (pd_driver) ←→ 车辆信息 (pd_truck)
    ↓                      ↓
司机作业单 (pd_driver_job) ←→ 车次信息 (pd_truck_driver)
    ↓
运输任务 (pd_task_transport)
    ↓
取派件任务 (pd_task_pickup_dispatch) ←→ 快递员信息 (pd_courier)
    ↓
运单 (pd_transport_order)
```

## ⚡ 快速验证命令

导入完成后，可以使用这些命令快速验证：

```bash
# 一键验证所有表和数据
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456 -D pinda_tms -e "
SHOW TABLES;
SELECT '机构数量:', COUNT(*) FROM pd_agency;
SELECT '司机数量:', COUNT(*) FROM pd_driver;
SELECT '快递员数量:', COUNT(*) FROM pd_courier;
SELECT '车辆数量:', COUNT(*) FROM pd_truck;
SELECT '运输任务数量:', COUNT(*) FROM pd_task_transport;
"
```

---

**💡 小贴士**：建议将本指南保存到桌面，方便随时查看。

**🎯 记住**：数据库是TMS系统的基础，正确导入数据库脚本是系统正常运行的前提！

## 🎮 一键操作工具

为了让小白用户更容易操作，我们提供了两个批处理脚本：

### 1. 一键导入脚本：`quick-import-database.bat`

**作用**：自动完成所有数据库导入操作
**使用方法**：
1. 双击 `quick-import-database.bat` 文件
2. 等待脚本自动执行完成
3. 看到"🎉 数据库导入完成！"表示成功

**优点**：
- ✅ 无需手动输入命令
- ✅ 自动检查环境和错误
- ✅ 提供详细的执行反馈
- ✅ 自动验证导入结果

### 2. 数据库检查脚本：`check-database.bat`

**作用**：检查数据库状态和数据完整性
**使用方法**：
1. 双击 `check-database.bat` 文件
2. 查看检查结果和系统就绪度
3. 根据提示进行相应操作

**检查内容**：
- ✅ MySQL连接状态
- ✅ 数据库是否存在
- ✅ 表结构是否完整
- ✅ 测试数据是否充足
- ✅ 系统就绪度评分

## 📋 操作流程推荐

### 首次安装流程
1. **阅读本指南** → 了解基本概念
2. **运行一键导入** → 双击 `quick-import-database.bat`
3. **验证结果** → 双击 `check-database.bat`
4. **启动系统** → 启动TMS后端和前端

### 日常维护流程
1. **定期检查** → 运行 `check-database.bat`
2. **问题修复** → 如有问题，重新运行 `quick-import-database.bat`
3. **数据备份** → 使用高级操作中的备份命令

## 🆘 紧急救援

如果系统出现严重问题，按以下顺序操作：

### 1. 快速诊断
```bash
# 双击运行
check-database.bat
```

### 2. 重置数据库
```bash
# 双击运行
quick-import-database.bat
```

### 3. 验证修复
```bash
# 双击运行
check-database.bat
```

### 4. 联系支持
如果以上步骤都无法解决问题，请联系技术支持并提供：
- 错误截图
- check-database.bat 的输出结果
- 系统环境信息

## 📱 移动端友好提示

如果您在手机或平板上查看本指南：
1. **建议在电脑上操作**：数据库操作需要在安装MySQL的电脑上进行
2. **保存指南到云盘**：方便在电脑上查看
3. **截图保存关键步骤**：方便操作时参考

---

## 📋 实际使用的数据库脚本清单

根据项目实际情况，以下是TMS系统使用的数据库脚本：

### 🎯 主要脚本（必须）
1. **database/tms_complete_database.sql** - 完整数据库脚本（推荐）
2. **database_complete_tables.sql** - 补充表结构脚本

### 🎯 测试数据脚本（选择一个）
1. **database_simple_test_data.sql** - 简化测试数据（推荐新手）
2. **database_test_data_fixed.sql** - 修复版测试数据
3. **database_test_data.sql** - 完整测试数据

### 🎯 推荐导入顺序
```sql
-- 1. 导入完整数据库（包含表结构和基础数据）
SOURCE database/tms_complete_database.sql;

-- 2. 补充表结构（如果需要）
SOURCE database_complete_tables.sql;

-- 3. 添加测试数据（推荐简化版）
SOURCE database_simple_test_data.sql;
```

### 🎯 一键导入命令
```bash
# 使用一键脚本（最简单）
双击运行: quick-import-database.bat

# 或手动执行
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql" -u root -p123456 < database/tms_complete_database.sql
```

**🎊 恭喜您完成了TMS数据库的导入！现在您的系统已经准备就绪，可以开始使用TMS运输管理系统的所有功能了！**
