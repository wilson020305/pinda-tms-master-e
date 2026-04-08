package com.itheima.pinda.config;

import com.netflix.loadbalancer.IRule;
import com.netflix.loadbalancer.RandomRule;
import com.netflix.loadbalancer.Server;
import com.netflix.loadbalancer.ServerList;
import com.netflix.loadbalancer.ServerListFilter;
import com.netflix.loadbalancer.ZoneAvoidanceRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * Ribbon负载均衡器配置
 * 专门用于解决pd-aggregation服务发现问题
 */
@Slf4j
@Configuration
public class RibbonConfig {

    /**
     * 为pd-aggregation配置静态服务器列表
     */
    @Bean
    public ServerList<Server> ribbonServerList() {
        log.info("配置pd-aggregation静态服务器列表");
        List<Server> serverList = new ArrayList<>();
        // 添加pd-aggregation服务实例
        serverList.add(new Server("localhost", 8191));
        
        return new ServerList<Server>() {
            @Override
            public List<Server> getInitialListOfServers() {
                log.info("获取pd-aggregation初始服务器列表: {}", serverList);
                return serverList;
            }

            @Override
            public List<Server> getUpdatedListOfServers() {
                log.info("获取pd-aggregation更新服务器列表: {}", serverList);
                return serverList;
            }
        };
    }

    /**
     * 配置负载均衡规则
     */
    @Bean
    public IRule ribbonRule() {
        log.info("配置pd-aggregation负载均衡规则: ZoneAvoidanceRule");
        return new ZoneAvoidanceRule();
    }
}
