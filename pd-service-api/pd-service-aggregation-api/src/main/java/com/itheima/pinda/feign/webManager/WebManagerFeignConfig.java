package com.itheima.pinda.feign.webManager;

import feign.codec.Encoder;
import feign.jackson.JacksonEncoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * WebManagerFeign专用配置
 * 解决OpenFeign MULTIPART_RELATED兼容性问题
 */
@Slf4j
@Configuration
public class WebManagerFeignConfig {

    /**
     * 为WebManagerFeign配置专用编码器
     */
    @Bean
    public Encoder encoder() {
        log.info("为WebManagerFeign配置专用JacksonEncoder，避开MULTIPART_RELATED问题");
        return new JacksonEncoder();
    }
}