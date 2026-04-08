-- 提货管理模块数据库脚本

-- 1. 提货预约表
CREATE TABLE `pd_pickup_appointment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `appointment_code` varchar(32) NOT NULL COMMENT '预约编号',
  `customer_id` bigint(20) NOT NULL COMMENT '客户ID',
  `customer_name` varchar(100) NOT NULL COMMENT '客户名称',
  `contact_name` varchar(50) NOT NULL COMMENT '联系人姓名',
  `contact_phone` varchar(20) NOT NULL COMMENT '联系人电话',
  `pickup_location_id` bigint(20) NOT NULL COMMENT '提货地点ID',
  `pickup_location_name` varchar(100) NOT NULL COMMENT '提货地点名称',
  `pickup_address` varchar(255) NOT NULL COMMENT '提货地址',
  `appointment_time` datetime NOT NULL COMMENT '预约时间',
  `expected_pickup_time` datetime NOT NULL COMMENT '预计提货时间',
  `cargo_info` text COMMENT '货物信息',
  `cargo_quantity` int(11) DEFAULT NULL COMMENT '货物数量',
  `cargo_weight` decimal(10,2) DEFAULT NULL COMMENT '货物重量(kg)',
  `cargo_volume` decimal(10,2) DEFAULT NULL COMMENT '货物体积(m³)',
  `special_requirements` text COMMENT '特殊要求',
  `status` varchar(20) NOT NULL DEFAULT 'PENDING' COMMENT '预约状态',
  `driver_id` bigint(20) DEFAULT NULL COMMENT '司机ID',
  `driver_name` varchar(50) DEFAULT NULL COMMENT '司机姓名',
  `vehicle_id` bigint(20) DEFAULT NULL COMMENT '车辆ID',
  `plate_number` varchar(20) DEFAULT NULL COMMENT '车牌号',
  `actual_pickup_time` datetime DEFAULT NULL COMMENT '实际提货时间',
  `remark` text COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_appointment_code` (`appointment_code`),
  KEY `idx_customer_id` (`customer_id`),
  KEY `idx_driver_id` (`driver_id`),
  KEY `idx_status` (`status`),
  KEY `idx_appointment_time` (`appointment_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提货预约表';

-- 2. 提货确认表
CREATE TABLE `pd_pickup_confirmation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `appointment_id` bigint(20) NOT NULL COMMENT '预约ID',
  `appointment_code` varchar(32) DEFAULT NULL COMMENT '预约编号',
  `confirm_type` varchar(20) NOT NULL COMMENT '确认类型',
  `confirm_user_id` bigint(20) NOT NULL COMMENT '确认人ID',
  `confirm_user_name` varchar(50) DEFAULT NULL COMMENT '确认人姓名',
  `confirm_time` datetime NOT NULL COMMENT '确认时间',
  `status` varchar(20) NOT NULL COMMENT '确认状态',
  `confirm_remark` text COMMENT '确认备注',
  `actual_pickup_time` datetime DEFAULT NULL COMMENT '实际提货时间',
  `actual_cargo_quantity` int(11) DEFAULT NULL COMMENT '实际货物数量',
  `actual_cargo_weight` decimal(10,2) DEFAULT NULL COMMENT '实际货物重量(kg)',
  `actual_cargo_volume` decimal(10,2) DEFAULT NULL COMMENT '实际货物体积(m³)',
  `cargo_status` varchar(20) DEFAULT NULL COMMENT '货物状态',
  `damage_description` text COMMENT '损坏描述',
  `reject_reason` text COMMENT '拒绝原因',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  KEY `idx_appointment_id` (`appointment_id`),
  KEY `idx_confirm_user_id` (`confirm_user_id`),
  KEY `idx_confirm_type` (`confirm_type`),
  KEY `idx_status` (`status`),
  KEY `idx_confirm_time` (`confirm_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提货确认表';

-- 3. 货物拍照表
CREATE TABLE `pd_cargo_photo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `appointment_id` bigint(20) NOT NULL COMMENT '预约ID',
  `appointment_code` varchar(32) DEFAULT NULL COMMENT '预约编号',
  `photo_type` varchar(20) NOT NULL COMMENT '照片类型',
  `photo_url` varchar(500) NOT NULL COMMENT '照片URL',
  `photo_name` varchar(100) DEFAULT NULL COMMENT '照片名称',
  `photo_size` bigint(20) DEFAULT NULL COMMENT '照片大小(字节)',
  `photo_format` varchar(10) DEFAULT NULL COMMENT '照片格式',
  `photographer_id` bigint(20) NOT NULL COMMENT '拍摄人ID',
  `photographer_name` varchar(50) DEFAULT NULL COMMENT '拍摄人姓名',
  `shoot_time` datetime NOT NULL COMMENT '拍摄时间',
  `shoot_location` varchar(255) DEFAULT NULL COMMENT '拍摄地点',
  `gps_coordinates` varchar(100) DEFAULT NULL COMMENT 'GPS坐标',
  `description` text COMMENT '照片描述',
  `damage_level` varchar(20) DEFAULT NULL COMMENT '损坏程度',
  `damage_location` varchar(255) DEFAULT NULL COMMENT '损坏部位',
  `is_processed` tinyint(1) DEFAULT '0' COMMENT '是否已处理',
  `process_status` varchar(20) DEFAULT 'PENDING' COMMENT '处理状态',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  KEY `idx_appointment_id` (`appointment_id`),
  KEY `idx_photo_type` (`photo_type`),
  KEY `idx_photographer_id` (`photographer_id`),
  KEY `idx_damage_level` (`damage_level`),
  KEY `idx_process_status` (`process_status`),
  KEY `idx_shoot_time` (`shoot_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='货物拍照表';

-- 4. 提货任务表
CREATE TABLE `pd_pickup_task` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `task_code` varchar(32) DEFAULT NULL COMMENT '任务编号',
  `appointment_id` bigint(20) NOT NULL COMMENT '预约ID',
  `appointment_code` varchar(32) DEFAULT NULL COMMENT '预约编号',
  `driver_id` bigint(20) NOT NULL COMMENT '司机ID',
  `driver_name` varchar(50) DEFAULT NULL COMMENT '司机姓名',
  `driver_phone` varchar(20) DEFAULT NULL COMMENT '司机电话',
  `vehicle_id` bigint(20) NOT NULL COMMENT '车辆ID',
  `plate_number` varchar(20) DEFAULT NULL COMMENT '车牌号',
  `status` varchar(20) NOT NULL COMMENT '任务状态',
  `priority` varchar(10) DEFAULT 'MEDIUM' COMMENT '任务优先级',
  `assign_time` datetime DEFAULT NULL COMMENT '分配时间',
  `accept_time` datetime DEFAULT NULL COMMENT '接受时间',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `complete_time` datetime DEFAULT NULL COMMENT '完成时间',
  `estimated_arrival_time` datetime DEFAULT NULL COMMENT '预计到达时间',
  `actual_arrival_time` datetime DEFAULT NULL COMMENT '实际到达时间',
  `task_description` text COMMENT '任务描述',
  `pickup_location` varchar(100) DEFAULT NULL COMMENT '提货地点',
  `pickup_address` varchar(255) DEFAULT NULL COMMENT '提货地址',
  `contact_person` varchar(50) DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `cargo_info` text COMMENT '货物信息',
  `special_requirements` text COMMENT '特殊要求',
  `push_status` varchar(20) DEFAULT 'PENDING' COMMENT '推送状态',
  `push_time` datetime DEFAULT NULL COMMENT '推送时间',
  `push_count` int(11) DEFAULT '0' COMMENT '推送次数',
  `last_push_time` datetime DEFAULT NULL COMMENT '最后推送时间',
  `push_fail_reason` text COMMENT '推送失败原因',
  `remark` text COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_task_code` (`task_code`),
  KEY `idx_appointment_id` (`appointment_id`),
  KEY `idx_driver_id` (`driver_id`),
  KEY `idx_vehicle_id` (`vehicle_id`),
  KEY `idx_status` (`status`),
  KEY `idx_priority` (`priority`),
  KEY `idx_push_status` (`push_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提货任务表';

-- 插入示例数据

-- 提货预约示例数据
INSERT INTO `pd_pickup_appointment` (`appointment_code`, `customer_id`, `customer_name`, `contact_name`, `contact_phone`, `pickup_location_id`, `pickup_location_name`, `pickup_address`, `appointment_time`, `expected_pickup_time`, `cargo_info`, `cargo_quantity`, `cargo_weight`, `cargo_volume`, `special_requirements`, `status`) VALUES
('PK20241201000001', 1, '上海物流有限公司', '张三', '13800138001', 1, '上海仓库', '上海市浦东新区张江高科技园区', '2024-12-01 09:00:00', '2024-12-01 10:00:00', '电子产品', 100, 500.00, 2.50, '轻拿轻放', 'PENDING'),
('PK20241201000002', 2, '北京贸易公司', '李四', '13800138002', 2, '北京仓库', '北京市朝阳区望京SOHO', '2024-12-01 14:00:00', '2024-12-01 15:00:00', '服装', 200, 300.00, 1.80, '防潮包装', 'CONFIRMED'),
('PK20241201000003', 3, '广州进出口公司', '王五', '13800138003', 3, '广州仓库', '广州市天河区珠江新城', '2024-12-02 08:00:00', '2024-12-02 09:00:00', '食品', 150, 400.00, 3.20, '冷藏运输', 'PENDING');

-- 提货确认示例数据
INSERT INTO `pd_pickup_confirmation` (`appointment_id`, `appointment_code`, `confirm_type`, `confirm_user_id`, `confirm_user_name`, `confirm_time`, `status`, `confirm_remark`, `actual_pickup_time`, `actual_cargo_quantity`, `actual_cargo_weight`, `actual_cargo_volume`, `cargo_status`) VALUES
(2, 'PK20241201000002', 'DRIVER', 1, '司机小王', '2024-12-01 15:30:00', 'CONFIRMED', '货物完好，已装车', '2024-12-01 15:30:00', 200, 300.00, 1.80, 'GOOD'),
(2, 'PK20241201000002', 'CUSTOMER', 2, '客户李四', '2024-12-01 15:35:00', 'CONFIRMED', '确认提货', NULL, NULL, NULL, NULL, NULL);

-- 货物拍照示例数据
INSERT INTO `pd_cargo_photo` (`appointment_id`, `appointment_code`, `photo_type`, `photo_url`, `photo_name`, `photo_size`, `photo_format`, `photographer_id`, `photographer_name`, `shoot_time`, `shoot_location`, `gps_coordinates`, `description`, `damage_level`, `is_processed`, `process_status`) VALUES
(2, 'PK20241201000002', 'PICKUP', '/uploads/cargo/20241201/pickup_001.jpg', '提货照片_001', 1024000, 'JPG', 1, '司机小王', '2024-12-01 15:30:00', '北京仓库', '116.4074,39.9042', '货物装车前照片', 'NONE', 1, 'COMPLETED'),
(2, 'PK20241201000002', 'PICKUP', '/uploads/cargo/20241201/pickup_002.jpg', '提货照片_002', 980000, 'JPG', 1, '司机小王', '2024-12-01 15:32:00', '北京仓库', '116.4074,39.9042', '货物装车后照片', 'NONE', 1, 'COMPLETED');

-- 提货任务示例数据
INSERT INTO `pd_pickup_task` (`task_code`, `appointment_id`, `appointment_code`, `driver_id`, `driver_name`, `driver_phone`, `vehicle_id`, `plate_number`, `status`, `priority`, `assign_time`, `accept_time`, `start_time`, `complete_time`, `task_description`, `pickup_location`, `pickup_address`, `contact_person`, `contact_phone`, `cargo_info`, `special_requirements`, `push_status`, `push_time`, `push_count`) VALUES
('TK20241201000001', 2, 'PK20241201000002', 1, '司机小王', '13900139001', 1, '京A12345', 'COMPLETED', 'HIGH', '2024-12-01 10:00:00', '2024-12-01 10:05:00', '2024-12-01 14:30:00', '2024-12-01 15:35:00', '北京仓库提货任务', '北京仓库', '北京市朝阳区望京SOHO', '李四', '13800138002', '服装', '防潮包装', 'SENT', '2024-12-01 10:00:00', 1),
('TK20241201000002', 1, 'PK20241201000001', 2, '司机小李', '13900139002', 2, '沪B67890', 'ASSIGNED', 'MEDIUM', '2024-12-01 09:30:00', NULL, NULL, NULL, '上海仓库提货任务', '上海仓库', '上海市浦东新区张江高科技园区', '张三', '13800138001', '电子产品', '轻拿轻放', 'SENT', '2024-12-01 09:30:00', 1);
