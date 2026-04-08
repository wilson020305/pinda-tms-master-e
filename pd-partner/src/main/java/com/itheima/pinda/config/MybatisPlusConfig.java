package com.itheima.pinda.config;

import com.alibaba.druid.pool.DruidDataSource;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;

/**
 * MyBatis-Plus 配置（pd-partner 专用）
 * 目的：确保本模块的 DataSource 与 Mapper XML 被正确加载，避免 Invalid bound statement 错误
 */
@Configuration
public class MybatisPlusConfig {

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;
    @Value("${spring.datasource.url}")
    private String url;
    @Value("${spring.datasource.username}")
    private String username;
    @Value("${spring.datasource.password}")
    private String password;

    /**
     * 显式定义 DataSource，避免外部自动配置被排除导致无数据源
     */
    @Bean(name = "partnerDataSource")
    @Primary
    public DataSource partnerDataSource() {
        DruidDataSource ds = new DruidDataSource();
        ds.setDriverClassName(driverClassName);
        ds.setUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        // 可选：基础池化参数（保持最小配置，避免不必要耦合）
        ds.setValidationQuery("SELECT 1");
        ds.setTestWhileIdle(true);
        ds.setTestOnBorrow(false);
        ds.setTestOnReturn(false);
        return ds;
    }

    /**
     * 自定义 SqlSessionFactory，显式指定 mapper-locations
     */
    @Bean(name = "partnerSqlSessionFactory")
    public SqlSessionFactory partnerSqlSessionFactory(DataSource partnerDataSource) throws Exception {
        MybatisSqlSessionFactoryBean factoryBean = new MybatisSqlSessionFactoryBean();
        factoryBean.setDataSource(partnerDataSource);

        // 分页插件（仅绑定到本 SqlSessionFactory）
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        factoryBean.setPlugins(interceptor);

        // 关键：加载本模块的 Mapper XML
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        factoryBean.setMapperLocations(resolver.getResources("classpath*:mapper/**/*Mapper.xml"));

        // 可选：别名包，减少全类名书写
        factoryBean.setTypeAliasesPackage("com.itheima.pinda.**.entity");

        return factoryBean.getObject();
    }
}

