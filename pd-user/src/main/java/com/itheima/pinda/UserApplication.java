package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(
    exclude = {
        io.seata.spring.boot.autoconfigure.SeataAutoConfiguration.class,
        net.oschina.j2cache.autoconfigure.J2CacheSpringRedisAutoConfiguration.class,
        net.oschina.j2cache.autoconfigure.J2CacheAutoConfiguration.class
    }
)
@MapperScan("com.itheima.pinda.mapper")
@EnableDiscoveryClient
public class UserApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
    }

}