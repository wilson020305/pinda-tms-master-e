-- 为货物分类表添加图标字段
-- 创建时间: 2025-01-27
-- 描述: 为 cargo_category 表添加 icon 字段，用于存储分类图标样式

-- 检查字段是否存在，如果不存在则添加
-- 注意：MySQL不支持ADD COLUMN IF NOT EXISTS语法，需要手动检查
-- 如果字段已存在，此语句会报错，可以忽略

-- 方法1：直接添加（如果字段已存在会报错，但不影响数据）
ALTER TABLE `cargo_category` 
ADD COLUMN `icon` varchar(50) DEFAULT 'el-icon-folder' COMMENT '分类图标' 
AFTER `status`;

-- 方法2：使用安全的存储过程方式（可选）
/*
DELIMITER $$
CREATE PROCEDURE AddIconColumn()
BEGIN
    DECLARE column_exists INT DEFAULT 0;
    
    SELECT COUNT(*)
    INTO column_exists
    FROM information_schema.columns 
    WHERE table_schema = DATABASE()
    AND table_name = 'cargo_category'
    AND column_name = 'icon';
    
    IF column_exists = 0 THEN
        ALTER TABLE `cargo_category` 
        ADD COLUMN `icon` varchar(50) DEFAULT 'el-icon-folder' COMMENT '分类图标' 
        AFTER `status`;
    END IF;
END$$
DELIMITER ;

CALL AddIconColumn();
DROP PROCEDURE AddIconColumn;
*/

-- 为现有记录设置默认图标（如果图标字段为空）
UPDATE `cargo_category` 
SET `icon` = 'el-icon-folder' 
WHERE `icon` IS NULL OR `icon` = '';

-- 为危险品分类设置特殊图标
UPDATE `cargo_category` 
SET `icon` = 'el-icon-warning' 
WHERE `is_dangerous` = 1 AND (`icon` = 'el-icon-folder' OR `icon` IS NULL);

-- 验证更新结果
SELECT 
    id, 
    name, 
    is_dangerous, 
    icon,
    status
FROM `cargo_category` 
ORDER BY id;
