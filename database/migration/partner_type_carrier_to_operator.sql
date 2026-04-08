-- Migration: Normalize partner_type from CARRIER to OPERATOR
-- 注意：执行前请做好全库备份，并在测试环境验证通过后再在生产执行。

START TRANSACTION;

-- 统计受影响数据量
SELECT COUNT(1) AS before_count FROM pd_partner WHERE partner_type = 'CARRIER';

-- 执行迁移
UPDATE pd_partner SET partner_type = 'OPERATOR' WHERE partner_type = 'CARRIER';

-- 统计迁移后数据量
SELECT COUNT(1) AS after_count FROM pd_partner WHERE partner_type = 'CARRIER';
SELECT COUNT(1) AS operator_count FROM pd_partner WHERE partner_type = 'OPERATOR';

COMMIT;

-- 回滚脚本参见同目录 rollback_partner_type_operator_to_carrier.sql

