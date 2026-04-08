package com.itheima.pinda.enums;

/**
 * 地址类型枚举
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
public enum AddressTypeEnum {

    /**
     * 发货地址
     */
    SENDER(1, "发货地址"),

    /**
     * 收货地址
     */
    RECEIVER(2, "收货地址");

    private final Integer code;
    private final String description;

    AddressTypeEnum(Integer code, String description) {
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
     * @param code 类型编码
     * @return 对应的枚举值
     */
    public static AddressTypeEnum getByCode(Integer code) {
        for (AddressTypeEnum type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }

    /**
     * 判断是否为有效类型
     *
     * @param code 类型编码
     * @return 是否为有效类型
     */
    public static boolean isValidType(Integer code) {
        return getByCode(code) != null;
    }
}
