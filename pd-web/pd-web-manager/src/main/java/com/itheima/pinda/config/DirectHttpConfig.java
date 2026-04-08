package com.itheima.pinda.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * 直接HTTP调用配置
 * 作为Feign调用失败时的备用方案
 */
@Slf4j
@Configuration
public class DirectHttpConfig {

    /**
     * 配置RestTemplate用于直接HTTP调用
     */
    @Bean
    public RestTemplate restTemplate() {
        log.info("配置RestTemplate用于直接HTTP调用");
        return new RestTemplate();
    }
}
