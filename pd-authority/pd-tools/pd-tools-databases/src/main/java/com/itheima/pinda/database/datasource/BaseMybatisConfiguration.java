package com.itheima.pinda.database.datasource;


import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.itheima.pinda.base.id.IdGenerate;
import com.itheima.pinda.base.id.SnowflakeIdGenerate;
import com.itheima.pinda.database.mybatis.typehandler.FullLikeTypeHandler;
import com.itheima.pinda.database.mybatis.typehandler.LeftLikeTypeHandler;
import com.itheima.pinda.database.mybatis.typehandler.RightLikeTypeHandler;
import com.itheima.pinda.database.parsers.TenantWebMvcConfigurer;
import com.itheima.pinda.database.properties.DatabaseProperties;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;



/**
 * Mybatis 常用重用拦截器
 *
 */
public abstract class BaseMybatisConfiguration {
    private final DatabaseProperties databaseProperties;

    public BaseMybatisConfiguration(DatabaseProperties databaseProperties) {
        this.databaseProperties = databaseProperties;
    }

    /**
     * 分页插件，自动识别数据库类型 - 暂时禁用，等待MyBatis Plus版本升级
     * TODO: 升级到MyBatis Plus 3.5.x后启用新的分页配置
     */
    // @Bean
    // public MybatisPlusInterceptor mybatisPlusInterceptor() {
    //     MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
    //
    //     // 添加分页插件
    //     PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor();
    //     paginationInnerInterceptor.setDbType(DbType.MYSQL);
    //     paginationInnerInterceptor.setMaxLimit(500L);
    //     interceptor.addInnerInterceptor(paginationInnerInterceptor);
    //
    //     return interceptor;
    // }


    /**
     * Mybatis Plus 注入器
     *
     * @param idGenerate
     * @return
     */
    @Bean("myMetaObjectHandler")
    public MetaObjectHandler getMyMetaObjectHandler(@Qualifier("snowflakeIdGenerate") IdGenerate<Long> idGenerate) {
        return new MyMetaObjectHandler(idGenerate);
    }

    /**
     * id生成 机器码， 单机配置1即可。 集群部署，每个实例自增1即可。
     *
     * @param machineCode
     * @return
     */
    @Bean("snowflakeIdGenerate")
    public IdGenerate<Long> getIdGenerate(@Value("${id-generator.machine-code:1}") Long machineCode) {
        return new SnowflakeIdGenerate(machineCode);
    }

    /**
     * 租户信息拦截器
     *
     * @return
     */
    @Bean
    @ConditionalOnProperty(name = "pinda.database.isMultiTenant", havingValue = "true", matchIfMissing = true)
    public TenantWebMvcConfigurer getTenantWebMvcConfigurer() {
        return new TenantWebMvcConfigurer();
    }

    /**
     * Mybatis 自定义的类型处理器
     * 用于左模糊查询时使用
     * <p>
     * eg：
     * and name like #{name,typeHandler=leftLike}
     *
     * @return
     */
    @Bean
    public LeftLikeTypeHandler getLeftLikeTypeHandler() {
        return new LeftLikeTypeHandler();
    }

    /**
     * Mybatis 自定义的类型处理器
     * 用于右模糊查询时使用
     * <p>
     * eg：
     * and name like #{name,typeHandler=rightLike}
     *
     * @return
     */
    @Bean
    public RightLikeTypeHandler getRightLikeTypeHandler() {
        return new RightLikeTypeHandler();
    }

    /**
     * Mybatis 自定义的类型处理器
     * 用于全模糊查询时使用
     * <p>
     * eg：
     * and name like #{name,typeHandler=fullLike}
     *
     * @return
     */
    @Bean
    public FullLikeTypeHandler getFullLikeTypeHandler() {
        return new FullLikeTypeHandler();
    }
}
