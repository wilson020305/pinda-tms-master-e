/*
 Navicat Premium Data Transfer

 Source Server         : 111
 Source Server Type    : MySQL
 Source Server Version : 80037
 Source Host           : localhost:3306
 Source Schema         : pinda_tms

 Target Server Type    : MySQL
 Target Server Version : 80037
 File Encoding         : 65001

 Date: 27/08/2025 00:06:17
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cargo
-- ----------------------------
DROP TABLE IF EXISTS `cargo`;
CREATE TABLE `cargo`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '货物ID',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '货物编码',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '货物名称',
  `category` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '货物分类',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '货物类型',
  `package_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '包装类型',
  `weight` decimal(10, 3) NULL DEFAULT NULL COMMENT '重量(kg)',
  `volume` decimal(10, 4) NULL DEFAULT NULL COMMENT '体积(m³)',
  `length` decimal(10, 2) NULL DEFAULT NULL COMMENT '长度(cm)',
  `width` decimal(10, 2) NULL DEFAULT NULL COMMENT '宽度(cm)',
  `height` decimal(10, 2) NULL DEFAULT NULL COMMENT '高度(cm)',
  `quantity` int NULL DEFAULT NULL COMMENT '数量',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单位',
  `value` decimal(12, 2) NULL DEFAULT NULL COMMENT '价值(元)',
  `insured_value` decimal(12, 2) NULL DEFAULT NULL COMMENT '保价金额(元)',
  `insurance_rate` decimal(5, 4) NULL DEFAULT 0.0001 COMMENT '保险费率',
  `barcode` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '条形码',
  `qr_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '二维码',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '货物描述',
  `special_requirements` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '特殊要求',
  `storage_conditions` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'NORMAL' COMMENT '存储条件',
  `transport_requirements` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '运输要求',
  `danger_level` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '危险品等级',
  `un_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '危险品UN编号',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户ID',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'ACTIVE' COMMENT '状态',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_code`(`code`) USING BTREE,
  INDEX `idx_category`(`category`) USING BTREE,
  INDEX `idx_customer_id`(`customer_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '货物表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cargo
-- ----------------------------
INSERT INTO `cargo` VALUES (1, 'CARGO001', 'iPhone 15 Pro', '电子产品', '手机', 'CARTON', 0.200, 0.0001, 15.00, 8.00, 1.00, 100, 'PIECE', 8999.00, 9000.00, 0.0000, '6901234567890', 'QR_CARGO001', '苹果iPhone 15 Pro手机', NULL, 'NORMAL', NULL, NULL, NULL, NULL, NULL, 'INACTIVE', '2025-08-26 11:59:32', NULL, NULL, NULL, 0);
INSERT INTO `cargo` VALUES (2, 'CARGO002', '笔记本电脑', '电子产品', '电脑', 'CARTON', 2.500, 0.0120, 35.00, 25.00, 5.00, 50, 'PIECE', 5999.00, 6000.00, 0.0001, '6901234567891', 'QR_CARGO002', '联想ThinkPad笔记本电脑', NULL, 'NORMAL', NULL, NULL, NULL, NULL, NULL, 'ACTIVE', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo` VALUES (3, 'CARGO003', '运动鞋', '服装鞋帽', '鞋类', 'BOX', 0.800, 0.0030, 30.00, 20.00, 12.00, 200, 'PAIR', 299.00, 300.00, 0.0001, '6901234567892', 'QR_CARGO003', '耐克运动鞋', NULL, 'NORMAL', NULL, NULL, NULL, NULL, NULL, 'ACTIVE', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo` VALUES (6, 'C082227046', '1111', '家具家电', NULL, NULL, 1.000, 0.0000, 1.00, 1.00, 1.00, 1, '台', 0.00, 0.00, 0.0000, '8636623638805', 'QR_C082227046_86d44502', '111', '', '', '', NULL, NULL, NULL, NULL, 'ACTIVE', NULL, NULL, NULL, NULL, 0);
INSERT INTO `cargo` VALUES (7, 'C489224138', '111', '服装鞋帽', NULL, NULL, 0.000, 0.0000, 0.00, 0.00, 0.00, 1, '台', 0.00, 0.00, 0.0000, '3005438913851', 'QR_C489224138_374491d4', '111', '', '', '', NULL, NULL, NULL, NULL, 'ACTIVE', NULL, NULL, NULL, NULL, 0);

-- ----------------------------
-- Table structure for cargo_category
-- ----------------------------
DROP TABLE IF EXISTS `cargo_category`;
CREATE TABLE `cargo_category`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类编码',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类描述',
  `parent_id` bigint NULL DEFAULT NULL COMMENT '父级分类ID',
  `level` int NULL DEFAULT 1 COMMENT '分类层级',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序号',
  `is_dangerous` tinyint(1) NULL DEFAULT 0 COMMENT '是否危险品',
  `danger_level` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '危险等级',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'ACTIVE' COMMENT '状态',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'el-icon-folder' COMMENT '分类图标',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_code`(`code`) USING BTREE,
  INDEX `idx_parent_id`(`parent_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '货物分类表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cargo_category
-- ----------------------------
INSERT INTO `cargo_category` VALUES (1, 'CAT001', '电子产品', '各类电子产品', NULL, 1, 1, 0, NULL, 'ACTIVE', 'el-icon-folder', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (2, 'CAT002', '服装鞋帽', '各类服装鞋帽', NULL, 1, 2, 0, NULL, 'ACTIVE', 'el-icon-folder', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (3, 'CAT003', '食品饮料', '各类食品饮料', NULL, 1, 3, 0, NULL, 'ACTIVE', 'el-icon-folder', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (4, 'CAT004', '危险品', '各类危险品', NULL, 1, 4, 1, NULL, 'ACTIVE', 'el-icon-warning', '2025-08-26 11:59:32', '2025-08-26 21:37:44', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (5, 'CAT001001', '手机', '智能手机', 1, 2, 1, 0, NULL, 'ACTIVE', 'el-icon-folder', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (6, 'CAT001002', '电脑', '笔记本电脑和台式机', 1, 2, 2, 0, NULL, 'ACTIVE', 'el-icon-folder', '2025-08-26 11:59:32', '2025-08-26 11:59:32', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (7, 'CAT004001', '易燃品', '易燃液体和固体', 4, 2, 1, 1, NULL, 'ACTIVE', 'el-icon-warning', '2025-08-26 11:59:32', '2025-08-26 21:37:44', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (8, 'CAT004002', '腐蚀品', '腐蚀性化学品', 4, 2, 2, 1, NULL, 'ACTIVE', 'el-icon-warning', '2025-08-26 11:59:32', '2025-08-26 21:37:44', NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (9, '22222', '2222', '', NULL, 1, 0, 0, NULL, 'ACTIVE', 'el-icon-folder', NULL, NULL, NULL, NULL, 1);
INSERT INTO `cargo_category` VALUES (10, 'CAT51613149', '111', '', 4, 1, 0, 0, NULL, 'ACTIVE', 'el-icon-folder', NULL, NULL, NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (11, 'CAT59041475', '111', '', 3, 1, 0, 0, NULL, 'ACTIVE', 'el-icon-folder', NULL, NULL, NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (12, 'CAT61234778', '1231231', '', 1, 1, 1, 0, NULL, 'ACTIVE', 'el-icon-folder', NULL, NULL, NULL, NULL, 0);
INSERT INTO `cargo_category` VALUES (13, 'CAT62862769', '1131231', '', NULL, 1, 0, 0, NULL, 'ACTIVE', 'el-icon-folder', NULL, NULL, NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_agency
-- ----------------------------
DROP TABLE IF EXISTS `pd_agency`;
CREATE TABLE `pd_agency`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '鏈烘瀯ID',
  `agency_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '鏈烘瀯鍚嶇О',
  `agency_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '鏈烘瀯缂栫爜',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '鐖舵満鏋処D',
  `agency_type` int NULL DEFAULT 1 COMMENT '鏈烘瀯绫诲瀷锛?-鎬婚儴锛?-鍒嗗叕鍙革紝3-钀ヤ笟閮',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐪佷唤',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍩庡競',
  `county` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍖哄幙',
  `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璇︾粏鍦板潃',
  `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴浜',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴鐢佃瘽',
  `status` int NULL DEFAULT 1 COMMENT '鐘舵?锛?-鍚?敤锛?-绂佺敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `agency_code`(`agency_code`) USING BTREE,
  INDEX `idx_parent_id`(`parent_id`) USING BTREE,
  INDEX `idx_agency_code`(`agency_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '鏈烘瀯琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_agency
-- ----------------------------
INSERT INTO `pd_agency` VALUES (1, '北京总部', 'BJ001', 0, 1, '北京', '北京', '东城', '北京市东城区建国门内大街1号', '张总', '010-12345678', 1, '2025-08-19 09:59:41', '2025-08-19 09:59:41', 0);
INSERT INTO `pd_agency` VALUES (2, '上海分公司', 'SH001', 1, 2, '上海', '上海', '黄浦', '上海市黄浦区南京东路100号', '李经理', '021-87654321', 1, '2025-08-19 09:59:57', '2025-08-19 09:59:57', 0);
INSERT INTO `pd_agency` VALUES (3, '广州网点', 'GZ001', 2, 3, '广东', '广州', '荔湾', '广州市荔湾区中山八路200号', '王主管', '020-11111111', 1, '2025-08-19 09:59:57', '2025-08-19 09:59:57', 0);

-- ----------------------------
-- Table structure for pd_agreement_template
-- ----------------------------
DROP TABLE IF EXISTS `pd_agreement_template`;
CREATE TABLE `pd_agreement_template`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '模板ID',
  `template_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '模板名称',
  `template_type` enum('SERVICE','TRANSPORT','SUPPLY') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '模板类型',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '模板内容',
  `version` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1.0' COMMENT '版本号',
  `status` enum('ACTIVE','INACTIVE') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'ACTIVE' COMMENT '状态',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_id` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_template_type`(`template_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '协议模板表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_agreement_template
-- ----------------------------
INSERT INTO `pd_agreement_template` VALUES (1, '标准运输服务协议模板', 'TRANSPORT', '本协议为标准运输服务协议，规定了运输服务的基本条款和条件...', '1.0', 'ACTIVE', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);
INSERT INTO `pd_agreement_template` VALUES (2, '客户服务协议模板', 'SERVICE', '本协议为客户服务协议，规定了服务提供的基本条款和条件...', '1.0', 'ACTIVE', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);
INSERT INTO `pd_agreement_template` VALUES (3, '供应商合作协议模板', 'SUPPLY', '本协议为供应商合作协议，规定了供应合作的基本条款和条件...', '1.0', 'ACTIVE', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);

-- ----------------------------
-- Table structure for pd_algorithm_config
-- ----------------------------
DROP TABLE IF EXISTS `pd_algorithm_config`;
CREATE TABLE `pd_algorithm_config`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'Config ID',
  `algorithm_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Algorithm Name',
  `algorithm_type` enum('PATH_OPTIMIZATION','VRP_SOLVER','MULTI_OBJECTIVE','REAL_TIME') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Algorithm Type',
  `version` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Algorithm Version',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Algorithm Description',
  `parameters` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Algorithm Parameters JSON',
  `performance_metrics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Performance Metrics JSON',
  `applicable_scenarios` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Applicable Scenarios JSON',
  `is_active` tinyint NULL DEFAULT 1 COMMENT 'Is Active',
  `priority_order` int NULL DEFAULT 0 COMMENT 'Priority Order',
  `max_order_count` int NULL DEFAULT NULL COMMENT 'Max Order Count',
  `max_vehicle_count` int NULL DEFAULT NULL COMMENT 'Max Vehicle Count',
  `max_execution_time` int NULL DEFAULT NULL COMMENT 'Max Execution Time Seconds',
  `success_rate` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Success Rate Percent',
  `average_optimization_score` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Average Optimization Score',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
  `create_user_id` bigint NULL DEFAULT NULL COMMENT 'Create User ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_algorithm_name`(`algorithm_name`) USING BTREE,
  INDEX `idx_algorithm_type`(`algorithm_type`) USING BTREE,
  INDEX `idx_is_active`(`is_active`) USING BTREE,
  INDEX `idx_priority_order`(`priority_order`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Algorithm Config Table' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_algorithm_config
-- ----------------------------
INSERT INTO `pd_algorithm_config` VALUES (1, 'Enhanced A*', 'PATH_OPTIMIZATION', '1.0', 'Enhanced A* path planning algorithm', '{\"heuristic_weight\": 1.2, \"traffic_factor\": 0.8, \"fuel_cost_weight\": 0.3}', NULL, NULL, 1, 1, 1000, 50, 30, NULL, NULL, '2025-08-23 03:34:35', '2025-08-23 03:34:35', NULL);
INSERT INTO `pd_algorithm_config` VALUES (2, 'Genetic VRP', 'VRP_SOLVER', '2.1', 'Genetic algorithm for vehicle routing problem', '{\"population_size\": 100, \"mutation_rate\": 0.1, \"crossover_rate\": 0.8, \"max_generations\": 1000}', NULL, NULL, 1, 2, 500, 20, 300, NULL, NULL, '2025-08-23 03:34:35', '2025-08-23 03:34:35', NULL);
INSERT INTO `pd_algorithm_config` VALUES (3, 'Ant Colony VRP', 'VRP_SOLVER', '1.5', 'Ant colony optimization for vehicle routing', '{\"ant_count\": 50, \"alpha\": 1.0, \"beta\": 2.0, \"rho\": 0.1, \"max_iterations\": 500}', NULL, NULL, 1, 3, 1000, 100, 600, NULL, NULL, '2025-08-23 03:34:35', '2025-08-23 03:34:35', NULL);

-- ----------------------------
-- Table structure for pd_courier
-- ----------------------------
DROP TABLE IF EXISTS `pd_courier`;
CREATE TABLE `pd_courier`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '蹇??鍛業D',
  `user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍏宠仈鐢ㄦ埛ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '蹇??鍛樺?鍚',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '鎵嬫満鍙风爜',
  `agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎵?睘鏈烘瀯ID',
  `status` int NULL DEFAULT 1 COMMENT '鐘舵?锛?-姝ｅ父锛?-鍋滅敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_phone`(`phone`) USING BTREE,
  INDEX `idx_agency_id`(`agency_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '蹇??鍛樹俊鎭?〃' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_courier
-- ----------------------------
INSERT INTO `pd_courier` VALUES ('courier_001', 'user_courier_001', '小张', '13900001001', '1', 1, '2025-08-19 10:00:32', '2025-08-19 10:00:32', 0);
INSERT INTO `pd_courier` VALUES ('courier_002', 'user_courier_002', '小李', '13900001002', '2', 1, '2025-08-19 10:00:32', '2025-08-19 10:00:32', 0);
INSERT INTO `pd_courier` VALUES ('courier_003', 'user_courier_003', '小王', '13900001003', '3', 1, '2025-08-19 10:00:32', '2025-08-19 10:00:32', 0);

-- ----------------------------
-- Table structure for pd_customer
-- ----------------------------
DROP TABLE IF EXISTS `pd_customer`;
CREATE TABLE `pd_customer`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '涓婚敭ID',
  `customer_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀹㈡埛缂栫爜',
  `customer_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀹㈡埛鍚嶇О',
  `customer_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'enterprise' COMMENT '瀹㈡埛绫诲瀷锛歟nterprise-浼佷笟锛宨ndividual-涓?汉锛寁ip-VIP',
  `business_license` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '钀ヤ笟鎵х収鍙',
  `tax_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绋庡姟鐧昏?鍙',
  `legal_person` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '娉曚汉浠ｈ〃',
  `contact_person` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴浜',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴鐢佃瘽',
  `contact_email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴閭??',
  `contact_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴鍦板潃',
  `credit_limit` decimal(15, 2) NULL DEFAULT 0.00 COMMENT '淇＄敤棰濆害',
  `payment_terms` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '浠樻?鏉′欢',
  `customer_level` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'normal' COMMENT '瀹㈡埛绛夌骇锛歯ormal-鏅??锛宻ilver-閾剁墝锛実old-閲戠墝锛宒iamond-閽荤煶',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'active' COMMENT '鐘舵?锛歛ctive-婵?椿锛宨nactive-鍋滅敤锛宻uspended-鏆傚仠',
  `source` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '瀹㈡埛鏉ユ簮',
  `industry` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎵?睘琛屼笟',
  `annual_revenue` decimal(15, 2) NULL DEFAULT NULL COMMENT '骞磋惀涓氶?',
  `employee_count` int NULL DEFAULT NULL COMMENT '鍛樺伐鏁伴噺',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '澶囨敞',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` tinyint(1) NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_customer_code`(`customer_code`) USING BTREE,
  INDEX `idx_customer_name`(`customer_name`) USING BTREE,
  INDEX `idx_customer_type`(`customer_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '瀹㈡埛淇℃伅琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_customer
-- ----------------------------
INSERT INTO `pd_customer` VALUES (1, 'CUS001', 'SF Express Co Ltd', 'enterprise', NULL, NULL, NULL, 'Zhang Manager', '13800138001', 'zhang@sf-express.com', 'Shenzhen Futian District Yitian Road 6009', 0.00, NULL, 'gold', 'active', NULL, 'Logistics', NULL, NULL, 'Important Partner', NULL, '2025-08-20 21:39:50', NULL, '2025-08-20 21:39:50', 0);
INSERT INTO `pd_customer` VALUES (2, 'CUS002', 'JD Logistics Group', 'enterprise', NULL, NULL, NULL, 'Li Director', '13800138002', 'li@jdl.com', 'Beijing Daxing District JD Headquarters', 0.00, NULL, 'diamond', 'active', NULL, 'E-commerce Logistics', NULL, NULL, 'VIP Customer', NULL, '2025-08-20 21:39:50', NULL, '2025-08-20 21:39:50', 0);
INSERT INTO `pd_customer` VALUES (3, 'CUS003', 'ZTO Express Co Ltd', 'enterprise', NULL, NULL, NULL, 'Wang Manager', '13800138003', 'wang@zto.com', 'Shanghai Qingpu District Huaxin Town', 0.00, NULL, 'silver', 'active', NULL, 'Express Service', NULL, NULL, 'Long-term Partner', NULL, '2025-08-20 21:39:50', NULL, '2025-08-20 21:39:50', 0);
INSERT INTO `pd_customer` VALUES (4, 'CUS004', 'STO Express Co Ltd', 'enterprise', NULL, NULL, NULL, 'Zhao Manager', '13800138004', 'zhao@sto.com.cn', 'Shanghai Fengxian District Shenlong Park', 0.00, NULL, 'normal', 'active', NULL, 'Express Service', NULL, NULL, 'Regular Customer', NULL, '2025-08-20 21:39:50', NULL, '2025-08-20 21:39:50', 0);
INSERT INTO `pd_customer` VALUES (5, 'CUS005', 'YTO Express Co Ltd', 'enterprise', NULL, NULL, NULL, 'Qian Manager', '13800138005', 'qian@yto.net.cn', 'Shanghai Qingpu District Huaxin Town', 0.00, NULL, 'gold', 'active', NULL, 'Express Service', NULL, NULL, 'Key Customer', NULL, '2025-08-20 21:39:50', NULL, '2025-08-20 21:39:50', 0);

-- ----------------------------
-- Table structure for pd_device
-- ----------------------------
DROP TABLE IF EXISTS `pd_device`;
CREATE TABLE `pd_device`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `device_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备编号',
  `device_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备名称',
  `device_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '设备类型：GPS-定位设备，TEMPERATURE-温控设备，WEIGHING-称重设备',
  `model` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备型号',
  `brand` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备品牌',
  `serial_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备序列号',
  `install_location` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '安装位置',
  `install_date` date NULL DEFAULT NULL COMMENT '安装日期',
  `warranty_months` int NULL DEFAULT NULL COMMENT '保修期(月)',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'NORMAL' COMMENT '设备状态：NORMAL-正常，FAULT-故障，MAINTENANCE-维护中，RETIRED-报废',
  `vehicle_id` bigint NULL DEFAULT NULL COMMENT '所属车辆ID',
  `last_maintenance_date` date NULL DEFAULT NULL COMMENT '最后维护日期',
  `next_maintenance_date` date NULL DEFAULT NULL COMMENT '下次维护日期',
  `parameters` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '设备参数(JSON格式)',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_device_code`(`device_code`) USING BTREE,
  INDEX `idx_device_type`(`device_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_vehicle_id`(`vehicle_id`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  CONSTRAINT `fk_device_vehicle` FOREIGN KEY (`vehicle_id`) REFERENCES `pd_vehicle` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '设备管理表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_device
-- ----------------------------

-- ----------------------------
-- Table structure for pd_dispatch_task
-- ----------------------------
DROP TABLE IF EXISTS `pd_dispatch_task`;
CREATE TABLE `pd_dispatch_task`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'Task ID',
  `task_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Task Code',
  `task_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Task Name',
  `task_type` enum('DAILY','EMERGENCY','RESCHEDULING') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Task Type',
  `priority_level` enum('LOW','MEDIUM','HIGH','URGENT') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'MEDIUM' COMMENT 'Priority Level',
  `order_count` int NOT NULL DEFAULT 0 COMMENT 'Order Count',
  `vehicle_count` int NOT NULL DEFAULT 0 COMMENT 'Vehicle Count',
  `driver_count` int NOT NULL DEFAULT 0 COMMENT 'Driver Count',
  `status` enum('PENDING','PROCESSING','COMPLETED','FAILED','CANCELLED') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PENDING' COMMENT 'Status',
  `algorithm_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Algorithm Type',
  `optimization_objectives` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Optimization Objectives JSON',
  `constraints_config` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Constraints Config JSON',
  `start_time` datetime NULL DEFAULT NULL COMMENT 'Start Time',
  `end_time` datetime NULL DEFAULT NULL COMMENT 'End Time',
  `execution_duration` int NULL DEFAULT NULL COMMENT 'Execution Duration Seconds',
  `total_distance` decimal(10, 2) NULL DEFAULT NULL COMMENT 'Total Distance KM',
  `total_cost` decimal(12, 2) NULL DEFAULT NULL COMMENT 'Total Cost',
  `optimization_score` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Optimization Score',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
  `create_user_id` bigint NULL DEFAULT NULL COMMENT 'Create User ID',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `task_code`(`task_code`) USING BTREE,
  INDEX `idx_task_code`(`task_code`) USING BTREE,
  INDEX `idx_task_type`(`task_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_priority`(`priority_level`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Dispatch Task Table' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_dispatch_task
-- ----------------------------
INSERT INTO `pd_dispatch_task` VALUES (1, 'TASK20250114001', 'Beijing Daily Delivery Dispatch', 'DAILY', 'MEDIUM', 150, 12, 12, 'COMPLETED', 'Genetic VRP', NULL, NULL, '2025-01-14 06:00:00', '2025-01-14 06:08:30', 510, 1250.50, 8750.00, 92.50, '2025-08-23 03:34:35', '2025-08-23 03:34:35', 1);
INSERT INTO `pd_dispatch_task` VALUES (2, 'TASK20250114002', 'Emergency Medical Supply Delivery', 'EMERGENCY', 'URGENT', 25, 5, 5, 'COMPLETED', 'Enhanced A*', NULL, NULL, '2025-01-14 14:30:00', '2025-01-14 14:35:15', 315, 180.20, 1200.00, 88.00, '2025-08-23 03:34:35', '2025-08-23 03:34:35', 1);

-- ----------------------------
-- Table structure for pd_driver
-- ----------------------------
DROP TABLE IF EXISTS `pd_driver`;
CREATE TABLE `pd_driver`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '司机姓名',
  `id_number` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '身份证号',
  `driver_license_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '驾驶证号',
  `driver_license_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '驾驶证类型：A1、A2、B1、B2、C1等',
  `driver_license_issue_date` date NULL DEFAULT NULL COMMENT '驾驶证发证日期',
  `driver_license_expiry_date` date NULL DEFAULT NULL COMMENT '驾驶证到期日期',
  `qualification_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '从业资格证号',
  `qualification_expiry_date` date NULL DEFAULT NULL COMMENT '从业资格证到期日期',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '手机号码',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `gender` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '性别：MALE-男，FEMALE-女',
  `birth_date` date NULL DEFAULT NULL COMMENT '出生日期',
  `nationality` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'Chinese' COMMENT '国籍',
  `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '家庭住址',
  `emergency_contact` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '紧急联系人',
  `emergency_phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '紧急联系人电话',
  `emergency_relationship` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '紧急联系人关系',
  `hire_date` date NULL DEFAULT NULL COMMENT '入职日期',
  `contract_start_date` date NULL DEFAULT NULL COMMENT '合同开始日期',
  `contract_end_date` date NULL DEFAULT NULL COMMENT '合同结束日期',
  `salary` decimal(10, 2) NULL DEFAULT NULL COMMENT '基本工资(元)',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'ACTIVE' COMMENT '司机状态：ACTIVE-在职，INACTIVE-离职，SUSPENDED-停职',
  `fleet_id` bigint NULL DEFAULT NULL COMMENT '所属车队ID',
  `current_vehicle_id` bigint NULL DEFAULT NULL COMMENT '当前车辆ID',
  `driving_experience` int NULL DEFAULT NULL COMMENT '驾驶经验(年)',
  `safety_score` decimal(5, 2) NULL DEFAULT 100.00 COMMENT '安全评分',
  `service_score` decimal(5, 2) NULL DEFAULT 100.00 COMMENT '服务评分',
  `total_mileage` int NULL DEFAULT 0 COMMENT '总驾驶里程(公里)',
  `accident_count` int NULL DEFAULT 0 COMMENT '事故次数',
  `violation_count` int NULL DEFAULT 0 COMMENT '违章次数',
  `last_medical_exam_date` date NULL DEFAULT NULL COMMENT '最后体检日期',
  `next_medical_exam_date` date NULL DEFAULT NULL COMMENT '下次体检日期',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_id_number`(`id_number`) USING BTREE,
  UNIQUE INDEX `uk_driver_license_number`(`driver_license_number`) USING BTREE,
  UNIQUE INDEX `uk_phone`(`phone`) USING BTREE,
  INDEX `idx_name`(`name`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_fleet_id`(`fleet_id`) USING BTREE,
  INDEX `idx_current_vehicle_id`(`current_vehicle_id`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  INDEX `idx_license_expiry`(`driver_license_expiry_date`) USING BTREE,
  INDEX `idx_qualification_expiry`(`qualification_expiry_date`) USING BTREE,
  INDEX `idx_driver_license`(`driver_license_type`, `driver_license_expiry_date`) USING BTREE,
  INDEX `idx_driver_qualification`(`qualification_number`, `qualification_expiry_date`) USING BTREE,
  INDEX `idx_driver_score`(`safety_score`, `service_score`) USING BTREE,
  CONSTRAINT `fk_driver_fleet` FOREIGN KEY (`fleet_id`) REFERENCES `pd_fleet` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `fk_driver_vehicle` FOREIGN KEY (`current_vehicle_id`) REFERENCES `pd_vehicle` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '司机档案表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_driver
-- ----------------------------
INSERT INTO `pd_driver` VALUES (1, '赵六', '110101199001011234', 'A123456789012345678', 'A2', NULL, NULL, NULL, NULL, '13900139001', NULL, 'MALE', NULL, 'Chinese', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'ACTIVE', 1, NULL, 10, 100.00, 100.00, 0, 0, 0, NULL, NULL, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);
INSERT INTO `pd_driver` VALUES (2, '钱七', '310101199002021234', 'B123456789012345678', 'A2', NULL, NULL, NULL, NULL, '13900139002', NULL, 'MALE', NULL, 'Chinese', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'ACTIVE', 2, NULL, 8, 100.00, 100.00, 0, 0, 0, NULL, NULL, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);
INSERT INTO `pd_driver` VALUES (3, '孙八', '440101199003031234', 'C123456789012345678', 'A2', NULL, NULL, NULL, NULL, '13900139003', NULL, 'MALE', NULL, 'Chinese', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'ACTIVE', 3, NULL, 12, 100.00, 100.00, 0, 0, 0, NULL, NULL, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_driver_dispatch_status
-- ----------------------------
DROP TABLE IF EXISTS `pd_driver_dispatch_status`;
CREATE TABLE `pd_driver_dispatch_status`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'Status Record ID',
  `driver_id` bigint NOT NULL COMMENT 'Driver ID',
  `task_id` bigint NULL DEFAULT NULL COMMENT 'Current Task ID',
  `status` enum('AVAILABLE','ASSIGNED','DRIVING','RESTING','OFF_DUTY','ON_LEAVE') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Dispatch Status',
  `current_location_id` bigint NULL DEFAULT NULL COMMENT 'Current Location ID',
  `current_coordinates` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Current Coordinates',
  `driving_license_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Driving License Type',
  `experience_years` int NULL DEFAULT NULL COMMENT 'Experience Years',
  `skill_level` enum('JUNIOR','INTERMEDIATE','SENIOR','EXPERT') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Skill Level',
  `specializations` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Specializations JSON',
  `working_hours_today` int NULL DEFAULT NULL COMMENT 'Working Hours Today Minutes',
  `max_working_hours` int NULL DEFAULT NULL COMMENT 'Max Working Hours Minutes',
  `rest_hours_required` int NULL DEFAULT NULL COMMENT 'Rest Hours Required Minutes',
  `performance_score` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Performance Score',
  `safety_score` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Safety Score',
  `customer_rating` decimal(3, 1) NULL DEFAULT NULL COMMENT 'Customer Rating',
  `preferred_regions` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Preferred Regions JSON',
  `availability_start_time` datetime NULL DEFAULT NULL COMMENT 'Availability Start Time',
  `availability_end_time` datetime NULL DEFAULT NULL COMMENT 'Availability End Time',
  `restrictions` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Restrictions JSON',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_driver_id`(`driver_id`) USING BTREE,
  INDEX `idx_task_id`(`task_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_skill_level`(`skill_level`) USING BTREE,
  INDEX `idx_update_time`(`update_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Driver Dispatch Status Table' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_driver_dispatch_status
-- ----------------------------
INSERT INTO `pd_driver_dispatch_status` VALUES (1, 1, 1, 'DRIVING', NULL, '39.9042,116.4074', 'B2', 8, 'SENIOR', NULL, 480, 600, NULL, 94.20, 98.50, 4.8, NULL, '2025-01-14 06:00:00', '2025-01-14 18:00:00', NULL, '2025-08-23 03:34:35');
INSERT INTO `pd_driver_dispatch_status` VALUES (2, 2, 1, 'DRIVING', NULL, '39.9142,116.4174', 'B1', 5, 'INTERMEDIATE', NULL, 360, 600, NULL, 87.80, 95.20, 4.5, NULL, '2025-01-14 06:00:00', '2025-01-14 18:00:00', NULL, '2025-08-23 03:34:35');
INSERT INTO `pd_driver_dispatch_status` VALUES (3, 3, 2, 'DRIVING', NULL, '39.8942,116.3974', 'A2', 12, 'EXPERT', NULL, 420, 600, NULL, 96.70, 99.10, 4.9, NULL, '2025-01-14 06:00:00', '2025-01-14 18:00:00', NULL, '2025-08-23 03:34:35');

-- ----------------------------
-- Table structure for pd_driver_job
-- ----------------------------
DROP TABLE IF EXISTS `pd_driver_job`;
CREATE TABLE `pd_driver_job`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '浣滀笟鍗旾D',
  `start_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璧峰?鏈烘瀯ID',
  `end_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐩?殑鏈烘瀯ID',
  `status` int NULL DEFAULT 1 COMMENT '浣滀笟鐘舵?锛?-寰呮墽琛岋紝2-杩涜?涓?紝3-鏀规淳锛?-宸插畬鎴愶紝5-宸蹭綔搴',
  `driver_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙告満ID',
  `task_transport_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '杩愯緭浠诲姟ID',
  `start_handover` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎻愯揣瀵规帴浜',
  `finish_handover` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '浜や粯瀵规帴浜',
  `plan_departure_time` datetime NULL DEFAULT NULL COMMENT '璁″垝鍙戣溅鏃堕棿',
  `actual_departure_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯鍙戣溅鏃堕棿',
  `plan_arrival_time` datetime NULL DEFAULT NULL COMMENT '璁″垝鍒拌揪鏃堕棿',
  `actual_arrival_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯鍒拌揪鏃堕棿',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_driver_id`(`driver_id`) USING BTREE,
  INDEX `idx_task_transport_id`(`task_transport_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '鍙告満浣滀笟鍗曡〃' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_driver_job
-- ----------------------------
INSERT INTO `pd_driver_job` VALUES ('driver_job_001', '1', '2', 1, 'driver_001', 'task_transport_001', '张对接', '李对接', '2025-08-19 08:00:00', NULL, '2025-08-19 20:00:00', NULL, '2025-08-19 10:01:59', '2025-08-19 10:01:59', NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_fleet
-- ----------------------------
DROP TABLE IF EXISTS `pd_fleet`;
CREATE TABLE `pd_fleet`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fleet_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '车队名称',
  `fleet_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '车队编码',
  `fleet_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'OWN' COMMENT '车队类型：OWN-自有车队，CONTRACT-合同车队',
  `manager_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人姓名',
  `manager_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人电话',
  `manager_email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人邮箱',
  `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '车队地址',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '省份',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '城市',
  `district` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '区县',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'ACTIVE' COMMENT '车队状态：ACTIVE-正常，INACTIVE-停用',
  `vehicle_count` int NULL DEFAULT 0 COMMENT '车辆数量',
  `driver_count` int NULL DEFAULT 0 COMMENT '司机数量',
  `business_license` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '营业执照号',
  `tax_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '税务登记号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_fleet_code`(`fleet_code`) USING BTREE,
  INDEX `idx_fleet_name`(`fleet_name`) USING BTREE,
  INDEX `idx_fleet_type`(`fleet_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  INDEX `idx_fleet_manager`(`manager_name`, `manager_phone`) USING BTREE,
  INDEX `idx_fleet_location`(`province`, `city`, `district`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '车队管理表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_fleet
-- ----------------------------
INSERT INTO `pd_fleet` VALUES (1, '北京总部车队', 'BJ001', 'OWN', '张三', '13800138001', NULL, '北京市朝阳区建国路88号', NULL, NULL, NULL, 'ACTIVE', 0, 0, NULL, NULL, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);
INSERT INTO `pd_fleet` VALUES (2, '上海分公司车队', 'SH001', 'OWN', '李四', '13800138002', NULL, '上海市浦东新区陆家嘴环路1000号', NULL, NULL, NULL, 'ACTIVE', 0, 0, NULL, NULL, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);
INSERT INTO `pd_fleet` VALUES (3, '广州合作车队', 'GZ001', 'CONTRACT', '王五', '13800138003', NULL, '广州市天河区珠江新城花城大道85号', NULL, NULL, NULL, 'ACTIVE', 0, 0, NULL, NULL, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_goods_type
-- ----------------------------
DROP TABLE IF EXISTS `pd_goods_type`;
CREATE TABLE `pd_goods_type`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '货物类型ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '货物类型名称',
  `default_weight` decimal(10, 2) NULL DEFAULT NULL COMMENT '默认重量，单位：千克',
  `default_volume` decimal(10, 2) NULL DEFAULT NULL COMMENT '默认体积，单位：方',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '说明',
  `status` int NULL DEFAULT 1 COMMENT '状态：0-禁用，1-正常',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '货物类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_goods_type
-- ----------------------------
INSERT INTO `pd_goods_type` VALUES ('goods_001', '普通货物', 1.00, 0.00, '一般普通货物', 1);
INSERT INTO `pd_goods_type` VALUES ('goods_002', '易碎品', 0.50, 0.00, '易碎物品，需要小心搬运', 1);
INSERT INTO `pd_goods_type` VALUES ('goods_003', '重货', 50.00, 0.01, '重量较大的货物', 1);
INSERT INTO `pd_goods_type` VALUES ('goods_004', '轻泡货', 0.10, 0.10, '体积大重量轻的货物', 1);

-- ----------------------------
-- Table structure for pd_location
-- ----------------------------
DROP TABLE IF EXISTS `pd_location`;
CREATE TABLE `pd_location`  (
  `id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '涓婚敭ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '鍦扮偣鍚嶇О',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绫诲瀷',
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璇︾粏鍦板潃',
  `province` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐪佷唤',
  `city` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍩庡競',
  `district` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍖哄幙',
  `postal_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '閭?斂缂栫爜',
  `longitude` decimal(10, 7) NULL DEFAULT NULL COMMENT '缁忓害',
  `latitude` decimal(10, 7) NULL DEFAULT NULL COMMENT '绾?害',
  `contact_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴浜哄?鍚',
  `contact_phone` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鑱旂郴浜虹數璇',
  `business_hours_start` time NULL DEFAULT NULL COMMENT '钀ヤ笟寮??鏃堕棿',
  `business_hours_end` time NULL DEFAULT NULL COMMENT '钀ヤ笟缁撴潫鏃堕棿',
  `status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐘舵?',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '鎻忚堪',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `creator_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜篒D',
  `creator_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜哄?鍚',
  `updater_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜篒D',
  `updater_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜哄?鍚',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '鍒犻櫎鏍囪?',
  `tenant_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绉熸埛ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_location_type`(`type`, `deleted`) USING BTREE,
  INDEX `idx_location_coordinates`(`longitude`, `latitude`) USING BTREE,
  INDEX `idx_location_address`(`province`, `city`, `district`, `deleted`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '鍦扮偣琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_location
-- ----------------------------

-- ----------------------------
-- Table structure for pd_order
-- ----------------------------
DROP TABLE IF EXISTS `pd_order`;
CREATE TABLE `pd_order`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '璁㈠崟ID',
  `order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '璁㈠崟缂栧彿',
  `order_type` int NULL DEFAULT 1 COMMENT '璁㈠崟绫诲瀷锛?涓哄悓鍩庤?鍗曪紝2涓哄煄闄呰?鍗',
  `pickup_type` int NULL DEFAULT 1 COMMENT '鍙栦欢绫诲瀷锛?涓虹綉鐐硅嚜瀵勶紝2涓轰笂闂ㄥ彇浠',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '涓嬪崟鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `ship_time` datetime NULL DEFAULT NULL COMMENT '鍙戣揣鏃堕棿',
  `cancel_time` datetime NULL DEFAULT NULL COMMENT '鍙栨秷鏃堕棿',
  `member_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '瀹㈡埛ID',
  `receiver_province_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜虹渷浠絀D',
  `receiver_city_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜哄煄甯侷D',
  `receiver_county_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜哄尯鍘縄D',
  `receiver_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜鸿?缁嗗湴鍧',
  `receiver_address_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜哄湴鍧?D',
  `receiver_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜哄?鍚',
  `receiver_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏀朵欢浜虹數璇',
  `sender_province_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜虹渷浠絀D',
  `sender_city_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜哄煄甯侷D',
  `sender_county_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜哄尯鍘縄D',
  `sender_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜鸿?缁嗗湴鍧',
  `sender_address_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜哄湴鍧?D',
  `sender_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜哄?鍚',
  `sender_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙戜欢浜虹數璇',
  `current_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '褰撳墠鎵?湪鏈烘瀯ID',
  `payment_method` int NULL DEFAULT 1 COMMENT '浠樻?鏂瑰紡,1.棰勭粨2鍒颁粯',
  `payment_status` int NULL DEFAULT 1 COMMENT '浠樻?鐘舵?,1.鏈?粯2宸蹭粯',
  `amount` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '閲戦?',
  `estimated_arrival_time` datetime NULL DEFAULT NULL COMMENT '棰勮?鍒拌揪鏃堕棿',
  `distance` decimal(10, 2) NULL DEFAULT NULL COMMENT '璺濈?',
  `status` int NULL DEFAULT 1 COMMENT '璁㈠崟鐘舵?锛?-寰呭?鐞嗭紝2-宸茬‘璁わ紝3-宸插彇浠讹紝4-杩愯緭涓?紝5-宸插埌杈撅紝6-娲鹃?涓?紝7-宸茬?鏀讹紝8-宸茶瘎浠凤紝9-宸插彇娑',
  `express_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '蹇??鍏?徃鍗曞彿',
  `weight` decimal(10, 2) NULL DEFAULT NULL COMMENT '璐х墿閲嶉噺(kg)',
  `volume` decimal(10, 2) NULL DEFAULT NULL COMMENT '璐х墿浣撶Н(m鲁)',
  `quantity` int NULL DEFAULT 1 COMMENT '璐х墿鏁伴噺',
  `cargo_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璐х墿绫诲瀷',
  `cargo_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璐х墿鎻忚堪',
  `special_requirements` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐗规畩瑕佹眰',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '澶囨敞',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜篒D',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜篒D',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_order_no`(`order_no`) USING BTREE,
  INDEX `idx_member_id`(`member_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  INDEX `idx_receiver_name`(`receiver_name`) USING BTREE,
  INDEX `idx_sender_name`(`sender_name`) USING BTREE,
  INDEX `idx_express_no`(`express_no`) USING BTREE,
  INDEX `idx_is_deleted`(`is_deleted`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '璁㈠崟琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_order
-- ----------------------------
INSERT INTO `pd_order` VALUES ('1319bb9fb8b74c47ad6bb5a4049ae274', 'ORD20250822013609365', 1, 1, '2025-08-22 01:36:10', '2025-08-22 01:36:10', NULL, NULL, 'U10001', '110000', '110100', '110101', '22222222222222', NULL, '3333', '13288505020', '110000', '110100', '110101', '222222222222', NULL, '3333', '13288505020', NULL, 1, 1, NULL, NULL, NULL, 1, NULL, 1.00, 0.20, 1, '普通货物', '22222222222222', NULL, '22222222222222', NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('186f9f06dfd24194ba51a99e880e1f55', 'ORD20250822014043051', 1, 1, '2025-08-22 01:40:43', '2025-08-22 01:40:43', NULL, NULL, 'U10001', '110000', '110100', '110101', '11111111111111', NULL, '问问', '13288505020', '110000', '110100', '110101', '11111111111111', NULL, '问问', '13288505020', NULL, 1, 1, NULL, NULL, NULL, 1, NULL, 1.00, 0.20, 1, '普通货物', '1111111111111', NULL, '1111111111111', NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('1958652893936635906', 'TMS20250822061014824', 2, 2, '2025-08-22 06:10:15', '2025-08-22 06:10:15', NULL, NULL, 'test_user_001', '310000', '310100', '310115', '上海市浦东新区陆家嘴金融中心', NULL, '李四', '13900139001', '110000', '110100', '110105', '北京市朝阳区建国路88号', NULL, '张三', '13800138001', NULL, 1, 1, 15.00, NULL, NULL, 1, NULL, 2.50, 0.80, 1, '普通货物', NULL, NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('1959126990235815937', 'TMS20250823133407288', 2, 2, '2025-08-23 13:34:08', '2025-08-23 13:34:08', NULL, NULL, 'test_user_001', '310000', '310100', '310115', '上海市浦东新区陆家嘴金融中心', NULL, '李四', '13900139001', '110000', '110100', '110105', '北京市朝阳区建国路88号', NULL, '张三', '13800138001', NULL, 1, 1, 15.00, NULL, NULL, 1, NULL, 2.50, 0.80, 1, '普通货物', NULL, NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('1959661764440424450', 'TMS20250825005908563', 2, 1, '2025-08-25 00:59:08', '2025-08-25 00:59:08', NULL, NULL, '1', NULL, NULL, NULL, '111', NULL, '111', '111', NULL, NULL, NULL, '111', NULL, '111', '111', NULL, 1, 1, 32.00, NULL, NULL, 1, NULL, 11.00, 11.00, 1, 'normal', '11', NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('1959663793808277506', 'TMS20250825010711451', 2, 1, '2025-08-25 01:07:12', '2025-08-25 01:07:12', NULL, NULL, '1', NULL, NULL, NULL, '111', NULL, '11', '111', NULL, NULL, NULL, '1111', NULL, '111', '1111', NULL, 1, 1, 32.00, NULL, NULL, 1, NULL, 11.00, 111.00, 111, 'normal', '11', NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('1959666540284686337', 'TMS20250825011806185', 2, 1, '2025-08-25 01:18:07', '2025-08-25 01:18:07', NULL, NULL, '1', NULL, NULL, NULL, '111', NULL, '111', '111', NULL, NULL, NULL, '11', NULL, '111', '111', NULL, 1, 1, 32.00, NULL, NULL, 1, NULL, 11.00, 11.00, 111, 'normal', '11', NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('1960252556945588226', 'TMS20250826160643357', 2, 1, '2025-08-26 16:06:44', '2025-08-26 16:06:44', NULL, NULL, '1', NULL, NULL, NULL, '1', NULL, '1', '1', NULL, NULL, NULL, '1', NULL, '1', '1', NULL, 1, 1, 14.00, NULL, NULL, 1, NULL, 2.00, 2.00, 2, 'normal', '1', NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('692e2f00a8b6467fa8f0ea139022f5f7', 'ORD20250826014012061', 1, 1, '2025-08-26 01:40:13', '2025-08-26 01:40:13', NULL, NULL, 'U10001', '110000', '110100', '110101', '222222222222222222', NULL, '2222', '13288505020', '110000', '110100', '110101', '222222222222222222222', NULL, '2222', '13288505020', NULL, 1, 1, NULL, NULL, NULL, 1, NULL, 111.00, 122.00, 2, '普通货物', '111、112222', NULL, '', NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('74775b2350d34f23b799ae723bc54363', 'ORD20250826010315764', 1, 1, '2025-08-26 01:03:16', '2025-08-26 01:03:16', NULL, NULL, 'U10001', '110000', '110100', '110101', '222222222222222222222222222', NULL, '222', '13288505020', '110000', '110100', '110101', '2222222222222222222222', NULL, '222', '13288505020', NULL, 1, 1, NULL, NULL, NULL, 1, NULL, 0.20, 0.00, 1, '易碎品', '2222', NULL, '22222222222222222', NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('e78ba70f57454a40be2af03879ef85bd', 'ORD20250822014529235', 1, 1, '2025-08-22 01:45:30', '2025-08-22 01:45:30', NULL, NULL, 'U10001', '110000', '110100', '110101', '1111111111111', NULL, '2222', '13288505020', '110000', '110100', '110101', '111111111111', NULL, '2222', '13288505020', NULL, 1, 1, NULL, NULL, NULL, 1, NULL, 1.00, 0.20, 1, '普通货物', '11111111111', NULL, '11111111111', NULL, NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010001', 'PD2025010001', 1, 1, '2025-08-24 23:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M001', NULL, NULL, NULL, '上海市浦东新区陆家嘴金融贸易区世纪大道88号金茂大厦38楼', NULL, '李四', '13800138002', NULL, NULL, NULL, '北京市朝阳区建国门外大街1号国贸大厦A座1201室', NULL, '张三', '13800138001', NULL, 1, 1, 120.00, NULL, NULL, 2, 'EX2025010001', 15.50, 0.08, 1, '电子产品', 'iPhone 15 Pro手机', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010002', 'PD2025010002', 1, 1, '2025-08-25 23:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M002', NULL, NULL, NULL, '浙江省杭州市西湖区文三路259号昌地火炬大厦1号楼17层', NULL, '赵六', '13800138004', NULL, NULL, NULL, '广东省深圳市南山区科技园南区深南大道10000号腾讯大厦', NULL, '王五', '13800138003', NULL, 2, 1, 85.00, NULL, NULL, 2, 'EX2025010002', 8.20, 0.12, 1, '服装箱包', '运动鞋一双', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010003', 'PD2025010003', 1, 1, '2025-08-26 20:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M003', NULL, NULL, NULL, '湖北省武汉市武昌区中南路99号保利文化广场A座2801室', NULL, '刘八', '13800138006', NULL, NULL, NULL, '江苏省南京市鼓楼区中山路321号现代大厦15楼', NULL, '陈七', '13800138005', NULL, 1, 1, 65.00, NULL, NULL, 1, 'EX2025010003', 12.80, 0.05, 1, '图书文具', '教育类图书一套', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010004', 'PD2025010004', 1, 1, '2025-08-26 18:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M004', NULL, NULL, NULL, '重庆市渝中区解放碑步行街88号重庆时代广场', NULL, '周十', '13800138008', NULL, NULL, NULL, '四川省成都市锦江区红星路三段1号IFS国际金融中心3号办公楼', NULL, '孙九', '13800138007', NULL, 2, 1, 95.00, NULL, NULL, 2, 'EX2025010004', 25.60, 0.15, 1, '食品饮料', '特产礼品盒', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010005', 'PD2025010005', 1, 1, '2025-08-26 15:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M005', NULL, NULL, NULL, '辽宁省大连市中山区人民路15号大连国际贸易大厦', NULL, '郑小红', '13800138010', NULL, NULL, NULL, '山东省青岛市市南区香港中路40号数码港旗舰大厦', NULL, '吴小明', '13800138009', NULL, 1, 1, 180.00, NULL, NULL, 2, 'EX2025010005', 45.30, 0.25, 1, '机械配件', '精密仪器配件', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010006', 'PD2025010006', 1, 1, '2025-08-26 11:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M006', NULL, NULL, NULL, '安徽省合肥市蜀山区长江西路478号松芝万象城', NULL, '冯小芳', '13800138012', NULL, NULL, NULL, '河南省郑州市金水区花园路144号信息大厦', NULL, '钱大海', '13800138011', NULL, 2, 1, 75.00, NULL, NULL, 1, 'EX2025010006', 6.80, 0.06, 1, '化妆品', '护肤品套装', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010007', 'PD2025010007', 1, 1, '2025-08-25 17:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M007', NULL, NULL, NULL, '甘肃省兰州市城关区南关十字张掖路1号保利大厦', NULL, '曹丽娟', '13800138014', NULL, NULL, NULL, '陕西省西安市雁塔区科技路195号世纪颐园', NULL, '高建国', '13800138013', NULL, 1, 1, 110.00, NULL, NULL, 2, 'EX2025010007', 18.90, 0.18, 1, '家居用品', '家用电器', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010008', 'PD2025010008', 1, 1, '2025-08-24 20:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M008', NULL, NULL, NULL, '江西省南昌市东湖区八一大道357号财富广场', NULL, '谢美玲', '13800138016', NULL, NULL, NULL, '福建省厦门市思明区湖滨南路76号百脑汇科技大厦', NULL, '林志强', '13800138015', NULL, 2, 1, 145.00, NULL, NULL, 2, 'EX2025010008', 32.40, 0.22, 1, '运动器材', '健身器材', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010009', 'PD2025010009', 1, 1, '2025-08-26 17:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M009', NULL, NULL, NULL, '广西壮族自治区南宁市青秀区民族大道136号华润大厦', NULL, '黄小燕', '13800138018', NULL, NULL, NULL, '湖南省长沙市芙蓉区五一大道766号中建大厦', NULL, '袁世凯', '13800138017', NULL, 1, 1, 200.00, NULL, NULL, 1, 'EX2025010009', 28.70, 0.10, 1, '医疗器械', '医疗设备配件', NULL, NULL, 'admin', NULL, 0);
INSERT INTO `pd_order` VALUES ('ORD2025010010', 'PD2025010010', 1, 1, '2025-08-26 19:46:11', '2025-08-26 23:46:11', NULL, NULL, 'M010', NULL, NULL, NULL, '贵州省贵阳市南明区中华南路109号华联大厦', NULL, '朱小丽', '13800138020', NULL, NULL, NULL, '云南省昆明市五华区人民中路33号巨龙大厦', NULL, '马云飞', '13800138019', NULL, 2, 1, 58.00, NULL, NULL, 2, 'EX2025010010', 9.50, 0.07, 1, '工艺礼品', '手工艺品', NULL, NULL, 'admin', NULL, 0);

-- ----------------------------
-- Table structure for pd_order_tracking
-- ----------------------------
DROP TABLE IF EXISTS `pd_order_tracking`;
CREATE TABLE `pd_order_tracking`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '璺熻釜ID',
  `order_id` bigint NOT NULL COMMENT '璁㈠崟ID',
  `tracking_status` int NOT NULL COMMENT '璺熻釜鐘舵?',
  `tracking_info` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璺熻釜淇℃伅',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎿嶄綔浜',
  `tracking_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '璺熻釜鏃堕棿',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_order_id`(`order_id`) USING BTREE,
  INDEX `idx_tracking_time`(`tracking_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '璁㈠崟璺熻釜琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_order_tracking
-- ----------------------------

-- ----------------------------
-- Table structure for pd_partner
-- ----------------------------
DROP TABLE IF EXISTS `pd_partner`;
CREATE TABLE `pd_partner`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '合作伙伴ID',
  `partner_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作伙伴编码',
  `partner_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作伙伴名称',
  `partner_type` enum('CUSTOMER','CARRIER','SUPPLIER') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作伙伴类型',
  `business_license` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '营业执照号',
  `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '联系人',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '联系电话',
  `contact_email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系邮箱',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '省份',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '城市',
  `district` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '区县',
  `address_detail` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '详细地址',
  `business_scope` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '经营范围',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述信息',
  `status` enum('PENDING','ACTIVE','SUSPENDED','BLACKLIST','CANCELLED') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PENDING' COMMENT '状态',
  `credit_level` enum('A','B','C','D') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'C' COMMENT '信用等级',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_id` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `update_user_id` bigint NULL DEFAULT NULL COMMENT '更新人ID',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `partner_code`(`partner_code`) USING BTREE,
  INDEX `idx_partner_code`(`partner_code`) USING BTREE,
  INDEX `idx_partner_type`(`partner_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_contact_phone`(`contact_phone`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作伙伴基础信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_partner
-- ----------------------------
INSERT INTO `pd_partner` VALUES (1, 'CUST001', '北京科技有限公司', 'CUSTOMER', '91110000123456789A', '张经理', '13800138001', 'zhang@bjtech.com', '北京市', '北京市', '朝阳区', '建国路88号科技大厦', '软件开发、技术服务', '专业的软件开发公司', 'ACTIVE', 'A', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1, NULL, 0);
INSERT INTO `pd_partner` VALUES (2, 'CUST002', '上海贸易有限公司', 'CUSTOMER', '91310000123456789B', '李总监', '13800138002', 'li@shtrade.com', '上海市', '上海市', '浦东新区', '陆家嘴金融中心', '进出口贸易', '大型贸易公司', 'ACTIVE', 'B', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1, NULL, 0);
INSERT INTO `pd_partner` VALUES (3, 'CARR001', '快运物流有限公司', 'CARRIER', '91440000123456789C', '王队长', '13800138003', 'wang@kuaiyun.com', '广东省', '深圳市', '南山区', '科技园南区', '货物运输、仓储服务', '专业物流运输公司', 'ACTIVE', 'A', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1, NULL, 0);
INSERT INTO `pd_partner` VALUES (4, 'CARR002', '城际运输有限公司', 'CARRIER', '91330000123456789D', '赵师傅', '13800138004', 'zhao@chengjiyun.com', '浙江省', '杭州市', '西湖区', '文三路168号', '城际货物运输', '城际运输专家', 'ACTIVE', 'B', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1, NULL, 0);
INSERT INTO `pd_partner` VALUES (5, 'SUPP001', '设备供应有限公司', 'SUPPLIER', '91510000123456789E', '刘采购', '13800138005', 'liu@equipment.com', '四川省', '成都市', '高新区', '天府大道1号', '运输设备供应', '专业设备供应商', 'ACTIVE', 'C', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1, NULL, 0);
INSERT INTO `pd_partner` VALUES (6, 'CAR00001', '杀杀杀', 'CARRIER', NULL, '沈伟森', '13288505020', '957456289@qq.com', NULL, NULL, NULL, '广东揭阳普宁御景城一期', NULL, NULL, 'PENDING', 'C', NULL, NULL, NULL, NULL, 0);
INSERT INTO `pd_partner` VALUES (7, 'CAR00002', '杀杀杀', 'CARRIER', NULL, '沈伟森', '13288505020', '957456289@qq.com', NULL, NULL, NULL, '广东揭阳普宁御景城一期', NULL, NULL, 'PENDING', 'C', NULL, NULL, NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_partner_agreement
-- ----------------------------
DROP TABLE IF EXISTS `pd_partner_agreement`;
CREATE TABLE `pd_partner_agreement`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '协议ID',
  `agreement_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '协议编码',
  `partner_id` bigint NOT NULL COMMENT '合作伙伴ID',
  `template_id` bigint NULL DEFAULT NULL COMMENT '协议模板ID',
  `agreement_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '协议名称',
  `agreement_type` enum('SERVICE','TRANSPORT','SUPPLY') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '协议类型',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '协议内容',
  `start_date` date NOT NULL COMMENT '开始日期',
  `end_date` date NOT NULL COMMENT '结束日期',
  `status` enum('DRAFT','PENDING_SIGN','SIGNED','EXPIRED','TERMINATED') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'DRAFT' COMMENT '协议状态',
  `sign_time` datetime NULL DEFAULT NULL COMMENT '签署时间',
  `partner_signer` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '合作伙伴签署人',
  `company_signer` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司签署人',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_id` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `agreement_code`(`agreement_code`) USING BTREE,
  INDEX `idx_partner_id`(`partner_id`) USING BTREE,
  INDEX `idx_agreement_code`(`agreement_code`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_end_date`(`end_date`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作协议表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_partner_agreement
-- ----------------------------
INSERT INTO `pd_partner_agreement` VALUES (1, 'AGR001', 1, 2, '北京科技服务协议', 'SERVICE', '双方就软件开发服务达成协议...', '2025-01-01', '2025-12-31', 'SIGNED', '2025-01-10 10:00:00', '张经理', '品达物流', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);
INSERT INTO `pd_partner_agreement` VALUES (2, 'AGR002', 3, 1, '快运物流运输协议', 'TRANSPORT', '双方就货物运输服务达成协议...', '2025-01-01', '2025-12-31', 'SIGNED', '2025-01-12 15:00:00', '王队长', '品达物流', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);
INSERT INTO `pd_partner_agreement` VALUES (3, 'AGR003', 4, 1, '城际运输服务协议', 'TRANSPORT', '双方就城际运输服务达成协议...', '2025-01-01', '2025-12-31', 'SIGNED', '2025-01-13 17:00:00', '赵师傅', '品达物流', '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);
INSERT INTO `pd_partner_agreement` VALUES (4, 'AGR004', 5, 3, '设备供应协议', 'SUPPLY', '双方就设备供应达成协议...', '2025-01-01', '2025-12-31', 'PENDING_SIGN', NULL, NULL, NULL, '2025-08-23 03:11:21', '2025-08-23 03:11:21', 1);
INSERT INTO `pd_partner_agreement` VALUES (5, '22222', 5, NULL, '222', 'TRANSPORT', '22', '2025-07-31', '2025-08-27', 'DRAFT', NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for pd_partner_application
-- ----------------------------
DROP TABLE IF EXISTS `pd_partner_application`;
CREATE TABLE `pd_partner_application`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '申请ID',
  `application_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '申请编码',
  `partner_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作伙伴名称',
  `partner_type` enum('CUSTOMER','CARRIER','SUPPLIER') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作伙伴类型',
  `business_license` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '营业执照号',
  `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '联系人',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '联系电话',
  `contact_email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系邮箱',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '省份',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '城市',
  `district` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '区县',
  `address_detail` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '详细地址',
  `business_scope` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '经营范围',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述信息',
  `status` enum('PENDING_REVIEW','APPROVED','REJECTED') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PENDING_REVIEW' COMMENT '申请状态',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `review_user_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_comment` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '审核意见',
  `partner_id` bigint NULL DEFAULT NULL COMMENT '生成的合作伙伴ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `application_code`(`application_code`) USING BTREE,
  INDEX `idx_application_code`(`application_code`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_contact_phone`(`contact_phone`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作伙伴注册申请表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_partner_application
-- ----------------------------
INSERT INTO `pd_partner_application` VALUES (1, 'APP001', '新申请物流公司', 'CARRIER', '91200000123456789F', '新联系人', '13800138006', 'new@logistics.com', '重庆市', '重庆市', '渝北区', '新牌坊大街', '货物运输', '新申请的物流公司', 'PENDING_REVIEW', NULL, NULL, NULL, NULL, '2025-08-23 03:11:21', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_application` VALUES (2, 'APP002', '测试客户公司', 'CUSTOMER', '91350000123456789G', '测试联系人', '13800138007', 'test@customer.com', '福建省', '厦门市', '思明区', '软件园二期', '电子商务', '测试客户申请', 'APPROVED', '2025-01-14 14:00:00', 1, '审核通过', 6, '2025-08-23 03:11:21', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_application` VALUES (3, '5555', '城际运输有限公司', 'CARRIER', NULL, '赵师傅', '13800138004', 'zhao@chengjiyun.com', NULL, NULL, NULL, NULL, NULL, NULL, 'PENDING_REVIEW', NULL, NULL, NULL, NULL, '2025-08-26 00:28:09', '2025-08-26 00:28:09');

-- ----------------------------
-- Table structure for pd_partner_performance
-- ----------------------------
DROP TABLE IF EXISTS `pd_partner_performance`;
CREATE TABLE `pd_partner_performance`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '评估ID',
  `partner_id` bigint NOT NULL COMMENT '合作伙伴ID',
  `evaluation_period` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评估周期(如:2025-01)',
  `overall_score` decimal(5, 2) NULL DEFAULT NULL COMMENT '综合得分',
  `service_quality_score` decimal(5, 2) NULL DEFAULT NULL COMMENT '服务质量得分',
  `delivery_timeliness_score` decimal(5, 2) NULL DEFAULT NULL COMMENT '交付及时性得分',
  `cost_effectiveness_score` decimal(5, 2) NULL DEFAULT NULL COMMENT '成本效益得分',
  `cooperation_attitude_score` decimal(5, 2) NULL DEFAULT NULL COMMENT '合作态度得分',
  `evaluation_level` enum('EXCELLENT','GOOD','AVERAGE','POOR') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '评估等级',
  `evaluation_comment` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '评估意见',
  `evaluator_id` bigint NULL DEFAULT NULL COMMENT '评估人ID',
  `evaluation_time` datetime NULL DEFAULT NULL COMMENT '评估时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_partner_period`(`partner_id`, `evaluation_period`) USING BTREE,
  INDEX `idx_partner_id`(`partner_id`) USING BTREE,
  INDEX `idx_evaluation_period`(`evaluation_period`) USING BTREE,
  INDEX `idx_evaluation_level`(`evaluation_level`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作伙伴绩效评估表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_partner_performance
-- ----------------------------
INSERT INTO `pd_partner_performance` VALUES (1, 1, '2024-12', 92.50, 95.00, 90.00, 88.00, 97.00, 'EXCELLENT', '服务质量优秀，合作态度积极', 1, '2025-01-05 10:00:00', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_performance` VALUES (2, 3, '2024-12', 88.00, 85.00, 92.00, 86.00, 89.00, 'GOOD', '运输及时性表现突出，整体表现良好', 1, '2025-01-05 11:00:00', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_performance` VALUES (3, 4, '2024-12', 85.50, 82.00, 88.00, 87.00, 85.00, 'GOOD', '成本控制较好，服务稳定', 1, '2025-01-05 12:00:00', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_performance` VALUES (4, 5, '2025-111', NULL, NULL, NULL, NULL, NULL, 'GOOD', NULL, NULL, NULL, NULL);
INSERT INTO `pd_partner_performance` VALUES (5, 5, '2024-3', 2.00, 1.00, 2.00, NULL, NULL, 'GOOD', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for pd_partner_status_history
-- ----------------------------
DROP TABLE IF EXISTS `pd_partner_status_history`;
CREATE TABLE `pd_partner_status_history`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '历史记录ID',
  `partner_id` bigint NOT NULL COMMENT '合作伙伴ID',
  `from_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '原状态',
  `to_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '新状态',
  `change_reason` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '变更原因',
  `effective_time` datetime NULL DEFAULT NULL COMMENT '生效时间',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作人姓名',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_partner_id`(`partner_id`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作伙伴状态变更历史表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_partner_status_history
-- ----------------------------
INSERT INTO `pd_partner_status_history` VALUES (1, 1, 'PENDING', 'ACTIVE', '审核通过，激活合作伙伴', '2025-01-10 09:00:00', 1, '系统管理员', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_status_history` VALUES (2, 2, 'PENDING', 'ACTIVE', '审核通过，激活合作伙伴', '2025-01-11 10:30:00', 1, '系统管理员', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_status_history` VALUES (3, 3, 'PENDING', 'ACTIVE', '审核通过，激活合作伙伴', '2025-01-12 14:15:00', 1, '系统管理员', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_status_history` VALUES (4, 4, 'PENDING', 'ACTIVE', '审核通过，激活合作伙伴', '2025-01-13 16:45:00', 1, '系统管理员', '2025-08-23 03:11:21');
INSERT INTO `pd_partner_status_history` VALUES (5, 5, 'PENDING', 'ACTIVE', '审核通过，激活合作伙伴', '2025-01-14 08:20:00', 1, '系统管理员', '2025-08-23 03:11:21');

-- ----------------------------
-- Table structure for pd_reconciliation_detail
-- ----------------------------
DROP TABLE IF EXISTS `pd_reconciliation_detail`;
CREATE TABLE `pd_reconciliation_detail`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '涓婚敭ID',
  `reconciliation_detail_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀵硅处鏄庣粏缂栫爜',
  `reconciliation_order_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀵硅处璁㈠崟缂栫爜',
  `order_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '璁㈠崟缂栫爜',
  `transport_order_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '杩愬崟缂栫爜',
  `customer_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀹㈡埛缂栫爜',
  `customer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '瀹㈡埛鍚嶇О',
  `system_order_amount` decimal(10, 2) NOT NULL COMMENT '绯荤粺璁㈠崟閲戦?',
  `customer_order_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '瀹㈡埛璁㈠崟閲戦?',
  `difference_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '宸?紓閲戦?',
  `difference_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '宸?紓绫诲瀷',
  `difference_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '宸?紓鍘熷洜',
  `process_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '澶勭悊鐘舵?',
  `process_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '澶勭悊浜',
  `process_time` datetime NULL DEFAULT NULL COMMENT '澶勭悊鏃堕棿',
  `process_result` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '澶勭悊缁撴灉',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '澶囨敞',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `create_user` bigint NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `update_user` bigint NULL DEFAULT NULL COMMENT '鏇存柊浜',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_reconciliation_detail_code`(`reconciliation_detail_code`) USING BTREE,
  INDEX `idx_reconciliation_order_code`(`reconciliation_order_code`) USING BTREE,
  INDEX `idx_order_code`(`order_code`) USING BTREE,
  INDEX `idx_customer_code`(`customer_code`) USING BTREE,
  INDEX `idx_process_status`(`process_status`) USING BTREE,
  INDEX `idx_difference_type`(`difference_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '瀵硅处鏄庣粏琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_reconciliation_detail
-- ----------------------------
INSERT INTO `pd_reconciliation_detail` VALUES (1, 'DETAIL_001', 'RECON_001', 'ORDER_001', 'TRANS_001', 'CUST_001', '北京科技有限公司', 192.50, 192.50, 0.00, 'NO_DIFFERENCE', NULL, 'RESOLVED', '张三', NULL, '金额一致', '无差异订单', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);
INSERT INTO `pd_reconciliation_detail` VALUES (2, 'DETAIL_002', 'RECON_002', 'ORDER_002', 'TRANS_002', 'CUST_002', '上海贸易有限公司', 258.50, 250.00, 8.50, 'AMOUNT_DIFFERENCE', '客户认为附加费用过高', 'PROCESSING', '李四', NULL, '正在协商处理', '金额差异订单', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);
INSERT INTO `pd_reconciliation_detail` VALUES (3, 'DETAIL_003', 'RECON_002', 'ORDER_003', 'TRANS_003', 'CUST_002', '上海贸易有限公司', 157.30, NULL, 157.30, 'MISSING_ORDER', '客户系统中无此订单', 'PENDING', NULL, NULL, NULL, '缺失订单', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);
INSERT INTO `pd_reconciliation_detail` VALUES (4, 'DETAIL_004', 'RECON_003', 'ORDER_004', 'TRANS_004', 'CUST_003', '广州物流公司', 300.00, NULL, NULL, NULL, NULL, 'PENDING', NULL, NULL, NULL, '待处理订单', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);

-- ----------------------------
-- Table structure for pd_reconciliation_order
-- ----------------------------
DROP TABLE IF EXISTS `pd_reconciliation_order`;
CREATE TABLE `pd_reconciliation_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '涓婚敭ID',
  `reconciliation_order_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀵硅处璁㈠崟缂栫爜',
  `customer_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀹㈡埛缂栫爜',
  `customer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '瀹㈡埛鍚嶇О',
  `reconciliation_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀵硅处绫诲瀷',
  `reconciliation_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瀵硅处鐘舵?',
  `period_start_date` date NOT NULL COMMENT '瀵硅处鍛ㄦ湡寮??鏃ユ湡',
  `period_end_date` date NOT NULL COMMENT '瀵硅处鍛ㄦ湡缁撴潫鏃ユ湡',
  `system_order_count` int NOT NULL COMMENT '绯荤粺璁㈠崟鏁伴噺',
  `system_order_amount` decimal(10, 2) NOT NULL COMMENT '绯荤粺璁㈠崟閲戦?',
  `customer_order_count` int NULL DEFAULT NULL COMMENT '瀹㈡埛璁㈠崟鏁伴噺',
  `customer_order_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '瀹㈡埛璁㈠崟閲戦?',
  `difference_order_count` int NULL DEFAULT NULL COMMENT '宸?紓璁㈠崟鏁伴噺',
  `difference_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '宸?紓閲戦?',
  `reconciliation_time` datetime NULL DEFAULT NULL COMMENT '瀵硅处鏃堕棿',
  `reconciliation_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '瀵硅处浜',
  `confirm_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '纭??鐘舵?',
  `confirm_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '纭??浜',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '纭??鏃堕棿',
  `confirm_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '纭??鎰忚?',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '澶囨敞',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `create_user` bigint NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `update_user` bigint NULL DEFAULT NULL COMMENT '鏇存柊浜',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_reconciliation_order_code`(`reconciliation_order_code`) USING BTREE,
  INDEX `idx_customer_code`(`customer_code`) USING BTREE,
  INDEX `idx_reconciliation_status`(`reconciliation_status`) USING BTREE,
  INDEX `idx_reconciliation_type`(`reconciliation_type`) USING BTREE,
  INDEX `idx_period_date`(`period_start_date`, `period_end_date`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '瀵硅处璁㈠崟琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_reconciliation_order
-- ----------------------------
INSERT INTO `pd_reconciliation_order` VALUES (1, 'RECON_001', 'CUST_001', '北京科技有限公司', 'RECEIVABLE', 'COMPLETED', '2024-01-01', '2024-01-31', 50, 15000.00, 50, 15000.00, 0, 0.00, NULL, '张三', 'CONFIRMED', NULL, NULL, NULL, '1月份应收对账已完成', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);
INSERT INTO `pd_reconciliation_order` VALUES (2, 'RECON_002', 'CUST_002', '上海贸易有限公司', 'RECEIVABLE', 'DISPUTED', '2024-01-01', '2024-01-31', 30, 8000.00, 28, 7500.00, 2, 500.00, NULL, '李四', 'PENDING', NULL, NULL, NULL, '1月份应收对账有差异', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);
INSERT INTO `pd_reconciliation_order` VALUES (3, 'RECON_003', 'CUST_003', '广州物流公司', 'PAYABLE', 'PROCESSING', '2024-01-01', '2024-01-31', 20, 5000.00, NULL, NULL, NULL, NULL, NULL, '王五', 'PENDING', NULL, NULL, NULL, '1月份应付对账进行中', '2025-08-25 08:50:22', '2025-08-25 08:50:22', NULL, NULL);

-- ----------------------------
-- Table structure for pd_reconciliation_record
-- ----------------------------
DROP TABLE IF EXISTS `pd_reconciliation_record`;
CREATE TABLE `pd_reconciliation_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `record_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '对账记录编码',
  `customer_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户ID',
  `customer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '客户名称',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'PENDING' COMMENT '状态：PENDING/EXECUTED/CONFIRMED',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `execute_time` datetime NULL DEFAULT NULL COMMENT '执行时间',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '确认时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '对账记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_reconciliation_record
-- ----------------------------
INSERT INTO `pd_reconciliation_record` VALUES (1, 'RC20250101-001', 'CUST-1001', '示例客户A', 'PENDING', '2025-08-25 09:21:47', NULL, NULL, '初始化示例数据', NULL);
INSERT INTO `pd_reconciliation_record` VALUES (2, 'RC20250101-002', 'CUST-1002', '示例客户B', 'EXECUTED', '2025-08-25 09:21:47', '2025-08-25 09:21:47', NULL, '已执行的示例数据', NULL);
INSERT INTO `pd_reconciliation_record` VALUES (3, 'RC20250101-003', 'CUST-1003', '示例客户C', 'CONFIRMED', '2025-08-25 09:21:47', NULL, '2025-08-25 09:21:47', '已确认的示例数据', NULL);

-- ----------------------------
-- Table structure for pd_role
-- ----------------------------
DROP TABLE IF EXISTS `pd_role`;
CREATE TABLE `pd_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '瑙掕壊ID',
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瑙掕壊鍚嶇О',
  `role_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '瑙掕壊缂栫爜',
  `description` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '瑙掕壊鎻忚堪',
  `status` int NULL DEFAULT 1 COMMENT '鐘舵?锛?-鍚?敤锛?-绂佺敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `role_code`(`role_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '瑙掕壊琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_role
-- ----------------------------
INSERT INTO `pd_role` VALUES (1, '普通业务用户', 'business_user', '运营/客服人员', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
INSERT INTO `pd_role` VALUES (2, '业务管理员', 'business_admin', '运营主管/调度负责人', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
INSERT INTO `pd_role` VALUES (3, '系统管理员', 'system_admin', 'IT运维/系统负责人', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- ----------------------------
-- Table structure for pd_route_plan
-- ----------------------------
DROP TABLE IF EXISTS `pd_route_plan`;
CREATE TABLE `pd_route_plan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'Route Plan ID',
  `task_id` bigint NOT NULL COMMENT 'Task ID',
  `route_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Route Code',
  `vehicle_id` bigint NOT NULL COMMENT 'Vehicle ID',
  `driver_id` bigint NOT NULL COMMENT 'Driver ID',
  `start_location_id` bigint NOT NULL COMMENT 'Start Location ID',
  `end_location_id` bigint NOT NULL COMMENT 'End Location ID',
  `waypoints` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Waypoints JSON',
  `route_coordinates` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Route Coordinates JSON',
  `total_distance` decimal(10, 2) NOT NULL COMMENT 'Total Distance KM',
  `estimated_duration` int NOT NULL COMMENT 'Estimated Duration Minutes',
  `fuel_consumption` decimal(8, 2) NULL DEFAULT NULL COMMENT 'Fuel Consumption Liters',
  `toll_cost` decimal(8, 2) NULL DEFAULT NULL COMMENT 'Toll Cost',
  `total_cost` decimal(10, 2) NULL DEFAULT NULL COMMENT 'Total Cost',
  `optimization_algorithm` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Optimization Algorithm',
  `route_quality_score` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Route Quality Score',
  `traffic_conditions` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Traffic Conditions JSON',
  `weather_conditions` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Weather Conditions JSON',
  `status` enum('PLANNED','EXECUTING','COMPLETED','CANCELLED') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PLANNED' COMMENT 'Status',
  `actual_distance` decimal(10, 2) NULL DEFAULT NULL COMMENT 'Actual Distance',
  `actual_duration` int NULL DEFAULT NULL COMMENT 'Actual Duration',
  `actual_cost` decimal(10, 2) NULL DEFAULT NULL COMMENT 'Actual Cost',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_task_id`(`task_id`) USING BTREE,
  INDEX `idx_route_code`(`route_code`) USING BTREE,
  INDEX `idx_vehicle_id`(`vehicle_id`) USING BTREE,
  INDEX `idx_driver_id`(`driver_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Route Plan Table' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_route_plan
-- ----------------------------

-- ----------------------------
-- Table structure for pd_task
-- ----------------------------
DROP TABLE IF EXISTS `pd_task`;
CREATE TABLE `pd_task`  (
  `id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '涓婚敭ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '浠诲姟鍚嶇О',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '鎻忚堪',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绫诲瀷',
  `status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐘舵?',
  `priority` int NULL DEFAULT 5 COMMENT '浼樺厛绾',
  `workflow_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎵?睘宸ヤ綔娴両D',
  `workflow_instance_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '宸ヤ綔娴佸疄渚婭D',
  `parent_task_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐖朵换鍔?D',
  `configuration` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '閰嶇疆淇℃伅',
  `input_parameters` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '杈撳叆鍙傛暟',
  `output_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '杈撳嚭缁撴灉',
  `error_message` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '閿欒?淇℃伅',
  `executor_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎵ц?浜篒D',
  `executor_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎵ц?浜哄?鍚',
  `assignee_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒嗛厤浜篒D',
  `assignee_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒嗛厤浜哄?鍚',
  `planned_start_time` datetime NULL DEFAULT NULL COMMENT '璁″垝寮??鏃堕棿',
  `planned_end_time` datetime NULL DEFAULT NULL COMMENT '璁″垝缁撴潫鏃堕棿',
  `actual_start_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯寮??鏃堕棿',
  `actual_end_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯缁撴潫鏃堕棿',
  `timeout_minutes` int NULL DEFAULT NULL COMMENT '瓒呮椂鏃堕棿(鍒嗛挓)',
  `retry_count` int NULL DEFAULT 0 COMMENT '閲嶈瘯娆℃暟',
  `max_retry_count` int NULL DEFAULT 3 COMMENT '鏈?ぇ閲嶈瘯娆℃暟',
  `progress` int NULL DEFAULT 0 COMMENT '杩涘害(0-100)',
  `execution_log` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '鎵ц?鏃ュ織',
  `tags` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏍囩?',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `creator_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜篒D',
  `creator_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜哄?鍚',
  `updater_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜篒D',
  `updater_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜哄?鍚',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '鍒犻櫎鏍囪?',
  `tenant_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绉熸埛ID',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '澶囨敞',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_task_workflow`(`workflow_id`, `deleted`) USING BTREE,
  INDEX `idx_task_assignee`(`assignee_id`, `status`, `deleted`) USING BTREE,
  INDEX `idx_task_executor`(`executor_id`, `deleted`) USING BTREE,
  INDEX `idx_task_status`(`status`, `deleted`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '浠诲姟琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_task
-- ----------------------------

-- ----------------------------
-- Table structure for pd_task_order
-- ----------------------------
DROP TABLE IF EXISTS `pd_task_order`;
CREATE TABLE `pd_task_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `task_id` bigint NOT NULL COMMENT '浠诲姟ID',
  `order_id` bigint NOT NULL COMMENT '璁㈠崟ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_task_id`(`task_id`) USING BTREE,
  INDEX `idx_order_id`(`order_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '浠诲姟璁㈠崟鍏宠仈琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_task_order
-- ----------------------------

-- ----------------------------
-- Table structure for pd_task_pickup_dispatch
-- ----------------------------
DROP TABLE IF EXISTS `pd_task_pickup_dispatch`;
CREATE TABLE `pd_task_pickup_dispatch`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '浠诲姟ID',
  `order_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍏宠仈璁㈠崟ID',
  `task_type` int NULL DEFAULT 1 COMMENT '浠诲姟绫诲瀷锛?-鍙栦欢浠诲姟锛?-娲句欢浠诲姟',
  `status` int NULL DEFAULT 1 COMMENT '浠诲姟鐘舵?锛?-寰呮墽琛岋紝2-杩涜?涓?紝3-寰呯‘璁わ紝4-宸插畬鎴愶紝5-宸插彇娑',
  `sign_status` int NULL DEFAULT NULL COMMENT '绛炬敹鐘舵?锛?-宸茬?鏀讹紝2-鎷掓敹',
  `agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '缃戠偣ID',
  `courier_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '蹇??鍛業D',
  `estimated_start_time` datetime NULL DEFAULT NULL COMMENT '棰勮?寮??鏃堕棿',
  `actual_start_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯寮??鏃堕棿',
  `estimated_end_time` datetime NULL DEFAULT NULL COMMENT '棰勮?瀹屾垚鏃堕棿',
  `actual_end_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯瀹屾垚鏃堕棿',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '纭??鏃堕棿',
  `cancel_time` datetime NULL DEFAULT NULL COMMENT '鍙栨秷鏃堕棿',
  `assigned_status` int NULL DEFAULT 1 COMMENT '浠诲姟鍒嗛厤鐘舵?锛?-鏈?垎閰嶏紝2-宸插垎閰嶏紝3-寰呬汉宸ュ垎閰',
  `mark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '澶囨敞',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_order_id`(`order_id`) USING BTREE,
  INDEX `idx_courier_id`(`courier_id`) USING BTREE,
  INDEX `idx_task_type`(`task_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '鍙栨淳浠朵换鍔¤〃' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_task_pickup_dispatch
-- ----------------------------
INSERT INTO `pd_task_pickup_dispatch` VALUES ('pickup_task_001', 'order_001', 1, 1, NULL, '1', 'courier_001', '2025-08-19 09:00:00', NULL, '2025-08-19 12:00:00', NULL, NULL, NULL, 2, '取件任务1', '2025-08-19 10:01:59', '2025-08-19 10:01:59', NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_task_transport
-- ----------------------------
DROP TABLE IF EXISTS `pd_task_transport`;
CREATE TABLE `pd_task_transport`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '杩愯緭浠诲姟ID',
  `transport_trips_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '杞︽?ID',
  `start_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璧峰?鏈烘瀯ID',
  `end_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐩?殑鏈烘瀯ID',
  `status` int NULL DEFAULT 1 COMMENT '浠诲姟鐘舵?锛?-寰呮墽琛岋紝2-杩涜?涓?紝3-寰呯‘璁わ紝4-宸插畬鎴愶紝5-宸插彇娑',
  `assigned_status` int NULL DEFAULT 1 COMMENT '浠诲姟鍒嗛厤鐘舵?锛?-鏈?垎閰嶏紝2-宸插垎閰嶏紝3-寰呬汉宸ュ垎閰',
  `loading_status` int NULL DEFAULT 3 COMMENT '婊¤浇鐘舵?锛?-鍗婅浇锛?-婊¤浇锛?-绌鸿浇',
  `truck_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '杞﹁締ID',
  `cargo_pickup_picture` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎻愯揣鍑?瘉',
  `cargo_picture` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璐х墿鐓х墖',
  `transport_certificate` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '杩愬洖鍗曞嚟璇',
  `deliver_picture` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '浜や粯鐓х墖',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_transport_trips_id`(`transport_trips_id`) USING BTREE,
  INDEX `idx_start_agency_id`(`start_agency_id`) USING BTREE,
  INDEX `idx_end_agency_id`(`end_agency_id`) USING BTREE,
  INDEX `idx_truck_id`(`truck_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杩愯緭浠诲姟琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_task_transport
-- ----------------------------
INSERT INTO `pd_task_transport` VALUES ('task_transport_001', 'trips_001', '1', '2', 1, 2, 2, '1', NULL, NULL, NULL, NULL, '2025-08-19 10:01:38', '2025-08-19 10:01:38', NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_transport_line
-- ----------------------------
DROP TABLE IF EXISTS `pd_transport_line`;
CREATE TABLE `pd_transport_line`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '绾胯矾ID',
  `line_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '绾胯矾鍚嶇О',
  `line_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '绾胯矾缂栫爜',
  `start_agency_id` bigint NOT NULL COMMENT '璧峰?鏈烘瀯ID',
  `end_agency_id` bigint NOT NULL COMMENT '鐩?殑鏈烘瀯ID',
  `distance` decimal(10, 2) NULL DEFAULT NULL COMMENT '璺濈?(鍏?噷)',
  `estimated_time` int NULL DEFAULT NULL COMMENT '棰勮?鏃堕暱(灏忔椂)',
  `cost` decimal(10, 2) NULL DEFAULT NULL COMMENT '杩愯緭鎴愭湰',
  `status` int NULL DEFAULT 1 COMMENT '鐘舵?锛?-鍚?敤锛?-绂佺敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `line_code`(`line_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杩愯緭绾胯矾琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_transport_line
-- ----------------------------

-- ----------------------------
-- Table structure for pd_transport_order
-- ----------------------------
DROP TABLE IF EXISTS `pd_transport_order`;
CREATE TABLE `pd_transport_order`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '杩愬崟ID',
  `order_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璁㈠崟ID',
  `status` int NULL DEFAULT 1 COMMENT '杩愬崟鐘舵?锛?-鏂板缓锛?-宸茶?杞︼紝3-鍒拌揪锛?-鍒拌揪缁堢?缃戠偣',
  `scheduling_status` int NULL DEFAULT 1 COMMENT '璋冨害鐘舵?锛?-寰呰皟搴︼紝2-鏈?尮閰嶇嚎璺?紝3-宸茶皟搴',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_order_id`(`order_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_scheduling_status`(`scheduling_status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杩愬崟琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_transport_order
-- ----------------------------
INSERT INTO `pd_transport_order` VALUES ('TO2025010001', 'ORD2025010001', 2, 3, '2025-08-24 23:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010002', 'ORD2025010002', 2, 3, '2025-08-25 23:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010003', 'ORD2025010003', 1, 1, '2025-08-26 20:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010004', 'ORD2025010004', 3, 3, '2025-08-26 18:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010005', 'ORD2025010005', 2, 3, '2025-08-26 15:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010006', 'ORD2025010006', 1, 2, '2025-08-26 11:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010007', 'ORD2025010007', 3, 3, '2025-08-25 17:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010008', 'ORD2025010008', 2, 3, '2025-08-24 20:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010009', 'ORD2025010009', 1, 1, '2025-08-26 17:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);
INSERT INTO `pd_transport_order` VALUES ('TO2025010010', 'ORD2025010010', 4, 3, '2025-08-26 19:46:11', '2025-08-26 23:46:11', 'admin', 'admin', 0);

-- ----------------------------
-- Table structure for pd_transport_task
-- ----------------------------
DROP TABLE IF EXISTS `pd_transport_task`;
CREATE TABLE `pd_transport_task`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '浠诲姟ID',
  `task_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '浠诲姟缂栧彿',
  `transport_line_id` bigint NULL DEFAULT NULL COMMENT '杩愯緭绾胯矾ID',
  `truck_id` bigint NULL DEFAULT NULL COMMENT '杞﹁締ID',
  `driver_id` bigint NULL DEFAULT NULL COMMENT '鍙告満ID',
  `start_agency_id` bigint NULL DEFAULT NULL COMMENT '璧峰?鏈烘瀯ID',
  `end_agency_id` bigint NULL DEFAULT NULL COMMENT '鐩?殑鏈烘瀯ID',
  `planned_start_time` datetime NULL DEFAULT NULL COMMENT '璁″垝鍑哄彂鏃堕棿',
  `planned_arrival_time` datetime NULL DEFAULT NULL COMMENT '璁″垝鍒拌揪鏃堕棿',
  `actual_start_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯鍑哄彂鏃堕棿',
  `actual_arrival_time` datetime NULL DEFAULT NULL COMMENT '瀹為檯鍒拌揪鏃堕棿',
  `task_status` int NULL DEFAULT 1 COMMENT '浠诲姟鐘舵?锛?-寰呮墽琛岋紝2-杩涜?涓?紝3-宸插畬鎴愶紝4-寮傚父',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `task_no`(`task_no`) USING BTREE,
  INDEX `idx_task_no`(`task_no`) USING BTREE,
  INDEX `idx_truck_id`(`truck_id`) USING BTREE,
  INDEX `idx_task_status`(`task_status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杩愯緭浠诲姟琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_transport_task
-- ----------------------------

-- ----------------------------
-- Table structure for pd_transport_trips
-- ----------------------------
DROP TABLE IF EXISTS `pd_transport_trips`;
CREATE TABLE `pd_transport_trips`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '杞︽?ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '杞︽?鍚嶇О',
  `start_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '璧峰?鏈烘瀯ID',
  `end_agency_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐩?殑鏈烘瀯ID',
  `departure_time` time NULL DEFAULT NULL COMMENT '鍙戣溅鏃堕棿',
  `estimated_arrival_time` time NULL DEFAULT NULL COMMENT '棰勮?鍒拌揪鏃堕棿',
  `status` int NULL DEFAULT 1 COMMENT '鐘舵?锛?-姝ｅ父锛?-鍋滅敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_start_end_agency`(`start_agency_id`, `end_agency_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杞︽?琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_transport_trips
-- ----------------------------
INSERT INTO `pd_transport_trips` VALUES ('trips_001', '北京-上海线', '1', '2', '08:00:00', '20:00:00', 1, '2025-08-19 10:01:38', '2025-08-19 10:01:38', 0);

-- ----------------------------
-- Table structure for pd_truck
-- ----------------------------
DROP TABLE IF EXISTS `pd_truck`;
CREATE TABLE `pd_truck`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '杞﹁締ID',
  `truck_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '杞︾墝鍙',
  `truck_type_id` bigint NOT NULL COMMENT '杞﹁締绫诲瀷ID',
  `fleet_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鎵?睘杞﹂槦ID',
  `brand` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '品牌',
  `license_plate` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '车牌号码',
  `device_gps_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'GPS设备ID',
  `allowable_load` decimal(10, 2) NULL DEFAULT NULL COMMENT '准载重量',
  `allowable_volume` decimal(10, 2) NULL DEFAULT NULL COMMENT '准载体积',
  `truck_license_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '车辆行驶证信息ID',
  `agency_id` bigint NOT NULL COMMENT '鎵?睘鏈烘瀯ID',
  `driver_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙告満濮撳悕',
  `driver_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍙告満鐢佃瘽',
  `driver_license` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '椹鹃┒璇佸彿',
  `truck_status` int NULL DEFAULT 1 COMMENT '杞﹁締鐘舵?锛?-绌洪棽锛?-鍦ㄩ?锛?-缁翠慨锛?-鍋滅敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `truck_no`(`truck_no`) USING BTREE,
  INDEX `idx_truck_no`(`truck_no`) USING BTREE,
  INDEX `idx_truck_type_id`(`truck_type_id`) USING BTREE,
  INDEX `idx_agency_id`(`agency_id`) USING BTREE,
  INDEX `idx_pd_truck_fleet_id`(`fleet_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杞﹁締琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_truck
-- ----------------------------
INSERT INTO `pd_truck` VALUES (1, 'truck_001', 1, NULL, NULL, '京A12345', NULL, 5.00, 20.00, NULL, 1, NULL, NULL, NULL, 1, '2025-08-19 10:01:18', '2025-08-19 10:01:18', 0);
INSERT INTO `pd_truck` VALUES (2, 'truck_002', 1, NULL, NULL, '沪B67890', NULL, 8.00, 30.00, NULL, 2, NULL, NULL, NULL, 1, '2025-08-19 10:01:18', '2025-08-19 10:01:18', 0);

-- ----------------------------
-- Table structure for pd_truck_type
-- ----------------------------
DROP TABLE IF EXISTS `pd_truck_type`;
CREATE TABLE `pd_truck_type`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '杞﹁締绫诲瀷ID',
  `type_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '绫诲瀷鍚嶇О',
  `type_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '绫诲瀷缂栫爜',
  `load_weight` decimal(10, 2) NULL DEFAULT NULL COMMENT '杞介噸閲?鍚?',
  `load_volume` decimal(10, 2) NULL DEFAULT NULL COMMENT '杞借揣浣撶Н(绔嬫柟绫?',
  `length` decimal(8, 2) NULL DEFAULT NULL COMMENT '杞﹂暱(绫?',
  `width` decimal(8, 2) NULL DEFAULT NULL COMMENT '杞﹀?(绫?',
  `height` decimal(8, 2) NULL DEFAULT NULL COMMENT '杞﹂珮(绫?',
  `status` int NULL DEFAULT 1 COMMENT '鐘舵?锛?-鍚?敤锛?-绂佺敤',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `is_deleted` int NULL DEFAULT 0 COMMENT '鏄?惁鍒犻櫎锛?-鏈?垹闄わ紝1-宸插垹闄',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `type_code`(`type_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '杞﹁締绫诲瀷琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_truck_type
-- ----------------------------

-- ----------------------------
-- Table structure for pd_truck_type_goods_type
-- ----------------------------
DROP TABLE IF EXISTS `pd_truck_type_goods_type`;
CREATE TABLE `pd_truck_type_goods_type`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '关联ID',
  `truck_type_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '车辆类型ID',
  `goods_type_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '货物类型ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_truck_type_id`(`truck_type_id`) USING BTREE,
  INDEX `idx_goods_type_id`(`goods_type_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '车辆类型与货物类型关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_truck_type_goods_type
-- ----------------------------

-- ----------------------------
-- Table structure for pd_user
-- ----------------------------
DROP TABLE IF EXISTS `pd_user`;
CREATE TABLE `pd_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `real_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` int NULL DEFAULT 1,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` int NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_user
-- ----------------------------
INSERT INTO `pd_user` VALUES (1, 'admin', '123456', '管理员', '13800138000', 'admin@pinda.com', 1, '2025-08-18 16:01:59', '2025-08-26 21:04:43', 0);
INSERT INTO `pd_user` VALUES (2, 'manager', '123456', '经理', '13800138001', 'manager@pinda.com', 1, '2025-08-18 16:01:59', '2025-08-22 10:54:15', 0);
INSERT INTO `pd_user` VALUES (3, 'driver1', '123456', '张师傅', '13800138003', 'driver1@pinda.com', 1, '2025-08-18 16:01:59', '2025-08-18 16:01:59', 0);
INSERT INTO `pd_user` VALUES (4, 'customer1', '123456', '王先生', '13800138005', 'customer1@example.com', 1, '2025-08-18 16:01:59', '2025-08-18 16:01:59', 0);
INSERT INTO `pd_user` VALUES (5, 'testuser', '123456', NULL, '13800138000', 'test@example.com', 1, '2025-08-20 23:37:46', '2025-08-21 02:23:34', 0);
INSERT INTO `pd_user` VALUES (6, 'customer_1755800945205', '123456', '22222', '13288505020', '', 1, '2025-08-22 02:29:05', '2025-08-22 02:29:05', 0);
INSERT INTO `pd_user` VALUES (7, 'customer_1755801282137', '123456', '11111', '13288505020', '', 1, '2025-08-22 02:34:42', '2025-08-22 02:34:42', 0);

-- ----------------------------
-- Table structure for pd_user_role
-- ----------------------------
DROP TABLE IF EXISTS `pd_user_role`;
CREATE TABLE `pd_user_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint NOT NULL COMMENT '鐢ㄦ埛ID',
  `role_id` bigint NOT NULL COMMENT '瑙掕壊ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_role`(`user_id`, `role_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_role_id`(`role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '鐢ㄦ埛瑙掕壊鍏宠仈琛' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_user_role
-- ----------------------------

-- ----------------------------
-- Table structure for pd_vehicle
-- ----------------------------
DROP TABLE IF EXISTS `pd_vehicle`;
CREATE TABLE `pd_vehicle`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `plate_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '车牌号',
  `vehicle_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '车辆类型：厢式货车、平板货车、冷藏车等',
  `brand_model` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '品牌型号',
  `vehicle_color` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '车辆颜色',
  `load_capacity` decimal(10, 3) NOT NULL COMMENT '载重量(吨)',
  `volume` decimal(10, 4) NOT NULL COMMENT '容积(立方米)',
  `length` decimal(8, 2) NULL DEFAULT NULL COMMENT '车长(米)',
  `width` decimal(8, 2) NULL DEFAULT NULL COMMENT '车宽(米)',
  `height` decimal(8, 2) NULL DEFAULT NULL COMMENT '车高(米)',
  `axle_count` int NULL DEFAULT NULL COMMENT '轴数',
  `engine_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '发动机号',
  `frame_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '车架号',
  `fuel_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '燃料类型：汽油、柴油、电动、混合动力',
  `fuel_consumption` decimal(8, 2) NULL DEFAULT NULL COMMENT '百公里油耗(升)',
  `purchase_date` date NULL DEFAULT NULL COMMENT '购买日期',
  `purchase_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '购买价格(元)',
  `insurance_company` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '保险公司',
  `insurance_policy_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '保险单号',
  `insurance_expiry_date` date NULL DEFAULT NULL COMMENT '保险到期日期',
  `inspection_expiry_date` date NULL DEFAULT NULL COMMENT '年检到期日期',
  `operation_license_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '道路运输证号',
  `operation_license_expiry_date` date NULL DEFAULT NULL COMMENT '道路运输证到期日期',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'AVAILABLE' COMMENT '车辆状态：AVAILABLE-可用，MAINTENANCE-维修中，DISABLED-停用，SCRAPPED-报废',
  `fleet_id` bigint NULL DEFAULT NULL COMMENT '所属车队ID',
  `current_driver_id` bigint NULL DEFAULT NULL COMMENT '当前司机ID',
  `gps_device_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'GPS设备ID',
  `temperature_device_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '温控设备ID',
  `weighing_device_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '称重设备ID',
  `last_maintenance_date` date NULL DEFAULT NULL COMMENT '最后维护日期',
  `next_maintenance_date` date NULL DEFAULT NULL COMMENT '下次维护日期',
  `maintenance_mileage` int NULL DEFAULT NULL COMMENT '维护里程(公里)',
  `total_mileage` int NULL DEFAULT 0 COMMENT '总里程(公里)',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_plate_number`(`plate_number`) USING BTREE,
  INDEX `idx_vehicle_type`(`vehicle_type`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_fleet_id`(`fleet_id`) USING BTREE,
  INDEX `idx_current_driver_id`(`current_driver_id`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  INDEX `idx_insurance_expiry`(`insurance_expiry_date`) USING BTREE,
  INDEX `idx_inspection_expiry`(`inspection_expiry_date`) USING BTREE,
  INDEX `idx_vehicle_capacity`(`load_capacity`, `volume`) USING BTREE,
  INDEX `idx_vehicle_maintenance`(`last_maintenance_date`, `next_maintenance_date`) USING BTREE,
  INDEX `idx_vehicle_insurance`(`insurance_expiry_date`, `inspection_expiry_date`) USING BTREE,
  CONSTRAINT `fk_vehicle_fleet` FOREIGN KEY (`fleet_id`) REFERENCES `pd_fleet` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '车辆档案表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_vehicle
-- ----------------------------
INSERT INTO `pd_vehicle` VALUES (1, '京A12345', '厢式货车', '东风天锦KR', NULL, 8.000, 32.0000, 9.60, 2.55, 2.80, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'AVAILABLE', 1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);
INSERT INTO `pd_vehicle` VALUES (2, '沪B67890', '平板货车', '解放J6P', NULL, 12.000, 45.0000, 12.50, 2.55, 2.80, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'AVAILABLE', 2, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);
INSERT INTO `pd_vehicle` VALUES (3, '粤C11111', '冷藏车', '福田欧曼', NULL, 10.000, 38.0000, 10.20, 2.55, 2.80, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'AVAILABLE', 3, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, '2025-08-25 16:03:20', '2025-08-25 16:03:20', NULL, NULL, 0);

-- ----------------------------
-- Table structure for pd_vehicle_dispatch_status
-- ----------------------------
DROP TABLE IF EXISTS `pd_vehicle_dispatch_status`;
CREATE TABLE `pd_vehicle_dispatch_status`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'Status Record ID',
  `vehicle_id` bigint NOT NULL COMMENT 'Vehicle ID',
  `task_id` bigint NULL DEFAULT NULL COMMENT 'Current Task ID',
  `status` enum('AVAILABLE','ASSIGNED','IN_TRANSIT','LOADING','UNLOADING','MAINTENANCE','OFFLINE') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Dispatch Status',
  `current_location_id` bigint NULL DEFAULT NULL COMMENT 'Current Location ID',
  `current_coordinates` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Current Coordinates',
  `load_capacity` decimal(8, 2) NULL DEFAULT NULL COMMENT 'Load Capacity Tons',
  `current_load` decimal(8, 2) NULL DEFAULT NULL COMMENT 'Current Load Tons',
  `available_capacity` decimal(8, 2) NULL DEFAULT NULL COMMENT 'Available Capacity Tons',
  `fuel_level` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Fuel Level Percent',
  `working_hours_today` int NULL DEFAULT NULL COMMENT 'Working Hours Today Minutes',
  `max_working_hours` int NULL DEFAULT NULL COMMENT 'Max Working Hours Minutes',
  `efficiency_score` decimal(5, 2) NULL DEFAULT NULL COMMENT 'Efficiency Score',
  `cost_per_km` decimal(6, 2) NULL DEFAULT NULL COMMENT 'Cost Per KM',
  `availability_start_time` datetime NULL DEFAULT NULL COMMENT 'Availability Start Time',
  `availability_end_time` datetime NULL DEFAULT NULL COMMENT 'Availability End Time',
  `restrictions` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'Restrictions JSON',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_vehicle_id`(`vehicle_id`) USING BTREE,
  INDEX `idx_task_id`(`task_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_current_location`(`current_location_id`) USING BTREE,
  INDEX `idx_update_time`(`update_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Vehicle Dispatch Status Table' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_vehicle_dispatch_status
-- ----------------------------
INSERT INTO `pd_vehicle_dispatch_status` VALUES (1, 1, 1, 'IN_TRANSIT', NULL, '39.9042,116.4074', 5.00, 3.20, 1.80, 75.50, 480, 600, 92.30, 2.50, '2025-01-14 06:00:00', '2025-01-14 18:00:00', NULL, '2025-08-23 03:34:35');
INSERT INTO `pd_vehicle_dispatch_status` VALUES (2, 2, 1, 'LOADING', NULL, '39.9142,116.4174', 8.00, 0.00, 8.00, 88.20, 360, 600, 89.70, 3.20, '2025-01-14 06:00:00', '2025-01-14 18:00:00', NULL, '2025-08-23 03:34:35');
INSERT INTO `pd_vehicle_dispatch_status` VALUES (3, 3, 2, 'IN_TRANSIT', NULL, '39.8942,116.3974', 3.00, 1.50, 1.50, 65.80, 420, 600, 95.10, 2.80, '2025-01-14 06:00:00', '2025-01-14 18:00:00', NULL, '2025-08-23 03:34:35');

-- ----------------------------
-- Table structure for pd_vehicle_driver_assignment
-- ----------------------------
DROP TABLE IF EXISTS `pd_vehicle_driver_assignment`;
CREATE TABLE `pd_vehicle_driver_assignment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `vehicle_id` bigint NOT NULL COMMENT '车辆ID',
  `driver_id` bigint NOT NULL COMMENT '司机ID',
  `assignment_date` datetime NOT NULL COMMENT '分配时间',
  `unassignment_date` datetime NULL DEFAULT NULL COMMENT '取消分配时间',
  `assignment_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'MANUAL' COMMENT '分配类型：MANUAL-手动分配，AUTO-自动分配',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'ACTIVE' COMMENT '分配状态：ACTIVE-生效中，INACTIVE-已失效',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_vehicle_id`(`vehicle_id`) USING BTREE,
  INDEX `idx_driver_id`(`driver_id`) USING BTREE,
  INDEX `idx_assignment_date`(`assignment_date`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  CONSTRAINT `fk_assignment_driver` FOREIGN KEY (`driver_id`) REFERENCES `pd_driver` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_assignment_vehicle` FOREIGN KEY (`vehicle_id`) REFERENCES `pd_vehicle` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '车辆司机分配历史表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_vehicle_driver_assignment
-- ----------------------------

-- ----------------------------
-- Table structure for pd_workflow
-- ----------------------------
DROP TABLE IF EXISTS `pd_workflow`;
CREATE TABLE `pd_workflow`  (
  `id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '涓婚敭ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '宸ヤ綔娴佸悕绉',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '鎻忚堪',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绫诲瀷',
  `status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鐘舵?',
  `version` int NULL DEFAULT 1 COMMENT '鐗堟湰鍙',
  `definition` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '宸ヤ綔娴佸畾涔',
  `configuration` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '閰嶇疆淇℃伅',
  `enabled` tinyint(1) NULL DEFAULT 1 COMMENT '鏄?惁鍚?敤',
  `priority` int NULL DEFAULT 5 COMMENT '浼樺厛绾',
  `timeout_minutes` int NULL DEFAULT NULL COMMENT '瓒呮椂鏃堕棿(鍒嗛挓)',
  `retry_count` int NULL DEFAULT 0 COMMENT '閲嶈瘯娆℃暟',
  `max_retry_count` int NULL DEFAULT 3 COMMENT '鏈?ぇ閲嶈瘯娆℃暟',
  `execution_count` int NULL DEFAULT 0 COMMENT '鎵ц?娆℃暟',
  `success_count` int NULL DEFAULT 0 COMMENT '鎴愬姛娆℃暟',
  `failure_count` int NULL DEFAULT 0 COMMENT '澶辫触娆℃暟',
  `last_execution_time` datetime NULL DEFAULT NULL COMMENT '鏈?悗鎵ц?鏃堕棿',
  `last_execution_status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏈?悗鎵ц?鐘舵?',
  `avg_execution_time` bigint NULL DEFAULT NULL COMMENT '骞冲潎鎵ц?鏃堕棿',
  `category` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒嗙被',
  `tags` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏍囩?',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '鍒涘缓鏃堕棿',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  `creator_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜篒D',
  `creator_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鍒涘缓浜哄?鍚',
  `updater_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜篒D',
  `updater_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '鏇存柊浜哄?鍚',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '鍒犻櫎鏍囪?',
  `tenant_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '绉熸埛ID',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '澶囨敞',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_workflow_type_status`(`type`, `status`, `deleted`) USING BTREE,
  INDEX `idx_workflow_creator`(`creator_id`, `deleted`) USING BTREE,
  INDEX `idx_workflow_update_time`(`update_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '宸ヤ綔娴佽〃' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pd_workflow
-- ----------------------------
INSERT INTO `pd_workflow` VALUES ('1958111515301269506', 'Test Workflow', 'API Test Workflow', 'TEST', 'ACTIVE', 1, NULL, NULL, 1, 5, NULL, 0, 3, 0, 0, 0, NULL, NULL, NULL, NULL, NULL, '2025-08-20 18:19:00', '2025-08-20 18:19:00', NULL, NULL, NULL, NULL, 0, NULL, NULL);

-- ----------------------------
-- View structure for v_partner_detail
-- ----------------------------
DROP VIEW IF EXISTS `v_partner_detail`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `v_partner_detail` AS select `p`.`id` AS `id`,`p`.`partner_code` AS `partner_code`,`p`.`partner_name` AS `partner_name`,`p`.`partner_type` AS `partner_type`,(case `p`.`partner_type` when 'CUSTOMER' then '客户' when 'CARRIER' then '承运商' when 'SUPPLIER' then '供应商' else '未知' end) AS `partner_type_text`,`p`.`business_license` AS `business_license`,`p`.`contact_person` AS `contact_person`,`p`.`contact_phone` AS `contact_phone`,`p`.`contact_email` AS `contact_email`,concat(`p`.`province`,`p`.`city`,`p`.`district`,`p`.`address_detail`) AS `full_address`,`p`.`business_scope` AS `business_scope`,`p`.`status` AS `status`,(case `p`.`status` when 'PENDING' then '待审核' when 'ACTIVE' then '正常' when 'SUSPENDED' then '暂停' when 'BLACKLIST' then '黑名单' when 'CANCELLED' then '已注销' else '未知' end) AS `status_text`,`p`.`credit_level` AS `credit_level`,`p`.`create_time` AS `create_time`,`p`.`update_time` AS `update_time` from `pd_partner` `p` where (`p`.`is_deleted` = 0);

-- ----------------------------
-- Procedure structure for GeneratePartnerCode
-- ----------------------------
DROP PROCEDURE IF EXISTS `GeneratePartnerCode`;
delimiter ;;
CREATE PROCEDURE `GeneratePartnerCode`(IN partner_type_param VARCHAR(20),
    OUT partner_code_result VARCHAR(50))
BEGIN
    DECLARE code_prefix VARCHAR(10);
    DECLARE code_number INT;
    DECLARE formatted_number VARCHAR(10);
    
    
    CASE partner_type_param
        WHEN 'CUSTOMER' THEN SET code_prefix = 'CUST';
        WHEN 'CARRIER' THEN SET code_prefix = 'CARR';
        WHEN 'SUPPLIER' THEN SET code_prefix = 'SUPP';
        ELSE SET code_prefix = 'PART';
    END CASE;
    
    
    SELECT COALESCE(MAX(CAST(SUBSTRING(partner_code, LENGTH(code_prefix) + 1) AS UNSIGNED)), 0) + 1
    INTO code_number
    FROM pd_partner 
    WHERE partner_code LIKE CONCAT(code_prefix, '%')
    AND is_deleted = 0;
    
    
    SET formatted_number = LPAD(code_number, 3, '0');
    
    
    SET partner_code_result = CONCAT(code_prefix, formatted_number);
END
;;
delimiter ;

DROP TABLE IF EXISTS `pd_system_param`;
CREATE TABLE `pd_system_param`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'ACTIVE',
  `create_user` bigint NULL DEFAULT NULL,
  `update_user` bigint NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_system_param_code`(`code`) USING BTREE,
  INDEX `idx_system_param_name`(`name`) USING BTREE,
  INDEX `idx_system_param_status`(`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

DROP TABLE IF EXISTS `pd_data_fix_task`;
CREATE TABLE `pd_data_fix_task`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `task_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `business_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `payload` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PENDING',
  `result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `operator_id` bigint NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_data_fix_task_code`(`task_code`) USING BTREE,
  INDEX `idx_data_fix_task_type`(`type`) USING BTREE,
  INDEX `idx_data_fix_task_status`(`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

DROP TABLE IF EXISTS `pd_role_feature_visibility`;
CREATE TABLE `pd_role_feature_visibility`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `role_alias_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `feature_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `feature_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `feature_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `route_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `permission_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `action_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `visible` tinyint(1) NOT NULL DEFAULT 1,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_role_feature`(`role_alias_code`, `feature_key`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

INSERT INTO `pd_role_feature_visibility` (`role_code`, `role_alias_code`, `feature_key`, `feature_name`, `feature_type`, `route_path`, `permission_code`, `action_code`, `visible`) VALUES
('business_user', 'ROLE_OPS', 'MENU_ORDER', '订单录入/编辑', 'MENU', '/order/list', 'order:view', NULL, 1),
('business_user', 'ROLE_OPS', 'BTN_ORDER_CREATE', '订单录入', 'BUTTON', '/order/list', 'order:create', 'order.create', 1),
('business_user', 'ROLE_OPS', 'BTN_ORDER_EDIT', '订单编辑', 'BUTTON', '/order/list', 'order:update', 'order.edit', 1),
('business_user', 'ROLE_OPS', 'MENU_ASSIGN', '车辆司机指派', 'MENU', '/transport/dispatch', 'order:assign', 'order.batch.dispatch', 1),
('business_user', 'ROLE_OPS', 'BTN_DISPATCH_CONFIRM', '发车登记', 'BUTTON', '/order/list', 'order:dispatch:confirm', 'order.batch.confirm', 1),
('business_user', 'ROLE_OPS', 'BTN_RECEIPT_REGISTER', '回单登记', 'BUTTON', '/order/list', 'order:receipt:register', 'order.lifecycle', 1),
('business_user', 'ROLE_OPS', 'MENU_BILLING_BASE', '基础费用录入', 'MENU', '/billing/calculation', 'billing:calculation:view', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_ORDER', '订单录入/编辑', 'MENU', '/order/list', 'order:view', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_ASSIGN', '车辆司机指派', 'MENU', '/transport/dispatch', 'order:assign', 'order.batch.dispatch', 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_BILLING_BASE', '基础费用录入', 'MENU', '/billing/calculation', 'billing:calculation:view', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_CUSTOMER_REVIEW', '客户档案终审', 'MENU', '/customer/list', 'customer:review:approve', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'BTN_CUSTOMER_REVIEW_APPROVE', '客户终审通过/拒绝', 'BUTTON', '/customer/list', 'customer:review:approve', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_PRICING_RATE', '运价费率维护', 'MENU', '/billing/reconciliation', 'pricing:rate:manage', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_CARGO_TEMPLATE', '货物模板维护', 'MENU', '/cargo/category', 'pricing:cargo:template:manage', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_COMPLEX_DISPATCH', '复杂订单调度', 'MENU', '/transport/dispatch', 'transport:dispatch:view', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_EXCEPTION_ARBITRATION', '异常仲裁', 'MENU', '/transport/geofence', 'transport:exception:handle', NULL, 1),
('business_admin', 'ROLE_BUSI_ADMIN', 'MENU_OPERATION_REPORT', '运营报表', 'MENU', '/report/performance', 'report:view', NULL, 1),
('system_admin', 'ROLE_SYS_ADMIN', 'MENU_ALL', '全部菜单与按钮权限', 'MENU', '*', '*:*:*', '*', 1);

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
