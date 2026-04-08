-- 运输资源管理模块数据库脚本

-- 车队管理表
CREATE TABLE `pd_fleet` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fleet_name` varchar(100) NOT NULL COMMENT '车队名称',
  `fleet_code` varchar(50) NOT NULL COMMENT '车队编码',
  `fleet_type` varchar(20) NOT NULL COMMENT '车队类型：OWN-自有车队，CONTRACT-合同车队',
  `manager_name` varchar(50) DEFAULT NULL COMMENT '负责人姓名',
  `manager_phone` varchar(20) DEFAULT NULL COMMENT '负责人电话',
  `address` varchar(200) DEFAULT NULL COMMENT '车队地址',
  `status` varchar(20) NOT NULL DEFAULT 'ACTIVE' COMMENT '车队状态：ACTIVE-正常，INACTIVE-停用',
  `vehicle_count` int(11) DEFAULT 0 COMMENT '车辆数量',
  `driver_count` int(11) DEFAULT 0 COMMENT '司机数量',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_fleet_code` (`fleet_code`),
  KEY `idx_fleet_type` (`fleet_type`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='车队管理表';

-- 车辆档案表
CREATE TABLE `pd_vehicle` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `plate_number` varchar(20) NOT NULL COMMENT '车牌号',
  `vehicle_type` varchar(50) NOT NULL COMMENT '车辆类型',
  `brand_model` varchar(100) DEFAULT NULL COMMENT '品牌型号',
  `load_capacity` decimal(10,2) NOT NULL COMMENT '载重量(吨)',
  `volume` decimal(10,2) NOT NULL COMMENT '容积(立方米)',
  `length` decimal(8,2) DEFAULT NULL COMMENT '车长(米)',
  `width` decimal(8,2) DEFAULT NULL COMMENT '车宽(米)',
  `height` decimal(8,2) DEFAULT NULL COMMENT '车高(米)',
  `axle_count` int(11) DEFAULT NULL COMMENT '轴数',
  `engine_number` varchar(50) DEFAULT NULL COMMENT '发动机号',
  `frame_number` varchar(50) DEFAULT NULL COMMENT '车架号',
  `purchase_date` date DEFAULT NULL COMMENT '购买日期',
  `insurance_expiry_date` date DEFAULT NULL COMMENT '保险到期日期',
  `inspection_expiry_date` date DEFAULT NULL COMMENT '年检到期日期',
  `status` varchar(20) NOT NULL DEFAULT 'AVAILABLE' COMMENT '车辆状态：AVAILABLE-可用，MAINTENANCE-维修中，DISABLED-停用',
  `fleet_id` bigint(20) DEFAULT NULL COMMENT '所属车队ID',
  `current_driver_id` bigint(20) DEFAULT NULL COMMENT '当前司机ID',
  `gps_device_id` varchar(50) DEFAULT NULL COMMENT 'GPS设备ID',
  `temperature_device_id` varchar(50) DEFAULT NULL COMMENT '温控设备ID',
  `weighing_device_id` varchar(50) DEFAULT NULL COMMENT '称重设备ID',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_plate_number` (`plate_number`),
  KEY `idx_fleet_id` (`fleet_id`),
  KEY `idx_status` (`status`),
  KEY `idx_vehicle_type` (`vehicle_type`),
  KEY `idx_current_driver_id` (`current_driver_id`),
  CONSTRAINT `fk_vehicle_fleet` FOREIGN KEY (`fleet_id`) REFERENCES `pd_fleet` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='车辆档案表';

-- 司机档案表
CREATE TABLE `pd_driver` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '司机姓名',
  `id_number` varchar(18) NOT NULL COMMENT '身份证号',
  `driver_license_number` varchar(50) NOT NULL COMMENT '驾驶证号',
  `driver_license_type` varchar(20) NOT NULL COMMENT '驾驶证类型',
  `driver_license_issue_date` date DEFAULT NULL COMMENT '驾驶证发证日期',
  `driver_license_expiry_date` date DEFAULT NULL COMMENT '驾驶证到期日期',
  `qualification_number` varchar(50) DEFAULT NULL COMMENT '从业资格证号',
  `qualification_expiry_date` date DEFAULT NULL COMMENT '从业资格证到期日期',
  `phone` varchar(11) NOT NULL COMMENT '手机号码',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `gender` varchar(10) DEFAULT NULL COMMENT '性别：MALE-男，FEMALE-女',
  `birth_date` date DEFAULT NULL COMMENT '出生日期',
  `address` varchar(200) DEFAULT NULL COMMENT '家庭住址',
  `emergency_contact` varchar(50) DEFAULT NULL COMMENT '紧急联系人',
  `emergency_phone` varchar(11) DEFAULT NULL COMMENT '紧急联系人电话',
  `hire_date` date DEFAULT NULL COMMENT '入职日期',
  `status` varchar(20) NOT NULL DEFAULT 'ACTIVE' COMMENT '司机状态：ACTIVE-在职，INACTIVE-离职，SUSPENDED-停职',
  `fleet_id` bigint(20) DEFAULT NULL COMMENT '所属车队ID',
  `current_vehicle_id` bigint(20) DEFAULT NULL COMMENT '当前车辆ID',
  `driving_experience` int(11) DEFAULT NULL COMMENT '驾驶经验(年)',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_id_number` (`id_number`),
  UNIQUE KEY `uk_driver_license_number` (`driver_license_number`),
  UNIQUE KEY `uk_phone` (`phone`),
  KEY `idx_fleet_id` (`fleet_id`),
  KEY `idx_status` (`status`),
  KEY `idx_current_vehicle_id` (`current_vehicle_id`),
  CONSTRAINT `fk_driver_fleet` FOREIGN KEY (`fleet_id`) REFERENCES `pd_fleet` (`id`) ON DELETE SET NULL,
  CONSTRAINT `fk_driver_vehicle` FOREIGN KEY (`current_vehicle_id`) REFERENCES `pd_vehicle` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='司机档案表';

-- 设备管理表
CREATE TABLE `pd_device` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `device_code` varchar(50) NOT NULL COMMENT '设备编号',
  `device_name` varchar(100) NOT NULL COMMENT '设备名称',
  `device_type` varchar(20) NOT NULL COMMENT '设备类型：GPS-GPS设备，TEMPERATURE-温控设备，WEIGHING-称重设备',
  `model` varchar(100) DEFAULT NULL COMMENT '设备型号',
  `brand` varchar(50) DEFAULT NULL COMMENT '设备品牌',
  `serial_number` varchar(100) DEFAULT NULL COMMENT '设备序列号',
  `install_location` varchar(200) DEFAULT NULL COMMENT '安装位置',
  `install_date` date DEFAULT NULL COMMENT '安装日期',
  `warranty_months` int(11) DEFAULT NULL COMMENT '保修期(月)',
  `status` varchar(20) NOT NULL DEFAULT 'NORMAL' COMMENT '设备状态：NORMAL-正常，FAULT-故障，MAINTENANCE-维修中，RETIRED-报废',
  `vehicle_id` bigint(20) DEFAULT NULL COMMENT '所属车辆ID',
  `last_maintenance_date` date DEFAULT NULL COMMENT '最后维护日期',
  `next_maintenance_date` date DEFAULT NULL COMMENT '下次维护日期',
  `parameters` text DEFAULT NULL COMMENT '设备参数(JSON格式)',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_device_code` (`device_code`),
  KEY `idx_device_type` (`device_type`),
  KEY `idx_status` (`status`),
  KEY `idx_vehicle_id` (`vehicle_id`),
  CONSTRAINT `fk_device_vehicle` FOREIGN KEY (`vehicle_id`) REFERENCES `pd_vehicle` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备管理表';

-- 插入示例数据

-- 插入车队数据
INSERT INTO `pd_fleet` (`fleet_name`, `fleet_code`, `fleet_type`, `manager_name`, `manager_phone`, `address`, `status`, `vehicle_count`, `driver_count`, `remark`) VALUES
('北京车队', 'BJ001', 'OWN', '张三', '13800138001', '北京市朝阳区物流园区A区', 'ACTIVE', 0, 0, '北京地区自有车队'),
('上海车队', 'SH001', 'OWN', '李四', '13800138002', '上海市浦东新区物流园区B区', 'ACTIVE', 0, 0, '上海地区自有车队'),
('广州车队', 'GZ001', 'CONTRACT', '王五', '13800138003', '广州市白云区物流园区C区', 'ACTIVE', 0, 0, '广州地区合同车队');

-- 插入车辆数据
INSERT INTO `pd_vehicle` (`plate_number`, `vehicle_type`, `brand_model`, `load_capacity`, `volume`, `length`, `width`, `height`, `axle_count`, `engine_number`, `frame_number`, `purchase_date`, `insurance_expiry_date`, `inspection_expiry_date`, `status`, `fleet_id`, `remark`) VALUES
('京A12345', '厢式货车', '东风天锦KR', 8.00, 32.00, 9.60, 2.55, 2.80, 2, 'ENG001', 'FRM001', '2023-01-15', '2024-12-31', '2024-06-30', 'AVAILABLE', 1, '8吨厢式货车'),
('京A67890', '冷藏车', '福田欧马可S3', 5.00, 20.00, 7.20, 2.40, 2.60, 2, 'ENG002', 'FRM002', '2023-03-20', '2024-12-31', '2024-08-15', 'AVAILABLE', 1, '5吨冷藏车'),
('沪B12345', '平板车', '解放J6F', 12.00, 45.00, 12.00, 2.55, 2.80, 3, 'ENG003', 'FRM003', '2023-02-10', '2024-11-30', '2024-05-20', 'AVAILABLE', 2, '12吨平板车'),
('粤A12345', '高栏车', '重汽豪沃T7H', 15.00, 60.00, 13.75, 2.55, 2.80, 3, 'ENG004', 'FRM004', '2023-04-05', '2024-10-31', '2024-07-10', 'MAINTENANCE', 3, '15吨高栏车');

-- 插入司机数据
INSERT INTO `pd_driver` (`name`, `id_number`, `driver_license_number`, `driver_license_type`, `driver_license_issue_date`, `driver_license_expiry_date`, `qualification_number`, `qualification_expiry_date`, `phone`, `email`, `gender`, `birth_date`, `address`, `emergency_contact`, `emergency_phone`, `hire_date`, `status`, `fleet_id`, `driving_experience`, `remark`) VALUES
('赵六', '110101199001011234', 'DL001', 'A2', '2015-06-15', '2025-06-15', 'QZ001', '2025-12-31', '13900139001', 'zhaoliu@example.com', 'MALE', '1990-01-01', '北京市朝阳区建国路88号', '赵七', '13900139002', '2023-01-01', 'ACTIVE', 1, 8, '经验丰富的司机'),
('钱七', '310101199002022345', 'DL002', 'A2', '2016-08-20', '2026-08-20', 'QZ002', '2025-12-31', '13900139003', 'qianqi@example.com', 'MALE', '1990-02-02', '上海市浦东新区张江路123号', '钱八', '13900139004', '2023-02-01', 'ACTIVE', 2, 6, '技术熟练的司机'),
('孙八', '440101199003033456', 'DL003', 'A2', '2017-10-10', '2027-10-10', 'QZ003', '2025-12-31', '13900139005', 'sunba@example.com', 'MALE', '1990-03-03', '广州市白云区机场路456号', '孙九', '13900139006', '2023-03-01', 'ACTIVE', 3, 5, '年轻有为的司机');

-- 插入设备数据
INSERT INTO `pd_device` (`device_code`, `device_name`, `device_type`, `model`, `brand`, `serial_number`, `install_location`, `install_date`, `warranty_months`, `status`, `vehicle_id`, `parameters`, `remark`) VALUES
('GPS001', 'GPS定位设备', 'GPS', 'GT06N', '华强北', 'GPS001SN', '驾驶室顶部', '2023-01-20', 24, 'NORMAL', 1, '{"frequency":"1分钟","accuracy":"5米"}', 'GPS定位设备'),
('TEMP001', '温度监控设备', 'TEMPERATURE', 'TEMP-2000', '海尔', 'TEMP001SN', '车厢内部', '2023-03-25', 12, 'NORMAL', 2, '{"range":"-20~60℃","accuracy":"±0.5℃"}', '温度监控设备'),
('WEIGH001', '称重设备', 'WEIGHING', 'WT-5000', '梅特勒', 'WEIGH001SN', '车厢底部', '2023-02-15', 36, 'NORMAL', 3, '{"capacity":"20吨","accuracy":"±0.1%"}', '称重设备'),
('GPS002', 'GPS定位设备', 'GPS', 'GT06N', '华强北', 'GPS002SN', '驾驶室顶部', '2023-04-10', 24, 'NORMAL', 4, '{"frequency":"1分钟","accuracy":"5米"}', 'GPS定位设备');
