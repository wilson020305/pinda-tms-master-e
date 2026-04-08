package com.itheima.pinda;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(
    scanBasePackages = {"com.itheima.pinda.health", "com.itheima.pinda.controller", "com.itheima.pinda.service", "com.itheima.pinda.mapper", "com.itheima.pinda.common"}
)
@MapperScan("com.itheima.pinda.mapper")
@EnableDiscoveryClient
public class WorkApplication {




    public static void main(String[] args) {
        SpringApplication.run(WorkApplication.class, args);
    }

}
