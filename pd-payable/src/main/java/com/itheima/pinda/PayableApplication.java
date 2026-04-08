package com.itheima.pinda;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 应付账款管理服务启动类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@SpringBootApplication
@MapperScan("com.itheima.pinda.payable.mapper")
public class PayableApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(PayableApplication.class, args);
    }
}
