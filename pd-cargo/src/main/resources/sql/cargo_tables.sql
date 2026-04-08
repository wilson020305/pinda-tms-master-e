-- 货物主数据表结构
-- 创建货物分类表
CREATE TABLE IF NOT EXISTS `cargo_category` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `code` varchar(50) NOT NULL COMMENT '分类编码',
  `name` varchar(100) NOT NULL COMMENT '分类名称',
  `description` varchar(500) DEFAULT NULL COMMENT '分类描述',
  `parent_id` bigint(20) DEFAULT NULL COMMENT '父级分类ID',
  `level` int(11) DEFAULT 1 COMMENT '分类层级',
  `sort_order` int(11) DEFAULT 0 COMMENT '排序号',
  `is_dangerous` tinyint(1) DEFAULT 0 COMMENT '是否危险品',
  `danger_level` varchar(20) DEFAULT NULL COMMENT '危险等级',
  `status` varchar(20) DEFAULT 'ACTIVE' COMMENT '状态',
  `icon` varchar(50) DEFAULT 'el-icon-folder' COMMENT '分类图标',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='货物分类表';

-- 创建货物表
CREATE TABLE IF NOT EXISTS `cargo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '货物ID',
  `code` varchar(50) NOT NULL COMMENT '货物编码',
  `name` varchar(100) NOT NULL COMMENT '货物名称',
  `category` varchar(100) DEFAULT NULL COMMENT '货物分类',
  `type` varchar(50) DEFAULT NULL COMMENT '货物类型',
  `package_type` varchar(50) DEFAULT NULL COMMENT '包装类型',
  `weight` decimal(10,3) DEFAULT NULL COMMENT '重量(kg)',
  `volume` decimal(10,4) DEFAULT NULL COMMENT '体积(m³)',
  `length` decimal(10,2) DEFAULT NULL COMMENT '长度(cm)',
  `width` decimal(10,2) DEFAULT NULL COMMENT '宽度(cm)',
  `height` decimal(10,2) DEFAULT NULL COMMENT '高度(cm)',
  `quantity` int(11) DEFAULT NULL COMMENT '数量',
  `unit` varchar(20) DEFAULT NULL COMMENT '单位',
  `value` decimal(12,2) DEFAULT NULL COMMENT '价值(元)',
  `insured_value` decimal(12,2) DEFAULT NULL COMMENT '保价金额(元)',
  `barcode` varchar(100) DEFAULT NULL COMMENT '条形码',
  `qr_code` varchar(100) DEFAULT NULL COMMENT '二维码',
  `description` text COMMENT '货物描述',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户ID',
  `status` varchar(20) DEFAULT 'ACTIVE' COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint(1) DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  KEY `idx_category` (`category`),
  KEY `idx_customer_id` (`customer_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='货物表';

-- 插入测试数据
INSERT INTO `cargo_category` (`code`, `name`, `description`, `parent_id`, `level`, `sort_order`, `is_dangerous`, `status`) VALUES
('CAT001', '电子产品', '各类电子产品', NULL, 1, 1, 0, 'ACTIVE'),
('CAT002', '服装鞋帽', '各类服装鞋帽', NULL, 1, 2, 0, 'ACTIVE'),
('CAT003', '食品饮料', '各类食品饮料', NULL, 1, 3, 0, 'ACTIVE'),
('CAT004', '危险品', '各类危险品', NULL, 1, 4, 1, 'ACTIVE'),
('CAT001001', '手机', '智能手机', 1, 2, 1, 0, 'ACTIVE'),
('CAT001002', '电脑', '笔记本电脑和台式机', 1, 2, 2, 0, 'ACTIVE'),
('CAT004001', '易燃品', '易燃液体和固体', 4, 2, 1, 1, 'ACTIVE'),
('CAT004002', '腐蚀品', '腐蚀性化学品', 4, 2, 2, 1, 'ACTIVE');

INSERT INTO `cargo` (`code`, `name`, `category`, `type`, `package_type`, `weight`, `volume`, `length`, `width`, `height`, `quantity`, `unit`, `value`, `insured_value`, `barcode`, `qr_code`, `description`, `status`) VALUES
('CARGO001', 'iPhone 15 Pro', '电子产品', '手机', 'CARTON', 0.200, 0.0008, 15.0, 8.0, 1.0, 100, 'PIECE', 8999.00, 9000.00, '6901234567890', 'QR_CARGO001', '苹果iPhone 15 Pro手机', 'ACTIVE'),
('CARGO002', '笔记本电脑', '电子产品', '电脑', 'CARTON', 2.500, 0.012, 35.0, 25.0, 5.0, 50, 'PIECE', 5999.00, 6000.00, '6901234567891', 'QR_CARGO002', '联想ThinkPad笔记本电脑', 'ACTIVE'),
('CARGO003', '运动鞋', '服装鞋帽', '鞋类', 'BOX', 0.800, 0.003, 30.0, 20.0, 12.0, 200, 'PAIR', 299.00, 300.00, '6901234567892', 'QR_CARGO003', '耐克运动鞋', 'ACTIVE'),
('CARGO004', '汽油', '危险品', '易燃品', 'DRUM', 180.000, 0.200, 60.0, 60.0, 60.0, 10, 'DRUM', 1500.00, 1500.00, '6901234567893', 'QR_CARGO004', '92号汽油', 'ACTIVE');
