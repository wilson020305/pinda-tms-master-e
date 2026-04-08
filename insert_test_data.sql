-- =====================================================
-- TMS系统测试数据插入脚本
-- 生成10条运单和对应的订单数据
-- =====================================================

-- 插入订单数据 (pd_order) - 根据实际表结构
INSERT INTO pd_order (id, order_no, order_type, pickup_type, member_id, 
                     sender_name, sender_phone, sender_address, 
                     receiver_name, receiver_phone, receiver_address,
                     payment_method, payment_status, amount, weight, volume, quantity,
                     cargo_type, cargo_description, status, express_no, create_time, create_user) VALUES
('ORD2025010001', 'PD2025010001', 1, 1, 'M001', 
 '张三', '13800138001', '北京市朝阳区建国门外大街1号国贸大厦A座1201室', 
 '李四', '13800138002', '上海市浦东新区陆家嘴金融贸易区世纪大道88号金茂大厦38楼',
 1, 1, 120.00, 15.50, 0.08, 1,
 '电子产品', 'iPhone 15 Pro手机', 2, 'EX2025010001', NOW() - INTERVAL 2 DAY, 'admin'),

('ORD2025010002', 'PD2025010002', 1, 1, 'M002', 
 '王五', '13800138003', '广东省深圳市南山区科技园南区深南大道10000号腾讯大厦', 
 '赵六', '13800138004', '浙江省杭州市西湖区文三路259号昌地火炬大厦1号楼17层',
 2, 1, 85.00, 8.20, 0.12, 1,
 '服装箱包', '运动鞋一双', 2, 'EX2025010002', NOW() - INTERVAL 1 DAY, 'admin'),

('ORD2025010003', 'PD2025010003', 1, 1, 'M003', 
 '陈七', '13800138005', '江苏省南京市鼓楼区中山路321号现代大厦15楼', 
 '刘八', '13800138006', '湖北省武汉市武昌区中南路99号保利文化广场A座2801室',
 1, 1, 65.00, 12.80, 0.05, 1,
 '图书文具', '教育类图书一套', 1, 'EX2025010003', NOW() - INTERVAL 3 HOUR, 'admin'),

('ORD2025010004', 'PD2025010004', 1, 1, 'M004', 
 '孙九', '13800138007', '四川省成都市锦江区红星路三段1号IFS国际金融中心3号办公楼', 
 '周十', '13800138008', '重庆市渝中区解放碑步行街88号重庆时代广场',
 2, 1, 95.00, 25.60, 0.15, 1,
 '食品饮料', '特产礼品盒', 2, 'EX2025010004', NOW() - INTERVAL 5 HOUR, 'admin'),

('ORD2025010005', 'PD2025010005', 1, 1, 'M005', 
 '吴小明', '13800138009', '山东省青岛市市南区香港中路40号数码港旗舰大厦', 
 '郑小红', '13800138010', '辽宁省大连市中山区人民路15号大连国际贸易大厦',
 1, 1, 180.00, 45.30, 0.25, 1,
 '机械配件', '精密仪器配件', 2, 'EX2025010005', NOW() - INTERVAL 8 HOUR, 'admin'),

('ORD2025010006', 'PD2025010006', 1, 1, 'M006', 
 '钱大海', '13800138011', '河南省郑州市金水区花园路144号信息大厦', 
 '冯小芳', '13800138012', '安徽省合肥市蜀山区长江西路478号松芝万象城',
 2, 1, 75.00, 6.80, 0.06, 1,
 '化妆品', '护肤品套装', 1, 'EX2025010006', NOW() - INTERVAL 12 HOUR, 'admin'),

('ORD2025010007', 'PD2025010007', 1, 1, 'M007', 
 '高建国', '13800138013', '陕西省西安市雁塔区科技路195号世纪颐园', 
 '曹丽娟', '13800138014', '甘肃省兰州市城关区南关十字张掖路1号保利大厦',
 1, 1, 110.00, 18.90, 0.18, 1,
 '家居用品', '家用电器', 2, 'EX2025010007', NOW() - INTERVAL 1 DAY - INTERVAL 6 HOUR, 'admin'),

('ORD2025010008', 'PD2025010008', 1, 1, 'M008', 
 '林志强', '13800138015', '福建省厦门市思明区湖滨南路76号百脑汇科技大厦', 
 '谢美玲', '13800138016', '江西省南昌市东湖区八一大道357号财富广场',
 2, 1, 145.00, 32.40, 0.22, 1,
 '运动器材', '健身器材', 2, 'EX2025010008', NOW() - INTERVAL 2 DAY - INTERVAL 3 HOUR, 'admin'),

