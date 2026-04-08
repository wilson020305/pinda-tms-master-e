package com.itheima.pinda.enums;

/**
 * 地址状态枚举
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
public enum AddressStatusEnum {

    /**
     * 正常
     */
    NORMAL(1, "正常"),

    /**
     * 禁用
     */
    DISABLED(0, "禁用");

    private final Integer code;
    private final String description;

    AddressStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public Integer getCode() {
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
    public static AddressStatusEnum getByCode(Integer code) {
        for (AddressStatusEnum status : values()) {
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
    public static boolean isValidStatus(Integer code) {
        return getByCode(code) != null;
    }
}
