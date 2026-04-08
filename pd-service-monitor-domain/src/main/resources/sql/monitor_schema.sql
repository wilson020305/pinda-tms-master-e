-- 系统监控模块数据库脚本

-- 系统告警表
CREATE TABLE pd_system_alert (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    alert_code VARCHAR(50) NOT NULL COMMENT '告警编码',
    alert_name VARCHAR(100) NOT NULL COMMENT '告警名称',
    alert_type VARCHAR(50) NOT NULL COMMENT '告警类型',
    alert_level TINYINT NOT NULL COMMENT '告警级别：1-低，2-中，3-高，4-紧急',
    alert_source VARCHAR(50) NOT NULL COMMENT '告警来源',
    alert_content TEXT NOT NULL COMMENT '告警内容',
    alert_detail TEXT COMMENT '告警详情',
    status TINYINT DEFAULT 1 COMMENT '告警状态：1-未处理，2-处理中，3-已处理，4-已忽略',
    handler VARCHAR(50) COMMENT '处理人',
    handle_time DATETIME COMMENT '处理时间',
    handle_result TEXT COMMENT '处理结果',
    notify_status TINYINT DEFAULT 1 COMMENT '通知状态：1-未通知，2-已通知',
    notify_type VARCHAR(20) COMMENT '通知方式：EMAIL,SMS,DINGTALK,WECHAT',
    notify_time DATETIME COMMENT '通知时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_alert_code (alert_code),
    INDEX idx_alert_type (alert_type),
    INDEX idx_alert_level (alert_level),
    INDEX idx_status (status),
    INDEX idx_create_time (create_time)
) COMMENT='系统告警表';

-- 系统日志表
CREATE TABLE pd_system_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    log_code VARCHAR(50) NOT NULL COMMENT '日志编码',
    log_type VARCHAR(20) NOT NULL COMMENT '日志类型：LOGIN,OPERATION,ERROR,SYSTEM',
    log_level VARCHAR(10) NOT NULL COMMENT '日志级别：DEBUG,INFO,WARN,ERROR',
    module_name VARCHAR(50) COMMENT '模块名称',
    operation_type VARCHAR(50) COMMENT '操作类型',
    operation_desc VARCHAR(200) COMMENT '操作描述',
    operator VARCHAR(50) COMMENT '操作用户',
    user_ip VARCHAR(50) COMMENT '用户IP',
    request_url VARCHAR(500) COMMENT '请求URL',
    request_method VARCHAR(10) COMMENT '请求方法',
    request_params TEXT COMMENT '请求参数',
    response_result TEXT COMMENT '响应结果',
    execution_time BIGINT COMMENT '执行时间（毫秒）',
    exception_info TEXT COMMENT '异常信息',
    user_agent VARCHAR(500) COMMENT '用户代理',
    session_id VARCHAR(100) COMMENT '会话ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_log_code (log_code),
    INDEX idx_log_type (log_type),
    INDEX idx_log_level (log_level),
    INDEX idx_operator (operator),
    INDEX idx_module_name (module_name),
    INDEX idx_create_time (create_time)
) COMMENT='系统日志表';

-- 系统指标表
CREATE TABLE pd_system_metrics (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    metrics_code VARCHAR(50) NOT NULL COMMENT '指标编码',
    metrics_name VARCHAR(100) NOT NULL COMMENT '指标名称',
    metrics_type VARCHAR(20) NOT NULL COMMENT '指标类型：CPU,MEMORY,DISK,NETWORK,APPLICATION',
    metrics_value DOUBLE NOT NULL COMMENT '指标值',
    unit VARCHAR(20) COMMENT '指标单位',
    threshold_max DOUBLE COMMENT '阈值上限',
    threshold_min DOUBLE COMMENT '阈值下限',
    alert_status TINYINT DEFAULT 1 COMMENT '告警状态：1-正常，2-警告，3-严重',
    service_name VARCHAR(50) COMMENT '服务名称',
    instance_id VARCHAR(100) COMMENT '实例ID',
    collect_time DATETIME NOT NULL COMMENT '采集时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_metrics_code (metrics_code),
    INDEX idx_metrics_type (metrics_type),
    INDEX idx_service_name (service_name),
    INDEX idx_alert_status (alert_status),
    INDEX idx_collect_time (collect_time)
) COMMENT='系统指标表';

