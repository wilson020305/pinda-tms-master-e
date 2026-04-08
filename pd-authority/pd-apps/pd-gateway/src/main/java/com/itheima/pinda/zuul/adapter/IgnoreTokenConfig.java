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
 * 忽略token 配置类
 */
@Slf4j
@Data
@Component
@ConfigurationProperties(prefix = "zuul.ignore.auth")
public class IgnoreTokenConfig {

    public List<String> url;

    @Value("${spring.profiles.active:dev}")
    private String profiles;

    private static List<String> URL;

    @PostConstruct
    public void init() {
        if (url == null) {
            url = new ArrayList<>();
        }
        // 在非prod环境（如dev/standalone）临时放行公共路径
        if (!"prod".equalsIgnoreCase(profiles)) {
            addIfAbsent(url, "/user/**");
            addIfAbsent(url, "/swagger-resources/**");
            addIfAbsent(url, "/v2/api-docs");
            addIfAbsent(url, "/doc.html");
            addIfAbsent(url, "/webjars/**");
        }
        URL = url;
        log.info("初始化 TOKEN 忽略配置(环境:{}), URL:{}", profiles, url);
    }

    private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();

    public static boolean isIgnoreToken(String currentUri) {
        return isIgnore(URL, currentUri);
    }

    public static boolean isIgnore(List<String> list, String currentUri) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        return list.stream().anyMatch((url) -> currentUri.startsWith(url) || ANT_PATH_MATCHER.match(url, currentUri));
    }

    private void addIfAbsent(List<String> list, String pattern) {
        if (!list.contains(pattern)) {
            list.add(pattern);
        }
    }
}
