package com.itheima.pinda.zuul.adapter;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

/**
 * 忽略资源 配置类
 */
@Slf4j
@Data
@Component
@ConfigurationProperties(prefix = "zuul.ignore.resource")
public class IgnoreResourceConfig {

    public List<String> url;

    public List<String> route;

    @Value("${spring.profiles.active:dev}")
    private String profiles;

    private static List<String> URL;
    private static List<String> ROUTE;

    @PostConstruct
    public void init() {
        if (url == null) {
            url = new ArrayList<>();
        }
        if (route == null) {
            route = new ArrayList<>();
        }
        if (!"prod".equalsIgnoreCase(profiles)) {
            addIfAbsent(url, "/user/**");
            addIfAbsent(url, "/swagger-resources/**");
            addIfAbsent(url, "/v2/api-docs");
            addIfAbsent(url, "/doc.html");
            addIfAbsent(url, "/webjars/**");
        }
        URL = url;
        ROUTE = route;
        log.info("初始化 RESOURCE 忽略配置(环境:{}) URL:{} ROUTE:{}", profiles, url, route);
    }

    private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();

    public static boolean isIgnoreResource(String currentUri) {
        return isIgnore(URL, currentUri);
    }

    public static boolean isIgnore(List<String> list, String currentUri) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        return list.stream().anyMatch((url) -> currentUri.startsWith(url) || ANT_PATH_MATCHER.match(url, currentUri));
    }

    public static boolean isIgnoreResourceByRoute(String id) {
        return ROUTE != null && ROUTE.contains(id);
    }

    private void addIfAbsent(List<String> list, String pattern) {
        if (!list.contains(pattern)) {
            list.add(pattern);
        }
    }
}
