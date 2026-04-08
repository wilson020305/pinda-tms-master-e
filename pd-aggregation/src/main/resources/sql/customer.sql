-- 客户表
CREATE TABLE IF NOT EXISTS `pd_customer` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `customer_code` varchar(50) NOT NULL COMMENT '客户编码',
  `customer_name` varchar(200) NOT NULL COMMENT '客户名称',
  `customer_type` varchar(50) DEFAULT 'enterprise' COMMENT '客户类型：enterprise-企业，individual-个人，vip-VIP',
  `business_license` varchar(100) DEFAULT NULL COMMENT '营业执照号',
  `tax_number` varchar(100) DEFAULT NULL COMMENT '税务登记号',
  `legal_person` varchar(100) DEFAULT NULL COMMENT '法人代表',
  `contact_person` varchar(100) DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `contact_email` varchar(100) DEFAULT NULL COMMENT '联系邮箱',
  `contact_address` varchar(500) DEFAULT NULL COMMENT '联系地址',
  `credit_limit` decimal(15,2) DEFAULT 0.00 COMMENT '信用额度',
  `payment_terms` varchar(200) DEFAULT NULL COMMENT '付款条件',
  `customer_level` varchar(50) DEFAULT 'normal' COMMENT '客户等级：normal-普通，silver-银牌，gold-金牌，diamond-钻石',
  `status` varchar(20) DEFAULT 'active' COMMENT '状态：active-激活，inactive-停用，suspended-暂停',
  `source` varchar(100) DEFAULT NULL COMMENT '客户来源',
  `industry` varchar(100) DEFAULT NULL COMMENT '所属行业',
  `annual_revenue` decimal(15,2) DEFAULT NULL COMMENT '年营业额',
  `employee_count` int(11) DEFAULT NULL COMMENT '员工数量',
  `remark` text COMMENT '备注',
  `create_user` varchar(50) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user` varchar(50) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_customer_code` (`customer_code`),
  KEY `idx_customer_name` (`customer_name`),
  KEY `idx_customer_type` (`customer_type`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户信息表';

-- 插入一些测试数据
INSERT INTO `pd_customer` (`customer_code`, `customer_name`, `customer_type`, `contact_person`, `contact_phone`, `contact_email`, `contact_address`, `customer_level`, `status`, `industry`, `remark`) VALUES
('CUS001', 'SF Express Co Ltd', 'enterprise', 'Zhang Manager', '13800138001', 'zhang@sf-express.com', 'Shenzhen Futian District Yitian Road 6009', 'gold', 'active', 'Logistics', 'Important Partner'),
('CUS002', 'JD Logistics Group', 'enterprise', 'Li Director', '13800138002', 'li@jdl.com', 'Beijing Daxing District JD Headquarters', 'diamond', 'active', 'E-commerce Logistics', 'VIP Customer'),
('CUS003', 'ZTO Express Co Ltd', 'enterprise', 'Wang Manager', '13800138003', 'wang@zto.com', 'Shanghai Qingpu District Huaxin Town', 'silver', 'active', 'Express Service', 'Long-term Partner'),
('CUS004', 'STO Express Co Ltd', 'enterprise', 'Zhao Manager', '13800138004', 'zhao@sto.com.cn', 'Shanghai Fengxian District Shenlong Park', 'normal', 'active', 'Express Service', 'Regular Customer'),
('CUS005', 'YTO Express Co Ltd', 'enterprise', 'Qian Manager', '13800138005', 'qian@yto.net.cn', 'Shanghai Qingpu District Huaxin Town', 'gold', 'active', 'Express Service', 'Key Customer');
