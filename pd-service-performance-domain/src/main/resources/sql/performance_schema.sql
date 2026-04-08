-- 绩效与报表模块数据库表结构

-- 绩效指标表
CREATE TABLE `pd_performance_metrics` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `metrics_code` varchar(50) NOT NULL COMMENT '绩效指标编码',
  `metrics_name` varchar(100) NOT NULL COMMENT '指标名称',
  `metrics_type` varchar(20) NOT NULL COMMENT '指标类型',
  `dimension` varchar(20) NOT NULL COMMENT '统计维度',
  `object_code` varchar(50) DEFAULT NULL COMMENT '统计对象编码',
  `object_name` varchar(100) DEFAULT NULL COMMENT '统计对象名称',
  `statistics_date` date NOT NULL COMMENT '统计日期',
  `period` varchar(20) NOT NULL COMMENT '统计周期',
  `metrics_value` decimal(15,2) NOT NULL COMMENT '指标值',
  `target_value` decimal(15,2) DEFAULT NULL COMMENT '目标值',
  `completion_rate` decimal(5,2) DEFAULT NULL COMMENT '完成率',
  `unit` varchar(20) DEFAULT NULL COMMENT '单位',
  `weight` decimal(5,2) DEFAULT NULL COMMENT '权重',
  `score` decimal(5,2) DEFAULT NULL COMMENT '评分',
  `grade` varchar(20) DEFAULT NULL COMMENT '等级',
  `statistics_time` datetime DEFAULT NULL COMMENT '统计时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_metrics_code` (`metrics_code`),
  KEY `idx_dimension_object` (`dimension`, `object_code`),
  KEY `idx_statistics_date` (`statistics_date`),
  KEY `idx_metrics_type` (`metrics_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='绩效指标表';

-- 报表模板表
CREATE TABLE `pd_report_template` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `template_code` varchar(50) NOT NULL COMMENT '报表模板编码',
  `template_name` varchar(100) NOT NULL COMMENT '模板名称',
  `template_type` varchar(20) NOT NULL COMMENT '模板类型',
  `report_type` varchar(20) NOT NULL COMMENT '报表类型',
  `description` varchar(500) DEFAULT NULL COMMENT '模板描述',
  `template_file_path` varchar(200) DEFAULT NULL COMMENT '模板文件路径',
  `template_content` text DEFAULT NULL COMMENT '模板内容',
  `data_source_config` text DEFAULT NULL COMMENT '数据源配置',
  `parameter_config` text DEFAULT NULL COMMENT '参数配置',
  `style_config` text DEFAULT NULL COMMENT '样式配置',
  `enabled` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否启用',
  `sort` int(11) DEFAULT '0' COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_template_code` (`template_code`),
  KEY `idx_report_type` (`report_type`),
  KEY `idx_template_type` (`template_type`),
  KEY `idx_enabled` (`enabled`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报表模板表';

-- 报表记录表
CREATE TABLE `pd_report_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `report_record_code` varchar(50) NOT NULL COMMENT '报表记录编码',
  `template_code` varchar(50) NOT NULL COMMENT '报表模板编码',
  `report_name` varchar(100) NOT NULL COMMENT '报表名称',
  `report_type` varchar(20) NOT NULL COMMENT '报表类型',
  `report_format` varchar(20) NOT NULL COMMENT '报表格式',
  `generation_params` text DEFAULT NULL COMMENT '生成参数',
  `report_file_path` varchar(200) DEFAULT NULL COMMENT '报表文件路径',
  `file_size` bigint(20) DEFAULT NULL COMMENT '报表文件大小',
  `generation_status` varchar(20) NOT NULL COMMENT '生成状态',
  `generation_time` datetime DEFAULT NULL COMMENT '生成时间',
  `generation_user` varchar(50) DEFAULT NULL COMMENT '生成人',
  `download_count` int(11) DEFAULT '0' COMMENT '下载次数',
  `last_download_time` datetime DEFAULT NULL COMMENT '最后下载时间',
  `last_download_user` varchar(50) DEFAULT NULL COMMENT '最后下载人',
  `expire_time` datetime DEFAULT NULL COMMENT '过期时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` bigint(20) DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_report_record_code` (`report_record_code`),
  KEY `idx_template_code` (`template_code`),
  KEY `idx_report_type` (`report_type`),
  KEY `idx_generation_status` (`generation_status`),
  KEY `idx_generation_time` (`generation_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报表记录表';

-- 插入示例数据

-- 绩效指标示例数据
INSERT INTO `pd_performance_metrics` (`metrics_code`, `metrics_name`, `metrics_type`, `dimension`, `object_code`, `object_name`, `statistics_date`, `period`, `metrics_value`, `target_value`, `completion_rate`, `unit`, `weight`, `score`, `grade`, `statistics_time`, `remark`) VALUES
('PM20241201001', '日订单完成量', 'ORDER_COUNT', 'DRIVER', 'DR001', '张三', '2024-12-01', 'DAILY', 15.00, 20.00, 75.00, '个', 0.30, 75.00, 'GOOD', '2024-12-01 23:59:59', '司机日订单完成情况'),
('PM20241201002', '日收入', 'REVENUE', 'DRIVER', 'DR001', '张三', '2024-12-01', 'DAILY', 1500.00, 2000.00, 75.00, '元', 0.40, 75.00, 'GOOD', '2024-12-01 23:59:59', '司机日收入情况'),
('PM20241201003', '平均配送时间', 'EFFICIENCY', 'DRIVER', 'DR001', '张三', '2024-12-01', 'DAILY', 2.50, 2.00, 80.00, '小时', 0.30, 80.00, 'EXCELLENT', '2024-12-01 23:59:59', '司机配送效率'),
('PM20241201004', '客户满意度', 'QUALITY', 'DRIVER', 'DR001', '张三', '2024-12-01', 'DAILY', 4.80, 4.50, 106.67, '分', 0.20, 95.00, 'EXCELLENT', '2024-12-01 23:59:59', '司机服务质量'),
('PM20241201005', '车辆利用率', 'EFFICIENCY', 'VEHICLE', 'VH001', '京A12345', '2024-12-01', 'DAILY', 85.00, 90.00, 94.44, '%', 0.50, 85.00, 'GOOD', '2024-12-01 23:59:59', '车辆使用效率'),
('PM20241201006', '车辆维护成本', 'REVENUE', 'VEHICLE', 'VH001', '京A12345', '2024-12-01', 'DAILY', 200.00, 150.00, 75.00, '元', 0.30, 75.00, 'GOOD', '2024-12-01 23:59:59', '车辆维护费用'),
('PM20241201007', '客户订单量', 'ORDER_COUNT', 'CUSTOMER', 'CUST001', '北京科技有限公司', '2024-12-01', 'DAILY', 50.00, 60.00, 83.33, '个', 0.40, 83.00, 'GOOD', '2024-12-01 23:59:59', '客户订单情况'),
('PM20241201008', '客户收入贡献', 'REVENUE', 'CUSTOMER', 'CUST001', '北京科技有限公司', '2024-12-01', 'DAILY', 5000.00, 6000.00, 83.33, '元', 0.60, 83.00, 'GOOD', '2024-12-01 23:59:59', '客户收入贡献');

-- 报表模板示例数据
INSERT INTO `pd_report_template` (`template_code`, `template_name`, `template_type`, `report_type`, `description`, `enabled`, `sort`, `remark`) VALUES
('TPL001', '司机绩效日报', 'EXCEL', 'PERFORMANCE', '司机每日绩效统计报表', 1, 1, '包含订单量、收入、效率等指标'),
('TPL002', '车辆运营月报', 'PDF', 'OPERATION', '车辆月度运营情况报表', 1, 2, '包含车辆利用率、维护成本等指标'),
('TPL003', '客户分析季报', 'CHART', 'CUSTOMER', '客户季度分析图表报表', 1, 3, '包含客户订单量、收入贡献等指标'),
('TPL004', '财务收支年报', 'EXCEL', 'FINANCIAL', '年度财务收支统计报表', 1, 4, '包含收入、支出、利润等指标'),
('TPL005', '运营效率周报', 'PDF', 'OPERATION', '每周运营效率分析报表', 1, 5, '包含各项效率指标分析');

-- 报表记录示例数据
INSERT INTO `pd_report_record` (`report_record_code`, `template_code`, `report_name`, `report_type`, `report_format`, `generation_status`, `generation_time`, `generation_user`, `download_count`, `remark`) VALUES
('RR20241201001', 'TPL001', '司机绩效日报-2024-12-01', 'PERFORMANCE', 'EXCEL', 'COMPLETED', '2024-12-01 08:00:00', 'admin', 5, '每日自动生成的司机绩效报表'),
('RR20241201002', 'TPL002', '车辆运营月报-2024-12', 'OPERATION', 'PDF', 'COMPLETED', '2024-12-01 09:00:00', 'admin', 3, '月度车辆运营情况报表'),
('RR20241201003', 'TPL003', '客户分析季报-2024-Q4', 'CUSTOMER', 'CHART', 'COMPLETED', '2024-12-01 10:00:00', 'admin', 8, '第四季度客户分析图表'),
('RR20241201004', 'TPL004', '财务收支年报-2024', 'FINANCIAL', 'EXCEL', 'PENDING', NULL, NULL, 0, '年度财务收支统计报表'),
('RR20241201005', 'TPL005', '运营效率周报-2024-W48', 'OPERATION', 'PDF', 'PROCESSING', NULL, 'admin', 0, '第48周运营效率分析报表');
