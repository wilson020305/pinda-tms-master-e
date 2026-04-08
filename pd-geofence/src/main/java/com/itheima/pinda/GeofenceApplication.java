package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 地理围栏监控服务启动类
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class GeofenceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GeofenceApplication.class, args);
    }
}
