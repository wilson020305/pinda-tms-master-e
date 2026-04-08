# 系统参数与数据维护任务设计说明

## 目标
- 用真实表结构承载系统参数与数据维护任务
- 统一权限码 system:param:manage 与 system:data:fix 的接口落地
- 为后续业务扩展提供清晰的数据模型与接口边界

## 业务理解
- 系统参数用于控制全局可配置项，例如默认费率、结算规则、阈值与开关
- 数据维护任务用于记录人工或自动的数据修复请求，支持追踪、回溯与审计

## 表结构

### pd_system_param
- name：参数名称，用于展示
- code：参数编码，用于唯一定位与读取
- value：参数值，支持文本或结构化 JSON
- description：参数说明
- status：ACTIVE / INACTIVE
- create_user / update_user：操作者标识
- create_time / update_time
- is_deleted：逻辑删除

### pd_data_fix_task
- task_code：任务编码
- type：任务类型，用于分类
- business_key：业务主键或外部关联键
- description：任务描述
- payload：任务输入数据
- status：PENDING / RUNNING / SUCCEEDED / FAILED / CANCELLED
- result：任务执行结果或错误信息
- operator_id：创建或执行人
- create_time / update_time
- is_deleted：逻辑删除

## 接口边界
- /authority/systemParam：系统参数增删改查
- /authority/dataFix：数据维护任务增删改查

## 权限策略
- system:param:manage：系统参数管理
- system:data:fix：数据维护任务管理

## 运行与迁移
- 数据库建表脚本位于 database/pinda_tms.sql 与 pd-aggregation/src/main/resources/sql
- 需要对现有环境执行表结构变更后再启用接口

## 后续建议
- 接入参数分组与环境维度，区分全局/业务/租户参数
- 数据维护任务可接入审批流与执行队列，增强可追踪性
