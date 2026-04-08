package com.itheima.pinda.enums;

/**
 * 货物类型状态枚举
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
public enum CargoTypeStatusEnum {

    /**
     * 启用
     */
    ENABLED("ENABLED", "启用"),

    /**
     * 禁用
     */
    DISABLED("DISABLED", "禁用"),

    /**
     * 已删除
     */
    DELETED("DELETED", "已删除");

    private final String code;
    private final String description;

    CargoTypeStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据编码获取枚举
     *
     * @param code 状态编码
     * @return 对应的枚举值
     */
    public static CargoTypeStatusEnum getByCode(String code) {
        for (CargoTypeStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为有效状态
     *
     * @param code 状态编码
     * @return 是否为有效状态
     */
    public static boolean isValidStatus(String code) {
        return getByCode(code) != null && !DELETED.getCode().equals(code);
    }
}
