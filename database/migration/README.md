# Partner Module Migrations

## 1) partner_type_carrier_to_operator.sql
- 目的：将历史 CARRIER 类型统一归并为 OPERATOR
- 使用：在确认无其它依赖后执行；建议先在测试环境跑

## 2) partner_type_enum_expand.sql
- 目的：扩展枚举，新增 DRIVER 与 OPERATOR，并更新视图与存储过程
- 注意：执行顺序建议先扩枚举，再视图/存储过程

## 3) rollback_partner_type_operator_to_carrier.sql
- 目的：回滚示例，仅供紧急恢复使用
- 使用：建议按ID名单精确回滚，避免误伤

