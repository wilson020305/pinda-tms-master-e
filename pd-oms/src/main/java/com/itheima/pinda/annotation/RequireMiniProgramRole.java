package com.itheima.pinda.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 小程序权限验证注解
 * 用于标记需要特定角色权限的接口
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireMiniProgramRole {
    
    /**
     * 允许访问的角色列表
     * 如果为空，则所有已登录用户都可以访问
     */
    String[] value() default {};
    
    /**
     * 是否需要登录
     * 默认为true
     */
    boolean requireLogin() default true;
    
    /**
     * 权限验证失败时的错误消息
     */
    String message() default "权限不足，无法访问该功能";
}
