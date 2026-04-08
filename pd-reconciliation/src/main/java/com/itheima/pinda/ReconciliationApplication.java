package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 对账管理服务启动类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class ReconciliationApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ReconciliationApplication.class, args);
    }
}
