-- Rollback: Revert partner_type from OPERATOR back to CARRIER for selected records
-- 注意：仅在确认需要回滚时执行。建议基于备份或事先导出的ID集合精准回滚。

-- 示例：将指定ID集合回滚（请替换 1,2,3 为真实ID）
-- UPDATE pd_partner SET partner_type = 'CARRIER' WHERE id IN (1,2,3) AND partner_type = 'OPERATOR';

-- 或者（不建议）全量回滚：
-- UPDATE pd_partner SET partner_type = 'CARRIER' WHERE partner_type = 'OPERATOR';

