package com.sciatta.dist.biz.web.client.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ValidatingClientHttpRequestInterceptor
 */
public class ValidatingClientHttpRequestInterceptor implements ClientHttpRequestInterceptor {

    private final Validator validator;
    private final ObjectMapper objectMapper;

    public ValidatingClientHttpRequestInterceptor(Validator validator, ObjectMapper objectMapper) {
        this.validator = validator;
        this.objectMapper = objectMapper;
    }

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
        // 无 body 直接放行
        if (body == null || body.length == 0) {
            return execution.execute(request, body);
        }

        Class<?> targetType = resolveTargetType(request);
        if (targetType == null) {
            return execution.execute(request, body);
        }

        // 1. 反序列化
        Object target;
        try {
            target = objectMapper.readValue(body, targetType);
        } catch (Exception e) {
            throw new ClientConstraintViolationException("请求体解析失败: " + e.getMessage(), e);
        }

        // 2. Bean Validation 校验
        Set<ConstraintViolation<Object>> violations = validator.validate(target);
        if (!violations.isEmpty()) {
            String msg = violations.stream()
                    .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                    .collect(Collectors.joining("; "));
            throw new ClientConstraintViolationException(msg);   // 自定义异常
        }

        // 3. 校验通过继续
        return execution.execute(request, body);
    }

    private Class<?> resolveTargetType(HttpRequest request) {
        return ValidationContext.get();
    }
}
