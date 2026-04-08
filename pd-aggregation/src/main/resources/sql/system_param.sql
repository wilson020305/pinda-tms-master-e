CREATE TABLE IF NOT EXISTS `pd_system_param` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `code` varchar(100) NOT NULL,
  `value` text NULL,
  `description` varchar(500) NULL,
  `status` varchar(20) NULL DEFAULT 'ACTIVE',
  `create_user` bigint NULL,
  `update_user` bigint NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_system_param_code` (`code`),
  KEY `idx_system_param_name` (`name`),
  KEY `idx_system_param_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
