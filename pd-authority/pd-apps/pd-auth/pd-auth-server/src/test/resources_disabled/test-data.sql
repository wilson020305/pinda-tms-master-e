-- 测试数据初始化脚本
-- 用于单元测试和集成测试

-- 清理现有数据
DELETE FROM pd_auth_user_role;
DELETE FROM pd_auth_role_authority;
DELETE FROM pd_auth_role_org;
DELETE FROM pd_auth_role;
DELETE FROM pd_auth_menu;
DELETE FROM pd_auth_resource;
DELETE FROM pd_auth_user;
DELETE FROM pd_core_org;
DELETE FROM pd_core_station;

-- 插入组织数据
INSERT INTO pd_core_org (id, name, abbreviation, org_type, status, create_time, update_time, create_user, update_user) VALUES
(1, '总公司', '总公司', 1, 1, NOW(), NOW(), 1, 1),
(2, '分公司', '分公司', 2, 1, NOW(), NOW(), 1, 1),
(3, '子公司', '子公司', 3, 1, NOW(), NOW(), 1, 1);

-- 插入岗位数据
INSERT INTO pd_core_station (id, name, org_id, status, create_time, update_time, create_user, update_user) VALUES
(1, '系统管理员', 1, 1, NOW(), NOW(), 1, 1),
(2, '部门经理', 2, 1, NOW(), NOW(), 1, 1),
(3, '普通员工', 3, 1, NOW(), NOW(), 1, 1);

-- 插入用户数据
INSERT INTO pd_auth_user (id, account, name, password, mobile, email, org_id, station_id, status, password_error_num, create_time, update_time, create_user, update_user) VALUES
(1, 'admin', '系统管理员', 'e10adc3949ba59abbe56e057f20f883e', '13800138000', 'admin@example.com', 1, 1, 1, 0, NOW(), NOW(), 1, 1),
(2, 'manager', '部门经理', 'e10adc3949ba59abbe56e057f20f883e', '13800138001', 'manager@example.com', 2, 2, 1, 0, NOW(), NOW(), 1, 1),
(3, 'user', '普通用户', 'e10adc3949ba59abbe56e057f20f883e', '13800138002', 'user@example.com', 3, 3, 1, 0, NOW(), NOW(), 1, 1);

-- 插入角色数据
INSERT INTO pd_auth_role (id, name, code, describe_, status, ds_type, readonly, create_time, update_time, create_user, update_user) VALUES
(1, '超级管理员', 'SUPER_ADMIN', '系统超级管理员，拥有所有权限', 1, 1, 0, NOW(), NOW(), 1, 1),
(2, '管理员', 'ADMIN', '系统管理员，拥有大部分权限', 1, 2, 0, NOW(), NOW(), 1, 1),
(3, '普通用户', 'USER', '普通用户，拥有基本权限', 1, 5, 0, NOW(), NOW(), 1, 1);

-- 插入菜单数据
INSERT INTO pd_auth_menu (id, name, describe_, is_public, path, component, is_enable, sort_value, icon, group_, parent_id, create_time, update_time, create_user, update_user) VALUES
(1, '系统管理', '系统管理模块', 0, '/system', 'Layout', 1, 1, 'system', 'default', NULL, NOW(), NOW(), 1, 1),
(2, '用户管理', '用户管理功能', 0, '/system/user', 'system/user/index', 1, 1, 'user', 'default', 1, NOW(), NOW(), 1, 1),
(3, '角色管理', '角色管理功能', 0, '/system/role', 'system/role/index', 1, 2, 'role', 'default', 1, NOW(), NOW(), 1, 1),
(4, '菜单管理', '菜单管理功能', 0, '/system/menu', 'system/menu/index', 1, 3, 'menu', 'default', 1, NOW(), NOW(), 1, 1),
(5, '组织管理', '组织管理功能', 0, '/system/org', 'system/org/index', 1, 4, 'org', 'default', 1, NOW(), NOW(), 1, 1);

-- 插入资源数据
INSERT INTO pd_auth_resource (id, code, name, method, url, menu_id, describe_, create_time, update_time, create_user, update_user) VALUES
(1, 'system:manage', '系统管理', 'GET', '/system/**', 1, '系统管理模块访问权限', NOW(), NOW(), 1, 1),
(2, 'user:manage', '用户管理', 'POST', '/system/user', 2, '用户管理功能权限', NOW(), NOW(), 1, 1),
(3, 'user:query', '用户查询', 'GET', '/system/user/query', 2, '用户查询权限', NOW(), NOW(), 1, 1),
(4, 'role:manage', '角色管理', 'POST', '/system/role', 3, '角色管理功能权限', NOW(), NOW(), 1, 1),
(5, 'menu:manage', '菜单管理', 'POST', '/system/menu', 4, '菜单管理功能权限', NOW(), NOW(), 1, 1),
(6, 'org:manage', '组织管理', 'POST', '/system/org', 5, '组织管理功能权限', NOW(), NOW(), 1, 1);

