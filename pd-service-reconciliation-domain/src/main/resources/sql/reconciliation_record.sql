-- 对账记录表 & 示例数据

CREATE TABLE IF NOT EXISTS `pd_reconciliation_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `record_code` VARCHAR(50) NOT NULL COMMENT '对账记录编码',
  `customer_id` VARCHAR(64) NOT NULL COMMENT '客户ID',
  `customer_name` VARCHAR(100) DEFAULT NULL COMMENT '客户名称',
  `status` VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT '状态：PENDING/EXECUTED/CONFIRMED',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `execute_time` DATETIME DEFAULT NULL COMMENT '执行时间',
  `confirm_time` DATETIME DEFAULT NULL COMMENT '确认时间',
  `remark` VARCHAR(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='对账记录表';

-- 索引
CREATE INDEX IF NOT EXISTS `idx_recon_customer_id` ON `pd_reconciliation_record` (`customer_id`);
CREATE INDEX IF NOT EXISTS `idx_recon_status` ON `pd_reconciliation_record` (`status`);
CREATE INDEX IF NOT EXISTS `idx_recon_create_time` ON `pd_reconciliation_record` (`create_time`);

-- 示例数据
INSERT INTO `pd_reconciliation_record` (`record_code`,`customer_id`,`customer_name`,`status`,`remark`) VALUES
('RC20250101-001','CUST-1001','示例客户A','PENDING','初始化示例数据');

INSERT INTO `pd_reconciliation_record` (`record_code`,`customer_id`,`customer_name`,`status`,`execute_time`,`remark`) VALUES
('RC20250101-002','CUST-1002','示例客户B','EXECUTED',NOW(),'已执行的示例数据');

INSERT INTO `pd_reconciliation_record` (`record_code`,`customer_id`,`customer_name`,`status`,`confirm_time`,`remark`) VALUES
('RC20250101-003','CUST-1003','示例客户C','CONFIRMED',NOW(),'已确认的示例数据');

