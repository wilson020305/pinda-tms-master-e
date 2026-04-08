package com.itheima.pinda.utils;

public class RoleContextHolder {
    private static final ThreadLocal<RoleContext> HOLDER = new ThreadLocal<>();

    public static void set(RoleContext context) {
        HOLDER.set(context);
    }

    public static RoleContext get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