-- 插入用户角色关系数据
INSERT INTO pd_auth_user_role (id, user_id, role_id, create_time, update_time, create_user, update_user) VALUES
(1, 1, 1, NOW(), NOW(), 1, 1),
(2, 2, 2, NOW(), NOW(), 1, 1),
(3, 3, 3, NOW(), NOW(), 1, 1);

-- 插入角色权限关系数据
INSERT INTO pd_auth_role_authority (id, role_id, authority_id, authority_type, create_time, update_time, create_user, update_user) VALUES
(1, 1, 1, 'RESOURCE', NOW(), NOW(), 1, 1),
(2, 1, 2, 'RESOURCE', NOW(), NOW(), 1, 1),
(3, 1, 3, 'RESOURCE', NOW(), NOW(), 1, 1),
(4, 1, 4, 'RESOURCE', NOW(), NOW(), 1, 1),
(5, 1, 5, 'RESOURCE', NOW(), NOW(), 1, 1),
(6, 1, 6, 'RESOURCE', NOW(), NOW(), 1, 1),
(7, 2, 1, 'RESOURCE', NOW(), NOW(), 1, 1),
(8, 2, 2, 'RESOURCE', NOW(), NOW(), 1, 1),
(9, 2, 3, 'RESOURCE', NOW(), NOW(), 1, 1),
(10, 3, 1, 'RESOURCE', NOW(), NOW(), 1, 1),
(11, 3, 3, 'RESOURCE', NOW(), NOW(), 1, 1);

-- 插入角色组织关系数据
INSERT INTO pd_auth_role_org (id, role_id, org_id, create_time, update_time, create_user, update_user) VALUES
(1, 1, 1, NOW(), NOW(), 1, 1),
(2, 1, 2, NOW(), NOW(), 1, 1),
(3, 1, 3, NOW(), NOW(), 1, 1),
(4, 2, 2, NOW(), NOW(), 1, 1),
(5, 2, 3, NOW(), NOW(), 1, 1),
(6, 3, 3, NOW(), NOW(), 1, 1);

-- 插入测试用的额外数据
INSERT INTO pd_auth_user (id, account, name, password, mobile, email, org_id, station_id, status, password_error_num, create_time, update_time, create_user, update_user) VALUES
(4, 'testuser1', '测试用户1', 'e10adc3949ba59abbe56e057f20f883e', '13800138003', 'testuser1@example.com', 2, 2, 1, 0, NOW(), NOW(), 1, 1),
(5, 'testuser2', '测试用户2', 'e10adc3949ba59abbe56e057f20f883e', '13800138004', 'testuser2@example.com', 2, 3, 1, 0, NOW(), NOW(), 1, 1),
(6, 'testuser3', '测试用户3', 'e10adc3949ba59abbe56e057f20f883e', '13800138005', 'testuser3@example.com', 3, 3, 1, 0, NOW(), NOW(), 1, 1);

-- 插入测试用的额外角色
INSERT INTO pd_auth_role (id, name, code, describe_, status, ds_type, readonly, create_time, update_time, create_user, update_user) VALUES
(4, '测试角色1', 'TEST_ROLE_1', '测试角色1描述', 1, 3, 0, NOW(), NOW(), 1, 1),
(5, '测试角色2', 'TEST_ROLE_2', '测试角色2描述', 1, 4, 0, NOW(), NOW(), 1, 1);

-- 插入测试用的额外菜单
INSERT INTO pd_auth_menu (id, name, describe_, is_public, path, component, is_enable, sort_value, icon, group_, parent_id, create_time, update_time, create_user, update_user) VALUES
(6, '测试菜单1', '测试菜单1描述', 0, '/test/menu1', 'test/menu1/index', 1, 10, 'test1', 'test', NULL, NOW(), NOW(), 1, 1),
(7, '测试菜单2', '测试菜单2描述', 0, '/test/menu2', 'test/menu2/index', 1, 20, 'test2', 'test', 6, NOW(), NOW(), 1, 1);

-- 插入测试用的额外资源
INSERT INTO pd_auth_resource (id, code, name, method, url, menu_id, describe_, create_time, update_time, create_user, update_user) VALUES
(7, 'test:menu1', '测试菜单1', 'GET', '/test/menu1', 6, '测试菜单1访问权限', NOW(), NOW(), 1, 1),
(8, 'test:menu2', '测试菜单2', 'GET', '/test/menu2', 7, '测试菜单2访问权限', NOW(), NOW(), 1, 1);

-- 设置序列值（如果使用序列）
-- SELECT setval('pd_auth_user_id_seq', (SELECT MAX(id) FROM pd_auth_user));
-- SELECT setval('pd_auth_role_id_seq', (SELECT MAX(id) FROM pd_auth_role));
-- SELECT setval('pd_auth_menu_id_seq', (SELECT MAX(id) FROM pd_auth_menu));
-- SELECT setval('pd_auth_resource_id_seq', (SELECT MAX(id) FROM pd_auth_resource);
-- SELECT setval('pd_core_org_id_seq', (SELECT MAX(id) FROM pd_core_org);
-- SELECT setval('pd_core_station_id_seq', (SELECT MAX(id) FROM pd_core_station);

