package com.itheima.pinda.config;

import feign.codec.Encoder;
import feign.jackson.JacksonEncoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * Feign客户端全局配置
 * 用于解决OpenFeign版本兼容性问题
 */
@Slf4j
@Configuration
public class FeignConfig {

    /**
     * 配置Feign编码器
     * 使用JacksonEncoder避免MULTIPART_RELATED兼容性问题
     */
    @Bean
    @Primary
    public Encoder feignEncoder() {
        log.info("配置简化的Feign编码器，避开MULTIPART_RELATED兼容性问题");
        return new JacksonEncoder();
    }
}