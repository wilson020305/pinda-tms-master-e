-- 对账管理模块数据库脚本

-- 对账订单表
CREATE TABLE IF NOT EXISTS `pd_reconciliation_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `reconciliation_order_code` varchar(50) NOT NULL COMMENT '对账订单编码',
  `customer_code` varchar(50) NOT NULL COMMENT '客户编码',
  `customer_name` varchar(100) DEFAULT NULL COMMENT '客户名称',
  `reconciliation_type` varchar(20) NOT NULL COMMENT '对账类型',
  `reconciliation_status` varchar(20) NOT NULL COMMENT '对账状态',
  `period_start_date` date NOT NULL COMMENT '对账周期开始日期',
  `period_end_date` date NOT NULL COMMENT '对账周期结束日期',
  `system_order_count` int(11) NOT NULL COMMENT '系统订单数量',
  `system_order_amount` decimal(10,2) NOT NULL COMMENT '系统订单金额',
  `customer_order_count` int(11) DEFAULT NULL COMMENT '客户订单数量',
  `customer_order_amount` decimal(10,2) DEFAULT NULL COMMENT '客户订单金额',
  `difference_order_count` int(11) DEFAULT NULL COMMENT '差异订单数量',
  `difference_amount` decimal(10,2) DEFAULT NULL COMMENT '差异金额',
  `reconciliation_time` datetime DEFAULT NULL COMMENT '对账时间',
  `reconciliation_user` varchar(50) DEFAULT NULL COMMENT '对账人',
  `confirm_status` varchar(20) DEFAULT NULL COMMENT '确认状态',
  `confirm_user` varchar(50) DEFAULT NULL COMMENT '确认人',
  `confirm_time` datetime DEFAULT NULL COMMENT '确认时间',
  `confirm_remark` varchar(500) DEFAULT NULL COMMENT '确认意见',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_reconciliation_order_code` (`reconciliation_order_code`),
  KEY `idx_customer_code` (`customer_code`),
  KEY `idx_reconciliation_status` (`reconciliation_status`),
  KEY `idx_reconciliation_type` (`reconciliation_type`),
  KEY `idx_period_date` (`period_start_date`, `period_end_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='对账订单表';

-- 对账明细表
CREATE TABLE IF NOT EXISTS `pd_reconciliation_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `reconciliation_detail_code` varchar(50) NOT NULL COMMENT '对账明细编码',
  `reconciliation_order_code` varchar(50) NOT NULL COMMENT '对账订单编码',
  `order_code` varchar(50) NOT NULL COMMENT '订单编码',
  `transport_order_code` varchar(50) DEFAULT NULL COMMENT '运单编码',
  `customer_code` varchar(50) NOT NULL COMMENT '客户编码',
  `customer_name` varchar(100) DEFAULT NULL COMMENT '客户名称',
  `system_order_amount` decimal(10,2) NOT NULL COMMENT '系统订单金额',
  `customer_order_amount` decimal(10,2) DEFAULT NULL COMMENT '客户订单金额',
  `difference_amount` decimal(10,2) DEFAULT NULL COMMENT '差异金额',
  `difference_type` varchar(20) DEFAULT NULL COMMENT '差异类型',
  `difference_reason` varchar(500) DEFAULT NULL COMMENT '差异原因',
  `process_status` varchar(20) NOT NULL COMMENT '处理状态',
  `process_user` varchar(50) DEFAULT NULL COMMENT '处理人',
  `process_time` datetime DEFAULT NULL COMMENT '处理时间',
  `process_result` varchar(500) DEFAULT NULL COMMENT '处理结果',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_reconciliation_detail_code` (`reconciliation_detail_code`),
  KEY `idx_reconciliation_order_code` (`reconciliation_order_code`),
  KEY `idx_order_code` (`order_code`),
  KEY `idx_customer_code` (`customer_code`),
  KEY `idx_process_status` (`process_status`),
  KEY `idx_difference_type` (`difference_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='对账明细表';

-- 插入示例数据

-- 对账订单示例数据
INSERT INTO `pd_reconciliation_order` (`reconciliation_order_code`, `customer_code`, `customer_name`, `reconciliation_type`, `reconciliation_status`, `period_start_date`, `period_end_date`, `system_order_count`, `system_order_amount`, `customer_order_count`, `customer_order_amount`, `difference_order_count`, `difference_amount`, `reconciliation_user`, `confirm_status`, `remark`) VALUES
('RECON_001', 'CUST_001', '北京科技有限公司', 'RECEIVABLE', 'COMPLETED', '2024-01-01', '2024-01-31', 50, 15000.00, 50, 15000.00, 0, 0.00, '张三', 'CONFIRMED', '1月份应收对账已完成'),
('RECON_002', 'CUST_002', '上海贸易有限公司', 'RECEIVABLE', 'DISPUTED', '2024-01-01', '2024-01-31', 30, 8000.00, 28, 7500.00, 2, 500.00, '李四', 'PENDING', '1月份应收对账有差异'),
('RECON_003', 'CUST_003', '广州物流公司', 'PAYABLE', 'PROCESSING', '2024-01-01', '2024-01-31', 20, 5000.00, NULL, NULL, NULL, NULL, '王五', 'PENDING', '1月份应付对账进行中');

-- 对账明细示例数据
INSERT INTO `pd_reconciliation_detail` (`reconciliation_detail_code`, `reconciliation_order_code`, `order_code`, `transport_order_code`, `customer_code`, `customer_name`, `system_order_amount`, `customer_order_amount`, `difference_amount`, `difference_type`, `difference_reason`, `process_status`, `process_user`, `process_result`, `remark`) VALUES
('DETAIL_001', 'RECON_001', 'ORDER_001', 'TRANS_001', 'CUST_001', '北京科技有限公司', 192.50, 192.50, 0.00, 'NO_DIFFERENCE', NULL, 'RESOLVED', '张三', '金额一致', '无差异订单'),
('DETAIL_002', 'RECON_002', 'ORDER_002', 'TRANS_002', 'CUST_002', '上海贸易有限公司', 258.50, 250.00, 8.50, 'AMOUNT_DIFFERENCE', '客户认为附加费用过高', 'PROCESSING', '李四', '正在协商处理', '金额差异订单'),
('DETAIL_003', 'RECON_002', 'ORDER_003', 'TRANS_003', 'CUST_002', '上海贸易有限公司', 157.30, NULL, 157.30, 'MISSING_ORDER', '客户系统中无此订单', 'PENDING', NULL, NULL, '缺失订单'),
('DETAIL_004', 'RECON_003', 'ORDER_004', 'TRANS_004', 'CUST_003', '广州物流公司', 300.00, NULL, NULL, NULL, NULL, 'PENDING', NULL, NULL, '待处理订单');