-- 插入示例数据

-- 系统告警示例数据
INSERT INTO pd_system_alert (alert_code, alert_name, alert_type, alert_level, alert_source, alert_content, alert_detail, status, create_time) VALUES
('ALERT_001', 'CPU使用率过高', 'SYSTEM', 3, 'SYSTEM_MONITOR', 'CPU使用率超过80%', '当前CPU使用率为85%，建议检查系统负载', 1, NOW()),
('ALERT_002', '内存使用率过高', 'SYSTEM', 3, 'SYSTEM_MONITOR', '内存使用率超过90%', '当前内存使用率为92%，建议清理内存或扩容', 1, NOW()),
('ALERT_003', '磁盘空间不足', 'SYSTEM', 2, 'SYSTEM_MONITOR', '磁盘空间使用率超过85%', '当前磁盘使用率为87%，建议清理临时文件', 1, NOW()),
('ALERT_004', '数据库连接异常', 'DATABASE', 4, 'DATABASE_MONITOR', '数据库连接池耗尽', '当前活跃连接数为100，已达到最大连接数', 1, NOW()),
('ALERT_005', '服务响应超时', 'APPLICATION', 3, 'APPLICATION_MONITOR', '订单服务响应时间超过5秒', '平均响应时间为6.2秒，超过阈值5秒', 1, NOW());

-- 系统日志示例数据
INSERT INTO pd_system_log (log_code, log_type, log_level, module_name, operation_type, operation_desc, operator, user_ip, request_url, request_method, execution_time, create_time) VALUES
('LOG_001', 'LOGIN', 'INFO', 'AUTH', 'LOGIN', '用户登录', 'admin', '192.168.1.100', '/api/auth/login', 'POST', 150, NOW()),
('LOG_002', 'OPERATION', 'INFO', 'ORDER', 'CREATE', '创建订单', 'user001', '192.168.1.101', '/api/order/create', 'POST', 300, NOW()),
('LOG_003', 'ERROR', 'ERROR', 'PAYMENT', 'PAY', '支付失败', 'user002', '192.168.1.102', '/api/payment/pay', 'POST', 500, NOW()),
('LOG_004', 'SYSTEM', 'WARN', 'SYSTEM', 'STARTUP', '系统启动', 'SYSTEM', '127.0.0.1', '/api/system/startup', 'POST', 2000, NOW()),
('LOG_005', 'OPERATION', 'INFO', 'USER', 'UPDATE', '更新用户信息', 'admin', '192.168.1.100', '/api/user/update', 'PUT', 250, NOW());

-- 系统指标示例数据
INSERT INTO pd_system_metrics (metrics_code, metrics_name, metrics_type, metrics_value, unit, threshold_max, threshold_min, alert_status, service_name, instance_id, collect_time, create_time) VALUES
('CPU_USAGE', 'CPU使用率', 'CPU', 75.5, '%', 80.0, 0.0, 1, 'pd-aggregation', 'instance-001', NOW(), NOW()),
('MEMORY_USAGE', '内存使用率', 'MEMORY', 82.3, '%', 90.0, 0.0, 2, 'pd-aggregation', 'instance-001', NOW(), NOW()),
('DISK_USAGE', '磁盘使用率', 'DISK', 78.9, '%', 85.0, 0.0, 1, 'pd-aggregation', 'instance-001', NOW(), NOW()),
('NETWORK_IN', '网络入流量', 'NETWORK', 1024.5, 'KB/s', 2000.0, 0.0, 1, 'pd-aggregation', 'instance-001', NOW(), NOW()),
('NETWORK_OUT', '网络出流量', 'NETWORK', 512.8, 'KB/s', 2000.0, 0.0, 1, 'pd-aggregation', 'instance-001', NOW(), NOW()),
('APP_RESPONSE_TIME', '应用响应时间', 'APPLICATION', 1200, 'ms', 5000, 0, 1, 'pd-aggregation', 'instance-001', NOW(), NOW()),
('APP_QPS', '应用QPS', 'APPLICATION', 150.5, 'req/s', 500, 0, 1, 'pd-aggregation', 'instance-001', NOW(), NOW());
