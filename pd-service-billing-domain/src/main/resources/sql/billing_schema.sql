-- 计费与结算模块数据库脚本

-- 计费订单表
CREATE TABLE IF NOT EXISTS `pd_billing_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `billing_order_code` varchar(50) NOT NULL COMMENT '计费订单编码',
  `order_code` varchar(50) NOT NULL COMMENT '原始订单编码',
  `transport_order_code` varchar(50) DEFAULT NULL COMMENT '运单编码',
  `customer_code` varchar(50) NOT NULL COMMENT '客户编码',
  `customer_name` varchar(100) DEFAULT NULL COMMENT '客户名称',
  `billing_type` varchar(20) NOT NULL COMMENT '计费类型',
  `billing_status` varchar(20) NOT NULL COMMENT '计费状态',
  `base_freight` decimal(10,2) NOT NULL COMMENT '基础运费',
  `additional_fee` decimal(10,2) DEFAULT NULL COMMENT '附加费用',
  `special_fee` decimal(10,2) DEFAULT NULL COMMENT '特殊费用',
  `discount_amount` decimal(10,2) DEFAULT NULL COMMENT '优惠金额',
  `tax_amount` decimal(10,2) DEFAULT NULL COMMENT '税费',
  `total_amount` decimal(10,2) NOT NULL COMMENT '总金额',
  `received_amount` decimal(10,2) DEFAULT NULL COMMENT '已收金额',
  `unpaid_amount` decimal(10,2) DEFAULT NULL COMMENT '未收金额',
  `billing_time` datetime DEFAULT NULL COMMENT '计费时间',
  `confirm_time` datetime DEFAULT NULL COMMENT '确认时间',
  `settlement_time` datetime DEFAULT NULL COMMENT '结算时间',
  `payment_method` varchar(20) DEFAULT NULL COMMENT '付款方式',
  `payment_status` varchar(20) DEFAULT NULL COMMENT '付款状态',
  `invoice_status` varchar(20) DEFAULT NULL COMMENT '发票状态',
  `invoice_number` varchar(50) DEFAULT NULL COMMENT '发票号码',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_billing_order_code` (`billing_order_code`),
  KEY `idx_order_code` (`order_code`),
  KEY `idx_customer_code` (`customer_code`),
  KEY `idx_billing_status` (`billing_status`),
  KEY `idx_billing_type` (`billing_type`),
  KEY `idx_payment_status` (`payment_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='计费订单表';

-- 结算订单表
CREATE TABLE IF NOT EXISTS `pd_settlement_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `settlement_order_code` varchar(50) NOT NULL COMMENT '结算订单编码',
  `customer_code` varchar(50) NOT NULL COMMENT '客户编码',
  `customer_name` varchar(100) DEFAULT NULL COMMENT '客户名称',
  `settlement_type` varchar(20) NOT NULL COMMENT '结算类型',
  `settlement_status` varchar(20) NOT NULL COMMENT '结算状态',
  `period_start_date` date NOT NULL COMMENT '结算周期开始日期',
  `period_end_date` date NOT NULL COMMENT '结算周期结束日期',
  `order_count` int(11) NOT NULL COMMENT '订单数量',
  `total_amount` decimal(10,2) NOT NULL COMMENT '总金额',
  `settled_amount` decimal(10,2) DEFAULT NULL COMMENT '已结算金额',
  `unsettled_amount` decimal(10,2) DEFAULT NULL COMMENT '未结算金额',
  `settlement_method` varchar(20) DEFAULT NULL COMMENT '结算方式',
  `settlement_time` datetime DEFAULT NULL COMMENT '结算时间',
  `settlement_user` varchar(50) DEFAULT NULL COMMENT '结算人',
  `audit_status` varchar(20) DEFAULT NULL COMMENT '审核状态',
  `audit_user` varchar(50) DEFAULT NULL COMMENT '审核人',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `audit_remark` varchar(500) DEFAULT NULL COMMENT '审核意见',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_settlement_order_code` (`settlement_order_code`),
  KEY `idx_customer_code` (`customer_code`),
  KEY `idx_settlement_status` (`settlement_status`),
  KEY `idx_settlement_type` (`settlement_type`),
  KEY `idx_period_date` (`period_start_date`, `period_end_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='结算订单表';

-- 付款记录表
CREATE TABLE IF NOT EXISTS `pd_payment_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `payment_record_code` varchar(50) NOT NULL COMMENT '付款记录编码',
  `billing_order_code` varchar(50) NOT NULL COMMENT '计费订单编码',
  `settlement_order_code` varchar(50) DEFAULT NULL COMMENT '结算订单编码',
  `customer_code` varchar(50) NOT NULL COMMENT '客户编码',
  `customer_name` varchar(100) DEFAULT NULL COMMENT '客户名称',
  `payment_type` varchar(20) NOT NULL COMMENT '付款类型',
  `payment_method` varchar(20) NOT NULL COMMENT '付款方式',
  `payment_amount` decimal(10,2) NOT NULL COMMENT '付款金额',
  `payment_status` varchar(20) NOT NULL COMMENT '付款状态',
  `payment_time` datetime DEFAULT NULL COMMENT '付款时间',
  `payment_user` varchar(50) DEFAULT NULL COMMENT '付款人',
  `receiver_user` varchar(50) DEFAULT NULL COMMENT '收款人',
  `bank_account` varchar(50) DEFAULT NULL COMMENT '银行账户',
  `bank_name` varchar(100) DEFAULT NULL COMMENT '银行名称',
  `transaction_number` varchar(100) DEFAULT NULL COMMENT '交易流水号',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_payment_record_code` (`payment_record_code`),
  KEY `idx_billing_order_code` (`billing_order_code`),
  KEY `idx_settlement_order_code` (`settlement_order_code`),
  KEY `idx_customer_code` (`customer_code`),
  KEY `idx_payment_status` (`payment_status`),
  KEY `idx_payment_type` (`payment_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='付款记录表';

-- 插入示例数据

-- 计费订单示例数据
INSERT INTO `pd_billing_order` (`billing_order_code`, `order_code`, `transport_order_code`, `customer_code`, `customer_name`, `billing_type`, `billing_status`, `base_freight`, `additional_fee`, `special_fee`, `discount_amount`, `tax_amount`, `total_amount`, `received_amount`, `unpaid_amount`, `payment_method`, `payment_status`, `invoice_status`, `remark`) VALUES
('BILL_001', 'ORDER_001', 'TRANS_001', 'CUST_001', '北京科技有限公司', 'RECEIVABLE', 'CALCULATED', 150.00, 20.00, 10.00, 5.00, 17.50, 192.50, 0.00, 192.50, 'ONLINE', 'UNPAID', 'NOT_ISSUED', '标准运输费用'),
('BILL_002', 'ORDER_002', 'TRANS_002', 'CUST_002', '上海贸易有限公司', 'RECEIVABLE', 'CONFIRMED', 200.00, 30.00, 15.00, 10.00, 23.50, 258.50, 258.50, 0.00, 'BANK_TRANSFER', 'PAID', 'ISSUED', '已确认并付款'),
('BILL_003', 'ORDER_003', 'TRANS_003', 'CUST_003', '广州物流公司', 'PAYABLE', 'PENDING', 120.00, 15.00, 8.00, 0.00, 14.30, 157.30, 0.00, 157.30, 'CASH', 'UNPAID', 'NOT_ISSUED', '待计费状态');

-- 结算订单示例数据
INSERT INTO `pd_settlement_order` (`settlement_order_code`, `customer_code`, `customer_name`, `settlement_type`, `settlement_status`, `period_start_date`, `period_end_date`, `order_count`, `total_amount`, `settled_amount`, `unsettled_amount`, `settlement_method`, `audit_status`, `remark`) VALUES
('SETTLE_001', 'CUST_001', '北京科技有限公司', 'RECEIVABLE', 'PENDING', '2024-01-01', '2024-01-31', 50, 15000.00, 0.00, 15000.00, 'MONTHLY', 'PENDING', '1月份应收结算'),
('SETTLE_002', 'CUST_002', '上海贸易有限公司', 'RECEIVABLE', 'COMPLETED', '2024-01-01', '2024-01-31', 30, 8000.00, 8000.00, 0.00, 'MONTHLY', 'APPROVED', '1月份应收结算已完成'),
('SETTLE_003', 'CUST_003', '广州物流公司', 'PAYABLE', 'PROCESSING', '2024-01-01', '2024-01-31', 20, 5000.00, 3000.00, 2000.00, 'MONTHLY', 'APPROVED', '1月份应付结算进行中');

-- 付款记录示例数据
INSERT INTO `pd_payment_record` (`payment_record_code`, `billing_order_code`, `settlement_order_code`, `customer_code`, `customer_name`, `payment_type`, `payment_method`, `payment_amount`, `payment_status`, `payment_time`, `payment_user`, `receiver_user`, `bank_account`, `bank_name`, `transaction_number`, `remark`) VALUES
('PAY_001', 'BILL_002', 'SETTLE_002', 'CUST_002', '上海贸易有限公司', 'RECEIVABLE', 'BANK_TRANSFER', 258.50, 'COMPLETED', '2024-01-15 10:30:00', '张三', '李四', '6222021234567890123', '中国工商银行', 'TX202401150001', '银行转账付款'),
('PAY_002', 'BILL_003', 'SETTLE_003', 'CUST_003', '广州物流公司', 'PAYABLE', 'CASH', 157.30, 'COMPLETED', '2024-01-20 14:20:00', '王五', '赵六', NULL, NULL, 'CASH202401200001', '现金付款'),
('PAY_003', 'BILL_001', NULL, 'CUST_001', '北京科技有限公司', 'RECEIVABLE', 'ONLINE', 192.50, 'PENDING', NULL, NULL, NULL, NULL, NULL, NULL, '在线支付待处理');
