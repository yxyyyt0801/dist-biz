package com.sciatta.dist.biz.web.mvc.method.annotation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sciatta.dist.biz.api.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodReturnValueHandler;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.servlet.ModelAndView;

import java.io.PrintWriter;

/**
 * Created by Rain on 2026/12/14<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ApiResponseHandlerMethodReturnValueHandler
 */
public class ApiResponseHandlerMethodReturnValueHandler implements HandlerMethodReturnValueHandler {

    private final ObjectMapper objectMapper;

    public ApiResponseHandlerMethodReturnValueHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean supportsReturnType(MethodParameter returnType) {
        Class<?> clazz = returnType.getParameterType();
        return !ApiResponse.class.isAssignableFrom(clazz)
                && !Void.class.equals(clazz) && !void.class.equals(clazz)
                && !ResponseEntity.class.isAssignableFrom(clazz)
                && !ModelAndView.class.isAssignableFrom(clazz);
    }

    @Override
    public void handleReturnValue(Object returnValue, MethodParameter returnType, ModelAndViewContainer mavContainer, NativeWebRequest webRequest) throws Exception {

        // 标记已处理，阻止后续默认处理
        mavContainer.setRequestHandled(true);

        // 统一适配响应结果
        ApiResponse<Object> wrapped = ApiResponse.success(returnValue);

        HttpServletResponse response = webRequest.getNativeResponse(HttpServletResponse.class);
        if (response == null) {
            return;
        }

        response.setContentType("application/json;charset=UTF-8");

        try (PrintWriter writer = response.getWriter()) {
            writer.write(objectMapper.writeValueAsString(wrapped));
            writer.flush();
        }
    }
}
