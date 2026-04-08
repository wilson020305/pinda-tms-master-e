package com.itheima.pinda.common;

import com.itheima.pinda.common.utils.IdWorker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * 自定义id生成器
 */
@Component
public class CustomIdGenerator {
    @Bean
    public IdWorker idWorker(){
        return new IdWorker(1,1);
    }

    @Autowired
    private IdWorker idWorker;

    /**
     * 生成唯一id
     * @param entity 实体对象
     * @return 生成的ID
     */
    public Long nextId(Object entity) {
        return idWorker.nextId();
    }
}
