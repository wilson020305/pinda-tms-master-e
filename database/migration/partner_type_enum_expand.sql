-- 扩展 partner_type 枚举，新增 DRIVER 与 OPERATOR，并更新相关视图/存储过程
-- 请在测试环境验证无误后再执行生产，执行前务必备份
USE pinda_tms;

-- 1) 扩展 pd_partner.partner_type 枚举
ALTER TABLE pd_partner MODIFY partner_type ENUM('CUSTOMER','DRIVER','OPERATOR','SUPPLIER','CARRIER') NOT NULL COMMENT '合作伙伴类型';

-- 2) 扩展 pd_partner_application.partner_type 枚举
ALTER TABLE pd_partner_application MODIFY partner_type ENUM('CUSTOMER','DRIVER','OPERATOR','SUPPLIER','CARRIER') NOT NULL COMMENT '合作伙伴类型';

-- 3) 更新视图 v_partner_detail （增加 DRIVER/OPERATOR 的显示映射，兼容 CARRIER 显示为运营商）
DROP VIEW IF EXISTS v_partner_detail;
CREATE VIEW v_partner_detail AS
SELECT 
    p.id,
    p.partner_code,
    p.partner_name,
    p.partner_type,
    CASE p.partner_type 
        WHEN 'CUSTOMER' THEN '客户'
        WHEN 'DRIVER' THEN '司机'
        WHEN 'OPERATOR' THEN '运营商'
        WHEN 'CARRIER' THEN '运营商'
        WHEN 'SUPPLIER' THEN '供应商'
        ELSE '未知'
    END AS partner_type_text,
    p.business_license,
    p.contact_person,
    p.contact_phone,
    p.contact_email,
    CONCAT(p.province, p.city, p.district, p.address_detail) AS full_address,
    p.business_scope,
    p.status,
    CASE p.status 
        WHEN 'PENDING' THEN '待审核'
        WHEN 'ACTIVE' THEN '正常'
        WHEN 'SUSPENDED' THEN '暂停'
        WHEN 'BLACKLIST' THEN '黑名单'
        WHEN 'CANCELLED' THEN '已注销'
        ELSE '未知'
    END AS status_text,
    p.credit_level,
    p.create_time,
    p.update_time
FROM pd_partner p
WHERE p.is_deleted = 0;

-- 4) 更新存储过程 GeneratePartnerCode，新增 DRIVER/OPERATOR 前缀
DROP PROCEDURE IF EXISTS GeneratePartnerCode;
DELIMITER //
CREATE PROCEDURE GeneratePartnerCode(
    IN partner_type_param VARCHAR(20),
    OUT partner_code_result VARCHAR(50)
)
BEGIN
    DECLARE code_prefix VARCHAR(10);
    DECLARE code_number INT;
    DECLARE formatted_number VARCHAR(10);

    CASE partner_type_param
        WHEN 'CUSTOMER' THEN SET code_prefix = 'CUST';
        WHEN 'DRIVER' THEN SET code_prefix = 'DRIV';
        WHEN 'OPERATOR' THEN SET code_prefix = 'OPER';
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
END //
DELIMITER ;

