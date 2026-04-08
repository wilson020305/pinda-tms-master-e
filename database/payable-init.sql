USE pinda_tms;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `pd_payable_record`;
CREATE TABLE `pd_payable_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `payable_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `order_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `partner_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `partner_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `partner_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `payable_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `payable_amount` decimal(18, 2) NULL DEFAULT 0.00,
  `paid_amount` decimal(18, 2) NULL DEFAULT 0.00,
  `unpaid_amount` decimal(18, 2) NULL DEFAULT 0.00,
  `payment_status` tinyint NULL DEFAULT 1,
  `payment_terms` int NULL DEFAULT NULL,
  `payable_date` datetime NULL DEFAULT NULL,
  `due_date` datetime NULL DEFAULT NULL,
  `last_payment_date` datetime NULL DEFAULT NULL,
  `invoice_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `invoice_amount` decimal(18, 2) NULL DEFAULT NULL,
  `tax_amount` decimal(18, 2) NULL DEFAULT NULL,
  `tax_rate` decimal(8, 4) NULL DEFAULT NULL,
  `currency` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'CNY',
  `exchange_rate` decimal(18, 6) NULL DEFAULT NULL,
  `settlement_method` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `audit_status` tinyint NULL DEFAULT 0,
  `audit_user` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `audit_time` datetime NULL DEFAULT NULL,
  `audit_comment` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `business_status` tinyint NULL DEFAULT 1,
  `account_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `cost_center` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `budget_subject` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `payment_method` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `bank_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `bank_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `version` int NULL DEFAULT 1,
  `data_source` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'SYSTEM',
  `external_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `priority` tinyint NULL DEFAULT 2,
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_user` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `update_user` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_payable_no`(`payable_no`) USING BTREE,
  INDEX `idx_payable_order_no`(`order_no`) USING BTREE,
  INDEX `idx_payable_partner_id`(`partner_id`) USING BTREE,
  INDEX `idx_payable_payment_status`(`payment_status`) USING BTREE,
  INDEX `idx_payable_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

DROP TABLE IF EXISTS `pd_payment_approval`;
CREATE TABLE `pd_payment_approval`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `payable_record_id` bigint NULL DEFAULT NULL,
  `request_amount` decimal(18, 2) NULL DEFAULT 0.00,
  `actual_amount` decimal(18, 2) NULL DEFAULT NULL,
  `payment_method` tinyint NULL DEFAULT 1,
  `approval_status` tinyint NULL DEFAULT 1,
  `applicant` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `application_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `approver` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `approval_time` datetime NULL DEFAULT NULL,
  `approval_comment` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `payment_time` datetime NULL DEFAULT NULL,
  `payment_voucher` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_user` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `update_user` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_approval_payable_record_id`(`payable_record_id`) USING BTREE,
  INDEX `idx_approval_status`(`approval_status`) USING BTREE,
  INDEX `idx_approval_applicant`(`applicant`) USING BTREE,
  INDEX `idx_approval_approver`(`approver`) USING BTREE,
  INDEX `idx_approval_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

INSERT INTO `pd_payable_record` (`payable_no`, `order_id`, `order_no`, `partner_id`, `partner_name`, `partner_type`, `payable_type`, `payable_amount`, `paid_amount`, `unpaid_amount`, `payment_status`, `payment_terms`, `payable_date`, `due_date`, `settlement_method`, `payment_method`, `priority`, `remark`, `create_time`, `update_time`, `create_user`, `update_user`, `is_deleted`) VALUES
('PAY2025030001', 'ORDER_10001', 'TMS20250301001', 'PARTNER_1001', '华北承运商A', 'CARRIER', 'FREIGHT', 1280.50, 0.00, 1280.50, 1, 30, '2025-03-01 10:00:00', '2025-03-31 23:59:59', 'MONTHLY', 'BANK', 2, '3月第一批运费应付', '2025-03-01 10:00:00', '2025-03-01 10:00:00', 'system', 'system', 0),
('PAY2025030002', 'ORDER_10002', 'TMS20250301002', 'PARTNER_1002', '华东供应商B', 'SUPPLIER', 'SERVICE', 860.00, 300.00, 560.00, 2, 15, '2025-03-02 11:30:00', '2025-03-17 23:59:59', 'WEEKLY', 'BANK', 3, '装卸服务费部分付款', '2025-03-02 11:30:00', '2025-03-05 14:20:00', 'system', 'finance01', 0),
('PAY2025030003', 'ORDER_10003', 'TMS20250301003', 'PARTNER_1003', '华南承运商C', 'CARRIER', 'FUEL', 520.00, 520.00, 0.00, 3, 7, '2025-03-03 09:15:00', '2025-03-10 23:59:59', 'IMMEDIATE', 'ONLINE', 1, '燃油附加费已结清', '2025-03-03 09:15:00', '2025-03-06 16:00:00', 'system', 'finance02', 0),
('PAY2025030004', 'ORDER_10004', 'TMS20250301004', 'PARTNER_1001', '华北承运商A', 'CARRIER', 'FREIGHT', 2300.00, 0.00, 2300.00, 1, 30, '2025-03-04 13:40:00', '2025-04-03 23:59:59', 'MONTHLY', 'BANK', 4, '紧急线路运费待付款', '2025-03-04 13:40:00', '2025-03-04 13:40:00', 'system', 'system', 0),
('PAY2025030005', 'ORDER_10005', 'TMS20250301005', 'PARTNER_1004', '西南供应商D', 'SUPPLIER', 'OTHER', 410.75, 0.00, 410.75, 1, 20, '2025-03-05 15:10:00', '2025-03-25 23:59:59', 'MONTHLY', 'CHECK', 2, '临时仓储费用', '2025-03-05 15:10:00', '2025-03-05 15:10:00', 'system', 'system', 0);

INSERT INTO `pd_payment_approval` (`payable_record_id`, `request_amount`, `actual_amount`, `payment_method`, `approval_status`, `applicant`, `application_time`, `approver`, `approval_time`, `approval_comment`, `payment_time`, `payment_voucher`, `remark`, `create_time`, `update_time`, `create_user`, `update_user`, `is_deleted`) VALUES
(1, 1280.50, NULL, 1, 1, 'finance01', '2025-03-06 09:00:00', 'approver01', NULL, NULL, NULL, NULL, '3月第一批应付发起审批', '2025-03-06 09:00:00', '2025-03-06 09:00:00', 'finance01', 'finance01', 0),
(2, 560.00, 560.00, 1, 2, 'finance02', '2025-03-06 10:30:00', 'approver02', '2025-03-06 11:00:00', '金额核对通过', '2025-03-07 14:00:00', 'VOUCHER-20250307-001', '部分付款尾款审批通过并已支付', '2025-03-06 10:30:00', '2025-03-07 14:00:00', 'finance02', 'approver02', 0),
(4, 2300.00, NULL, 1, 3, 'finance01', '2025-03-06 15:20:00', 'approver01', '2025-03-06 16:10:00', '请补充运输签收单据', NULL, NULL, '资料不完整暂驳回', '2025-03-06 15:20:00', '2025-03-06 16:10:00', 'finance01', 'approver01', 0);

SET FOREIGN_KEY_CHECKS = 1;
