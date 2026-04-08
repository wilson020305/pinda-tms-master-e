-- 货物主数据模块数据库表结构

-- 1. 货物信息表
CREATE TABLE `pd_cargo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '货物ID',
  `name` varchar(100) NOT NULL COMMENT '货物名称',
  `code` varchar(50) NOT NULL COMMENT '货物编码',
  `category` varchar(20) NOT NULL COMMENT '货物分类',
  `type` varchar(20) DEFAULT NULL COMMENT '货物类型',
  `package_type` varchar(20) DEFAULT NULL COMMENT '包装类型',
  `weight` decimal(10,3) NOT NULL COMMENT '重量(kg)',
  `volume` decimal(10,3) NOT NULL COMMENT '体积(m³)',
  `length` decimal(10,2) DEFAULT NULL COMMENT '长度(cm)',
  `width` decimal(10,2) DEFAULT NULL COMMENT '宽度(cm)',
  `height` decimal(10,2) DEFAULT NULL COMMENT '高度(cm)',
  `quantity` int(11) NOT NULL COMMENT '数量',
  `unit` varchar(20) DEFAULT 'PIECE' COMMENT '单位',
  `value` decimal(12,2) DEFAULT '0.00' COMMENT '货物价值',
  `insured_value` decimal(12,2) DEFAULT '0.00' COMMENT '保价金额',
  `insurance_rate` decimal(5,4) DEFAULT '0.0001' COMMENT '保险费率',
  `barcode` varchar(50) DEFAULT NULL COMMENT '条形码',
  `qr_code` varchar(100) DEFAULT NULL COMMENT '二维码',
  `description` text COMMENT '货物描述',
  `special_requirements` text COMMENT '特殊要求',
  `storage_conditions` varchar(20) DEFAULT 'NORMAL' COMMENT '存储条件',
  `transport_requirements` varchar(50) DEFAULT NULL COMMENT '运输要求',
  `danger_level` varchar(10) DEFAULT NULL COMMENT '危险品等级',
  `un_number` varchar(20) DEFAULT NULL COMMENT '危险品UN编号',
  `status` varchar(20) DEFAULT 'ENABLED' COMMENT '状态',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户ID',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  UNIQUE KEY `uk_barcode` (`barcode`),
  KEY `idx_category` (`category`),
  KEY `idx_customer_id` (`customer_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='货物信息表';

-- 2. 货物分类表
CREATE TABLE `pd_cargo_category` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `code` varchar(20) NOT NULL COMMENT '分类编码',
  `parent_id` bigint(20) DEFAULT '0' COMMENT '父分类ID',
  `level` int(11) DEFAULT '1' COMMENT '分类层级',
  `sort` int(11) DEFAULT '0' COMMENT '排序',
  `description` varchar(200) DEFAULT NULL COMMENT '分类描述',
  `is_dangerous` tinyint(1) DEFAULT '0' COMMENT '是否危险品',
  `transport_requirements` varchar(200) DEFAULT NULL COMMENT '运输要求',
  `storage_requirements` varchar(200) DEFAULT NULL COMMENT '存储要求',
  `status` varchar(20) DEFAULT 'ENABLED' COMMENT '状态',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_level` (`level`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='货物分类表';

-- 3. 货物标签表
CREATE TABLE `pd_cargo_label` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '标签ID',
  `cargo_id` bigint(20) NOT NULL COMMENT '货物ID',
  `label_type` varchar(20) NOT NULL COMMENT '标签类型：BARCODE-条形码，QRCODE-二维码，RFID-RFID标签',
  `label_code` varchar(100) NOT NULL COMMENT '标签编码',
  `label_content` text COMMENT '标签内容',
  `status` varchar(20) DEFAULT 'ENABLED' COMMENT '状态：ENABLED-启用，DISABLED-禁用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_label_code` (`label_code`),
  KEY `idx_cargo_id` (`cargo_id`),
  KEY `idx_label_type` (`label_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='货物标签表';

-- 插入示例数据

-- 货物分类数据
INSERT INTO `pd_cargo_category` (`id`, `name`, `code`, `parent_id`, `level`, `sort`, `description`, `is_dangerous`, `status`) VALUES
(1, '普通货物', 'NORMAL', 0, 1, 1, '一般普通货物', 0, 'ENABLED'),
(2, '危险品', 'DANGEROUS', 0, 1, 2, '危险品货物', 1, 'ENABLED'),
(3, '易碎品', 'FRAGILE', 0, 1, 3, '易碎易损货物', 0, 'ENABLED'),
(4, '生鲜货物', 'FRESH', 0, 1, 4, '生鲜食品类货物', 0, 'ENABLED'),
(5, '冷冻货物', 'FROZEN', 0, 1, 5, '冷冻食品类货物', 0, 'ENABLED');

-- 货物数据
INSERT INTO `pd_cargo` (`id`, `name`, `code`, `category`, `type`, `package_type`, `weight`, `volume`, `length`, `width`, `height`, `quantity`, `unit`, `value`, `insured_value`, `barcode`, `qr_code`, `description`, `storage_conditions`, `status`, `customer_id`) VALUES
(1, 'iPhone 15 Pro', 'CARGO20241201000001', 'NORMAL', 'PACKAGE', 'CARTON', 0.200, 0.0008, 15.0, 8.0, 1.0, 100, 'PIECE', 8999.00, 9000.00, '6901234567890', 'QR_CARGO20241201000001_ABC12345', '苹果iPhone 15 Pro手机', 'NORMAL', 'ENABLED', 1),
(2, '笔记本电脑', 'CARGO20241201000002', 'NORMAL', 'PACKAGE', 'CARTON', 2.500, 0.012, 35.0, 25.0, 5.0, 50, 'PIECE', 5999.00, 6000.00, '6901234567891', 'QR_CARGO20241201000002_DEF67890', '联想ThinkPad笔记本电脑', 'NORMAL', 'ENABLED', 1);

-- 货物标签数据
INSERT INTO `pd_cargo_label` (`cargo_id`, `label_type`, `label_code`, `label_content`, `status`) VALUES
(1, 'BARCODE', '6901234567890', 'iPhone 15 Pro - 100件', 'ENABLED'),
(1, 'QRCODE', 'QR_CARGO20241201000001_ABC12345', '{"cargoId":1,"name":"iPhone 15 Pro","code":"CARGO20241201000001"}', 'ENABLED'),
(2, 'BARCODE', '6901234567891', '笔记本电脑 - 50件', 'ENABLED'),
(2, 'QRCODE', 'QR_CARGO20241201000002_DEF67890', '{"cargoId":2,"name":"笔记本电脑","code":"CARGO20241201000002"}', 'ENABLED'),
(3, 'BARCODE', '6901234567892', '汽油 - 10桶', 'ENABLED'),
(3, 'QRCODE', 'QR_CARGO20241201000003_GHI13579', '{"cargoId":3,"name":"汽油","code":"CARGO20241201000003","dangerLevel":"3"}', 'ENABLED');
