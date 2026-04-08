package com.itheima.pinda.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 短信服务配置类
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "sms")
public class SmsConfig {

    /**
     * 短信服务提供商：aliyun-阿里云，tencent-腾讯云
     */
    private String provider = "aliyun";

    /**
     * 阿里云短信配置
     */
    private Aliyun aliyun = new Aliyun();

    /**
     * 腾讯云短信配置
     */
    private Tencent tencent = new Tencent();

    /**
     * 短信模板配置
     */
    private Template template = new Template();

    @Data
    public static class Aliyun {
        /**
         * 访问密钥ID
         */
        private String accessKeyId;

        /**
         * 访问密钥密码
         */
        private String accessKeySecret;

        /**
         * 短信签名
         */
        private String signName;

        /**
         * 区域ID
         */
        private String regionId = "cn-hangzhou";

        /**
         * 连接超时时间（毫秒）
         */
        private Integer connectTimeout = 10000;

        /**
         * 读取超时时间（毫秒）
         */
        private Integer readTimeout = 10000;
    }

    @Data
    public static class Tencent {
        /**
         * 密钥ID
         */
        private String secretId;

        /**
         * 密钥Key
         */
        private String secretKey;

        /**
         * 短信应用ID
         */
        private String sdkAppId;

        /**
         * 短信签名
         */
        private String signName;

        /**
         * 区域
         */
        private String region = "ap-guangzhou";
    }

    @Data
    public static class Template {
        /**
         * 下单成功通知模板代码
         */
        private String orderCreated = "SMS_ORDER_CREATED";

        /**
         * 订单状态变更通知模板代码
         */
        private String orderStatusChange = "SMS_ORDER_STATUS_CHANGE";

        /**
         * 发货成功通知模板代码
         */
        private String orderShipped = "SMS_ORDER_SHIPPED";

        /**
         * 订单送达通知模板代码
         */
        private String orderDelivered = "SMS_ORDER_DELIVERED";

        /**
         * 订单签收通知模板代码
         */
        private String orderSigned = "SMS_ORDER_SIGNED";
    }
}
