package com.sciatta.dist.biz.web.client.rest;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ValidateBodyAspect
 */
@Aspect
@Component
public class ValidateBodyAspect {

    @Around("@annotation(validateRequestBody)")
    public Object around(ProceedingJoinPoint pjp, ValidateRequestBody validateRequestBody) throws Throwable {
        ValidationContext.set(validateRequestBody.value());
        try {
            return pjp.proceed();
        } finally {
            ValidationContext.clear();
        }
    }
}
