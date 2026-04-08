package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 计费与结算服务启动类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class BillingApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(BillingApplication.class, args);
    }
}
