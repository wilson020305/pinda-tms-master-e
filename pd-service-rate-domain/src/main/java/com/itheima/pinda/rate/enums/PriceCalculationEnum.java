package com.itheima.pinda.rate.enums;

/**
 * 价格计算相关枚举类
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
public class PriceCalculationEnum {

    /**
     * 计算状态枚举
     */
    public enum CalculationStatus {
        SUCCESS("SUCCESS", "计算成功"),
        FAILED("FAILED", "计算失败"),
        PROCESSING("PROCESSING", "计算中"),
        PENDING("PENDING", "等待计算");

        private final String code;
        private final String description;

        CalculationStatus(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 客户等级枚举
     */
    public enum CustomerLevel {
        NORMAL(1, "普通客户"),
        VIP(2, "VIP客户"),
        ENTERPRISE(3, "企业客户");

        private final Integer code;
        private final String description;

        CustomerLevel(Integer code, String description) {
            this.code = code;
            this.description = description;
        }

        public Integer getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 加急等级枚举
     */
    public enum UrgentLevel {
        NORMAL(0, "普通"),
        URGENT(1, "加急"),
        VERY_URGENT(2, "紧急加急"),
        EXTREME_URGENT(3, "特急");

        private final Integer code;
        private final String description;

        UrgentLevel(Integer code, String description) {
            this.code = code;
            this.description = description;
        }

        public Integer getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 特殊要求类型枚举
     */
    public enum SpecialRequirementType {
        NORMAL(0, "普通"),
        FRAGILE(1, "易碎品"),
        REFRIGERATED(2, "冷藏品"),
        DANGEROUS(3, "危险品");

        private final Integer code;
        private final String description;

        SpecialRequirementType(Integer code, String description) {
            this.code = code;
            this.description = description;
        }

        public Integer getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 包装类型枚举
     */
    public enum PackagingType {
        NORMAL(1, "普通包装"),
        BEAUTIFUL(2, "精美包装"),
        SPECIAL(3, "特殊包装");

        private final Integer code;
        private final String description;

        PackagingType(Integer code, String description) {
            this.code = code;
            this.description = description;
        }

        public Integer getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 订单来源枚举
     */
    public enum OrderSource {
        CUSTOMER(1, "客户下单"),
        BACKEND(2, "后台创建");

        private final Integer code;
        private final String description;

        OrderSource(Integer code, String description) {
            this.code = code;
            this.description = description;
        }

        public Integer getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 费率单位枚举
     */
    public enum RateUnit {
        PER_KM("PER_KM", "每公里"),
        PER_TON("PER_TON", "每吨"),
        PER_CUBIC("PER_CUBIC", "每立方米"),
        PER_ORDER("PER_ORDER", "每单");

        private final String code;
        private final String description;

        RateUnit(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 费率规则类型枚举
     */
    public enum RateRuleType {
        ROUTE("ROUTE", "路线费率"),
        VEHICLE("VEHICLE", "车型费率"),
        CARGO("CARGO", "货物费率"),
        TIME("TIME", "时段费率"),
        SPECIAL("SPECIAL", "特殊费率");

        private final String code;
        private final String description;

        RateRuleType(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 费率规则状态枚举
     */
    public enum RateRuleStatus {
        ENABLED("ENABLED", "启用"),
        DISABLED("DISABLED", "禁用");

        private final String code;
        private final String description;

        RateRuleStatus(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 特殊费率类型枚举
     */
    public enum SpecialRateType {
        HOLIDAY("HOLIDAY", "节假日"),
        PEAK_HOUR("PEAK_HOUR", "高峰时段"),
        WEATHER("WEATHER", "天气"),
        EVENT("EVENT", "活动");

        private final String code;
        private final String description;

        SpecialRateType(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 费率调整类型枚举
     */
    public enum AdjustmentType {
        PERCENTAGE("PERCENTAGE", "百分比"),
        FIXED("FIXED", "固定金额");

        private final String code;
        private final String description;

        AdjustmentType(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 费率调整方向枚举
     */
    public enum AdjustmentDirection {
        INCREASE("INCREASE", "增加"),
        DECREASE("DECREASE", "减少");

        private final String code;
        private final String description;

        AdjustmentDirection(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }
}
