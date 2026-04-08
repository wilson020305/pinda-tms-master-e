package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 地点管理服务启动类 - 简化版本
 */
@SpringBootApplication
public class LocationApplication {

    public static void main(String[] args) {
        // 禁用Swagger自动配置
        System.setProperty("springfox.documentation.enabled", "false");
        SpringApplication.run(LocationApplication.class, args);
    }
}
