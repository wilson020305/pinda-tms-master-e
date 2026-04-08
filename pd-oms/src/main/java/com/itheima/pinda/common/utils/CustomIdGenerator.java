package com.itheima.pinda.common.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * 自定义ID生成器 - 暂时简化实现
 */
@Component
public class CustomIdGenerator {
    @Bean
    public IdWorker idWorker() {
        return new IdWorker(1, 1);
    }

    @Autowired
    private IdWorker idWorker;

    public Long nextId(Object entity) {
        return idWorker.nextId();
    }
}
