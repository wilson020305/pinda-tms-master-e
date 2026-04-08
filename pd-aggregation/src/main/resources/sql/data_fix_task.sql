CREATE TABLE IF NOT EXISTS `pd_data_fix_task` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `task_code` varchar(50) NOT NULL,
  `type` varchar(50) NOT NULL,
  `business_key` varchar(100) NULL,
  `description` varchar(500) NULL,
  `payload` text NULL,
  `status` varchar(20) NULL DEFAULT 'PENDING',
  `result` text NULL,
  `operator_id` bigint NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_data_fix_task_code` (`task_code`),
  KEY `idx_data_fix_task_type` (`type`),
  KEY `idx_data_fix_task_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
