package com.itheima.pinda.enums;

/**
 * 地区级别枚举
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
public enum RegionLevelEnum {

    /**
     * 省份
     */
    PROVINCE(1, "省份"),

    /**
     * 城市
     */
    CITY(2, "城市"),

    /**
     * 区县
     */
    COUNTY(3, "区县");

    private final Integer code;
    private final String description;

    RegionLevelEnum(Integer code, String description) {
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
     * @param code 级别编码
     * @return 对应的枚举值
     */
    public static RegionLevelEnum getByCode(Integer code) {
        for (RegionLevelEnum level : values()) {
            if (level.getCode().equals(code)) {
                return level;
            }
        }
        return null;
    }

    /**
     * 判断是否为有效级别
     *
     * @param code 级别编码
     * @return 是否为有效级别
     */
    public static boolean isValidLevel(Integer code) {
        return getByCode(code) != null;
    }
}
