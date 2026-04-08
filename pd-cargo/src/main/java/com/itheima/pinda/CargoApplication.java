package com.itheima.pinda;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.itheima.pinda.common.json.BigDecimalSerializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * 货物主数据服务启动类
 */
@SpringBootApplication

public class CargoApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(CargoApplication.class, args);
    }
    
    /**
     * 配置Jackson ObjectMapper，解决BigDecimal序列化问题
     */
    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        
        // 禁用FAIL_ON_EMPTY_BEANS特性
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        
        // 配置序列化模块
        SimpleModule simpleModule = new SimpleModule()
                .addSerializer(BigInteger.class, ToStringSerializer.instance)
                .addSerializer(BigDecimal.class, new BigDecimalSerializer());
        
        objectMapper.registerModule(simpleModule);
        
        return objectMapper;
    }
}
