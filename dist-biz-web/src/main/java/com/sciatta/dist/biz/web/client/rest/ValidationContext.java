package com.sciatta.dist.biz.web.client.rest;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ValidationContext
 */
public class ValidationContext {
    private static final ThreadLocal<Class<?>> HOLDER = new ThreadLocal<>();

    public static void set(Class<?> clazz) {
        HOLDER.set(clazz);
    }

    public static Class<?> get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
