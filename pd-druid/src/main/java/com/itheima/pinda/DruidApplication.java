package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
    scanBasePackages = {"com.itheima.pinda"}
)
// @EnableDiscoveryClient  // 暂时禁用服务发现
public class DruidApplication {
	public static void main(String[] args) {
		//Sentry.init("https://697037ec392b4c818710b0892971a1fa@sentry.itheima.net/23");
		SpringApplication.run(DruidApplication.class, args);
	}
}
