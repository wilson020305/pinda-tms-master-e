SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ====================================================================================
-- 1. 角色定义 (Role Definitions)
-- ====================================================================================
INSERT INTO `pd_auth_role` (`id`, `name`, `code`, `describe_`, `status`, `readonly`, `ds_type`, `create_user`, `create_time`) VALUES 
(1001, '普通业务用户', 'business_user', '运营/客服人员：负责订单录入、调度、回单等日常执行工作', 1, 0, 'SELF', 0, NOW()),
(1002, '业务管理员', 'business_admin', '运营主管/调度负责人：负责审核、运价、报表等核心管控工作', 1, 0, 'THIS_LEVEL_CHILDREN', 0, NOW()),
(1003, '系统管理员', 'system_admin', 'IT运维/系统负责人：负责系统配置、用户角色、日志等运维工作', 1, 0, 'ALL', 0, NOW()),
(1004, '普通用户', 'customer_user', '客户/普通下单用户：负责下单、查看订单轨迹等', 1, 0, 'SELF', 0, NOW())
ON DUPLICATE KEY UPDATE name=VALUES(name), describe_=VALUES(describe_), ds_type=VALUES(ds_type);

-- ====================================================================================
-- 2. 资源定义 (Resource Definitions - Ensure they exist)
-- ====================================================================================
-- 注意：这里假设资源可能不存在，使用 INSERT IGNORE 补充。ID 使用随机大数避免冲突。
-- 实际生产环境应使用统一的 ID 生成器。

DELIMITER $$
DROP PROCEDURE IF EXISTS `proc_init_resource`$$
CREATE PROCEDURE `proc_init_resource`(IN `p_code` VARCHAR(150), IN `p_name` VARCHAR(150), IN `p_menu_id` BIGINT)
BEGIN
    DECLARE v_count INT;
    SELECT COUNT(*) INTO v_count FROM `pd_auth_resource` WHERE `code` = p_code;
    IF v_count = 0 THEN
        INSERT INTO `pd_auth_resource` (`id`, `code`, `name`, `menu_id`, `method`, `url`, `describe_`) 
        VALUES (FLOOR(RAND() * 100000000000000000) + 800000000000000000, p_code, p_name, p_menu_id, 'GET', '', p_name);
    END IF;
END$$
DELIMITER ;

-- 订单管理
CALL proc_init_resource('order:view', '订单查看', 0);
CALL proc_init_resource('order:create', '订单创建', 0);
CALL proc_init_resource('order:update', '订单修改', 0);
CALL proc_init_resource('order:delete', '订单删除', 0);
CALL proc_init_resource('order:assign', '订单分配', 0);
CALL proc_init_resource('order:dispatch:confirm', '调度确认', 0);
CALL proc_init_resource('order:receipt:register', '回单登记', 0);
CALL proc_init_resource('order:freight:input', '费用录入', 0);

-- 客户管理
CALL proc_init_resource('customer:view', '客户查看', 0);
CALL proc_init_resource('customer:create', '客户创建', 0);
CALL proc_init_resource('customer:update', '客户修改', 0);
CALL proc_init_resource('customer:delete', '客户删除', 0);
CALL proc_init_resource('customer:review:submit', '客户审核提交', 0);
CALL proc_init_resource('customer:review:approve', '客户审核通过', 0);

-- 运输管理
CALL proc_init_resource('transport:dispatch:view', '调度管理查看', 0);
CALL proc_init_resource('transport:tracking:view', '在途跟踪查看', 0);
CALL proc_init_resource('transport:geofence:view', '地理围栏查看', 0);
CALL proc_init_resource('transport:exception:handle', '异常处理', 0);

-- 计费管理
CALL proc_init_resource('billing:calculation:view', '费用计算查看', 0);
CALL proc_init_resource('billing:reconciliation:view', '对账管理查看', 0);
CALL proc_init_resource('billing:payable:view', '应付账款查看', 0);
CALL proc_init_resource('billing:payable:approval', '付款审批', 0);

-- 运单管理
CALL proc_init_resource('waybill:view', '运单查看', 0);
CALL proc_init_resource('waybill:print', '运单打印', 0);

-- 报表与价格
CALL proc_init_resource('report:view', '报表查看', 0);
CALL proc_init_resource('report:export', '报表导出', 0);
CALL proc_init_resource('pricing:rate:manage', '运价管理', 0);
CALL proc_init_resource('pricing:cargo:template:manage', '货物模板管理', 0);

-- 系统管理
CALL proc_init_resource('system:user:manage', '用户管理', 0);
CALL proc_init_resource('system:role:manage', '角色管理', 0);
CALL proc_init_resource('system:permission:manage', '权限管理', 0);
CALL proc_init_resource('system:dict:manage', '字典管理', 0);
CALL proc_init_resource('system:param:manage', '参数管理', 0);
CALL proc_init_resource('system:log:view', '日志查看', 0);
CALL proc_init_resource('system:data:fix', '数据修复', 0);

DROP PROCEDURE IF EXISTS `proc_init_resource`;

-- ====================================================================================
-- 3. 角色-资源授权 (Role-Resource Authorization)
-- ====================================================================================

