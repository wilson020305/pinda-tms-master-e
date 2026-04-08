package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 最小化基础服务启动类 - 仅用于测试服务启动
 */
@SpringBootApplication(
    exclude = {
        io.seata.spring.boot.autoconfigure.SeataAutoConfiguration.class,
        org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class,
        com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure.class,
        com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration.class
    },
    scanBasePackages = "com.itheima.pinda.controller"
)
public class MinimalBaseApplication {
    public static void main(String[] args) {
        SpringApplication.run(MinimalBaseApplication.class, args);
    }
}
