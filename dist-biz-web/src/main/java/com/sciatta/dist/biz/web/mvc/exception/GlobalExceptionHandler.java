package com.sciatta.dist.biz.web.mvc.exception;

import com.sciatta.dist.biz.api.ApiResponse;
import com.sciatta.dist.biz.api.enums.StatusCode;
import com.sciatta.dist.biz.web.client.rest.ClientConstraintViolationException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * GlobalExceptionHandler
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String VALIDATION_FAILED = "参数校验失败";
    private static final String MESSAGE_NOT_READABLE = "请求体格式错误";

    // server

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Map<String, String>> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
        return fail(exception);
    }

    @ExceptionHandler(BindException.class)
    public ApiResponse<Map<String, String>> handleBindException(BindException exception) {
        return fail(exception);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<Map<String, String>> handleConstraintViolation(ConstraintViolationException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        exception.getConstraintViolations().forEach(violation ->
                errors.putIfAbsent(violation.getPropertyPath().toString(), violation.getMessage()));
        return ApiResponse.fail(errors, StatusCode.SERVER_VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ApiResponse<Map<String, String>> handleHandlerMethodValidation(HandlerMethodValidationException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        exception.getParameterValidationResults().forEach(result -> {
            String parameterName = result.getMethodParameter().getParameterName();
            String field = parameterName == null ? "parameter" : parameterName;
            result.getResolvableErrors().forEach(error ->
                    errors.putIfAbsent(field, error.getDefaultMessage()));
        });
        exception.getCrossParameterValidationResults().forEach(error ->
                errors.putIfAbsent("parameter", error.getDefaultMessage()));
        return ApiResponse.fail(errors, StatusCode.SERVER_VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ApiResponse<Map<String, String>> handleHttpMessageNotReadable(HttpMessageNotReadableException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        errors.put("body", "请求体无法解析，请检查 JSON 格式及字段类型");
        return ApiResponse.fail(errors, StatusCode.SERVER_VIOLATION_EXCEPTION, MESSAGE_NOT_READABLE);
    }

    // client

    @ExceptionHandler(ClientConstraintViolationException.class)
    public ApiResponse<String> handleClientConstraintViolation(
            ClientConstraintViolationException exception) {
        return ApiResponse.fail(exception.getMessage(), StatusCode.CLIENT_VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }

    // private

    private ApiResponse<Map<String, String>> fail(BindException exception) {
        Map<String, String> errors = exception.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new));
        return ApiResponse.fail(errors, StatusCode.SERVER_VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }
}
