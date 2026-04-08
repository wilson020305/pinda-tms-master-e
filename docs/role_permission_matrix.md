## 角色权限矩阵

| 模块 | 功能点/操作 | actionKey | 客户用户 | 业务管理员 | 系统管理员 |
| --- | --- | --- | --- | --- | --- |
| 首页 | 首页访问 | page.dashboard.view | ✓ | ✓ | ✓ |
| 订单管理 | 新建订单 | order.create | ✓ | ✓ | ✓ |
| 订单管理 | 编辑订单 | order.edit | - | ✓ | ✓ |
| 订单管理 | 批量确认 | order.batch.confirm | - | ✓ | ✓ |
| 订单管理 | 批量调度 | order.batch.dispatch | - | ✓ | ✓ |
| 订单管理 | 导出订单 | order.export | - | ✓ | ✓ |
| 订单管理 | 订单流转操作 | order.lifecycle | - | ✓ | ✓ |
| 系统管理 | 新增用户 | system.user.create | - | - | ✓ |
| 系统管理 | 编辑用户 | system.user.edit | - | - | ✓ |
| 系统管理 | 删除用户 | system.user.delete | - | - | ✓ |
| 系统管理 | 新增角色 | system.role.create | - | - | ✓ |
| 系统管理 | 编辑角色 | system.role.edit | - | - | ✓ |
| 系统管理 | 角色授权 | system.role.permission | - | - | ✓ |
| 系统管理 | 删除角色 | system.role.delete | - | - | ✓ |
| 系统管理 | 新增权限 | system.permission.create | - | - | ✓ |
| 系统管理 | 编辑权限 | system.permission.edit | - | - | ✓ |
| 系统管理 | 删除权限 | system.permission.delete | - | - | ✓ |

## 角色说明

| 角色 | 说明 |
| --- | --- |
| 客户用户 | 主要进行下单与自助查询，不进入系统管理类操作 |
| 业务管理员 | 负责订单调度与业务推进，可执行订单流转和导出 |
| 系统管理员 | 拥有全量页面和全量操作权限 |
