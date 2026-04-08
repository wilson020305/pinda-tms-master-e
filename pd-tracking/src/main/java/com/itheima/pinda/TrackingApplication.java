package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 在途跟踪服务启动类 - 简化版本
 *
 * @author itheima
 * @since 2024-01-01
 */
@SpringBootApplication
@EnableDiscoveryClient
public class TrackingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TrackingApplication.class, args);
    }
}