-- 清除旧的资源权限
DELETE FROM `pd_auth_role_authority` WHERE `role_id` IN (1001, 1002, 1003, 1004) AND `authority_type` = 'RESOURCE';

-- 定义授权过程
DELIMITER $$
DROP PROCEDURE IF EXISTS `proc_grant_permission`$$
CREATE PROCEDURE `proc_grant_permission`(IN `p_role_id` BIGINT, IN `p_code_pattern` VARCHAR(255))
BEGIN
    INSERT INTO `pd_auth_role_authority` (`id`, `authority_id`, `authority_type`, `role_id`, `create_time`, `create_user`)
    SELECT 
        FLOOR(RAND() * 100000000000000000) + 900000000000000000, -- 随机ID
        id, 
        'RESOURCE', 
        p_role_id, 
        NOW(), 
        0
    FROM `pd_auth_resource`
    WHERE `code` = p_code_pattern OR `code` LIKE CONCAT(p_code_pattern, '%'); -- 支持精确或前缀匹配
END$$
DELIMITER ;

-- --------------------------------------------------------
-- 3.1 普通业务用户 (business_user) - 1001
-- --------------------------------------------------------
-- 订单: 查看,创建,修改,分配,调度确认,回单登记,费用录入
CALL proc_grant_permission(1001, 'order:view');
CALL proc_grant_permission(1001, 'order:create');
CALL proc_grant_permission(1001, 'order:update');
CALL proc_grant_permission(1001, 'order:assign');
CALL proc_grant_permission(1001, 'order:dispatch:confirm');
CALL proc_grant_permission(1001, 'order:receipt:register');
CALL proc_grant_permission(1001, 'order:freight:input');
-- 客户: 查看,创建,修改,审核提交
CALL proc_grant_permission(1001, 'customer:view');
CALL proc_grant_permission(1001, 'customer:create');
CALL proc_grant_permission(1001, 'customer:update');
CALL proc_grant_permission(1001, 'customer:review:submit');
-- 运输: 调度查看, 轨迹查看
CALL proc_grant_permission(1001, 'transport:dispatch:view');
CALL proc_grant_permission(1001, 'transport:tracking:view');
-- 运单: 查看
CALL proc_grant_permission(1001, 'waybill:view');
-- 计费: 计算, 对账, 应付
CALL proc_grant_permission(1001, 'billing:calculation:view');
CALL proc_grant_permission(1001, 'billing:payable:view');

-- --------------------------------------------------------
-- 3.2 业务管理员 (business_admin) - 1002
-- --------------------------------------------------------
-- 订单: 查看,修改,分配,调度确认,回单登记,费用录入
CALL proc_grant_permission(1002, 'order:view');
CALL proc_grant_permission(1002, 'order:update');
CALL proc_grant_permission(1002, 'order:assign');
CALL proc_grant_permission(1002, 'order:dispatch:confirm');
CALL proc_grant_permission(1002, 'order:receipt:register');
CALL proc_grant_permission(1002, 'order:freight:input');
-- 客户: 查看,修改,审核通过
CALL proc_grant_permission(1002, 'customer:view');
CALL proc_grant_permission(1002, 'customer:update');
CALL proc_grant_permission(1002, 'customer:review:approve');
-- 运输: 调度查看, 轨迹查看, 异常处理
CALL proc_grant_permission(1002, 'transport:dispatch:view');
CALL proc_grant_permission(1002, 'transport:tracking:view');
CALL proc_grant_permission(1002, 'transport:exception:handle');
-- 价格: 运价管理, 模板管理
CALL proc_grant_permission(1002, 'pricing:rate:manage');
CALL proc_grant_permission(1002, 'pricing:cargo:template:manage');
-- 报表: 查看, 导出
CALL proc_grant_permission(1002, 'report:view');
CALL proc_grant_permission(1002, 'report:export');
-- 计费: 全部
CALL proc_grant_permission(1002, 'billing:calculation:view');
CALL proc_grant_permission(1002, 'billing:reconciliation:view');
CALL proc_grant_permission(1002, 'billing:payable:view');
CALL proc_grant_permission(1002, 'billing:payable:approval');

-- --------------------------------------------------------
-- 3.3 系统管理员 (system_admin) - 1003
-- --------------------------------------------------------
-- 拥有所有 system: 开头的权限
CALL proc_grant_permission(1003, 'system:%');
-- 也拥有所有其他权限 (可选，根据需求)
CALL proc_grant_permission(1003, '%');

-- --------------------------------------------------------
-- 3.4 普通用户 (customer_user) - 1004
-- --------------------------------------------------------
-- 订单: 查看,创建,修改
CALL proc_grant_permission(1004, 'order:view');
CALL proc_grant_permission(1004, 'order:create');
CALL proc_grant_permission(1004, 'order:update');
-- 运输: 轨迹查看
CALL proc_grant_permission(1004, 'transport:tracking:view');
-- 运单: 查看, 打印
CALL proc_grant_permission(1004, 'waybill:view');
CALL proc_grant_permission(1004, 'waybill:print');
-- 计费: 对账查看
CALL proc_grant_permission(1004, 'billing:reconciliation:view');

DROP PROCEDURE IF EXISTS `proc_grant_permission`;

SET FOREIGN_KEY_CHECKS = 1;
