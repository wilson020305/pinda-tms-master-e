package com.itheima.pinda.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 角色权限控制注解
 * 用于控制接口访问权限
 * 
 * @author TMS开发团队
 * @since 2025-08-12
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireRole {
    
    /**
     * 允许访问的角色编码数组
     */
    String[] value() default {};
    
    /**
     * 是否允许管理员访问（默认允许）
     */
    boolean allowAdmin() default true;
    
    /**
     * 错误消息
     */
    String message() default "权限不足，无法访问该接口";
}
