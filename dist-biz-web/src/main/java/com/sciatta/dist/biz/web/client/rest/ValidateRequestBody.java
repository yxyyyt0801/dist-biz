package com.sciatta.dist.biz.web.client.rest;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ValidateRequestBody
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidateRequestBody {
    Class<?> value();
}
