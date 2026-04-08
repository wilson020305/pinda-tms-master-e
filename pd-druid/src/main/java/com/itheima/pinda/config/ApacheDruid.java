package com.itheima.pinda.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ApacheDruid {

    // 暂时注释掉TxXidFilter相关配置，因为pd-druid是独立的监控服务
    // @Bean
    // public FilterRegistrationBean cancelMyFilterRegistration(TxXidFilter filter) {
    //     log.info(">>>>>>>>>>> 取消TxXidFilter 注册");
    //     FilterRegistrationBean registration = new FilterRegistrationBean(filter);
    //     registration.setEnabled(false);
    //     return registration;
    // }
}