('ORD2025010009', 'PD2025010009', 1, 1, 'M009', 
 '袁世凯', '13800138017', '湖南省长沙市芙蓉区五一大道766号中建大厦', 
 '黄小燕', '13800138018', '广西壮族自治区南宁市青秀区民族大道136号华润大厦',
 1, 1, 200.00, 28.70, 0.10, 1,
 '医疗器械', '医疗设备配件', 1, 'EX2025010009', NOW() - INTERVAL 6 HOUR, 'admin'),

('ORD2025010010', 'PD2025010010', 1, 1, 'M010', 
 '马云飞', '13800138019', '云南省昆明市五华区人民中路33号巨龙大厦', 
 '朱小丽', '13800138020', '贵州省贵阳市南明区中华南路109号华联大厦',
 2, 1, 58.00, 9.50, 0.07, 1,
 '工艺礼品', '手工艺品', 2, 'EX2025010010', NOW() - INTERVAL 4 HOUR, 'admin');

-- 插入运单数据 (pd_transport_order)
INSERT INTO pd_transport_order (id, order_id, status, scheduling_status, create_time, create_user, update_user) VALUES
('TO2025010001', 'ORD2025010001', 2, 3, NOW() - INTERVAL 2 DAY, 'admin', 'admin'),
('TO2025010002', 'ORD2025010002', 2, 3, NOW() - INTERVAL 1 DAY, 'admin', 'admin'),
('TO2025010003', 'ORD2025010003', 1, 1, NOW() - INTERVAL 3 HOUR, 'admin', 'admin'),
('TO2025010004', 'ORD2025010004', 3, 3, NOW() - INTERVAL 5 HOUR, 'admin', 'admin'),
('TO2025010005', 'ORD2025010005', 2, 3, NOW() - INTERVAL 8 HOUR, 'admin', 'admin'),
('TO2025010006', 'ORD2025010006', 1, 2, NOW() - INTERVAL 12 HOUR, 'admin', 'admin'),
('TO2025010007', 'ORD2025010007', 3, 3, NOW() - INTERVAL 1 DAY - INTERVAL 6 HOUR, 'admin', 'admin'),
('TO2025010008', 'ORD2025010008', 2, 3, NOW() - INTERVAL 2 DAY - INTERVAL 3 HOUR, 'admin', 'admin'),
('TO2025010009', 'ORD2025010009', 1, 1, NOW() - INTERVAL 6 HOUR, 'admin', 'admin'),
('TO2025010010', 'ORD2025010010', 4, 3, NOW() - INTERVAL 4 HOUR, 'admin', 'admin');

-- 验证数据插入结果
SELECT '=== 订单数据验证 ===' as info;
SELECT COUNT(*) as order_count, 
       SUM(CASE WHEN status = 1 THEN 1 ELSE 0 END) as pending_orders,
       SUM(CASE WHEN status = 2 THEN 1 ELSE 0 END) as in_transit_orders
FROM pd_order WHERE id LIKE 'ORD202501%';

SELECT '=== 运单数据验证 ===' as info;
SELECT COUNT(*) as transport_order_count,
       SUM(CASE WHEN status = 1 THEN 1 ELSE 0 END) as new_orders,
       SUM(CASE WHEN status = 2 THEN 1 ELSE 0 END) as loaded_orders,
       SUM(CASE WHEN status = 3 THEN 1 ELSE 0 END) as arrived_orders,
       SUM(CASE WHEN status = 4 THEN 1 ELSE 0 END) as terminal_orders
FROM pd_transport_order WHERE id LIKE 'TO202501%';

SELECT '=== 最新10条运单详情 ===' as info;
SELECT 
    torder.id as transport_order_id,
    o.order_no,
    o.sender_name,
    o.receiver_name,
    SUBSTRING(o.sender_address, 1, 20) as sender_city,
    SUBSTRING(o.receiver_address, 1, 20) as receiver_city,
    o.cargo_type,
    o.amount,
    CASE torder.status 
        WHEN 1 THEN '新建'
        WHEN 2 THEN '已装车'
        WHEN 3 THEN '到达'
        WHEN 4 THEN '到达终端网点'
    END as transport_status,
    CASE torder.scheduling_status
        WHEN 1 THEN '待调度'
        WHEN 2 THEN '未匹配线路'
        WHEN 3 THEN '已调度'
    END as scheduling_status,
    torder.create_time
FROM pd_transport_order torder
LEFT JOIN pd_order o ON torder.order_id = o.id
WHERE torder.id LIKE 'TO202501%'
ORDER BY torder.create_time DESC;
