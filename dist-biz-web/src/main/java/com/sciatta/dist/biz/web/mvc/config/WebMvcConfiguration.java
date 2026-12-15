package com.sciatta.dist.biz.web.mvc.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sciatta.dist.biz.web.mvc.method.annotation.ApiResponseHandlerMethodReturnValueHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodReturnValueHandler;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Rain on 2026/12/15<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * WebMvcConfiguration
 */
@Configuration
public class WebMvcConfiguration {

    @Autowired
    public void resetRequestMappingHandlerAdapter(RequestMappingHandlerAdapter requestMappingHandlerAdapter,
                                                  ObjectMapper objectMapper) {
        List<HandlerMethodReturnValueHandler> oldReturnValueHandlers = requestMappingHandlerAdapter.getReturnValueHandlers();
        List<HandlerMethodReturnValueHandler> newReturnValueHandlers = new ArrayList<>(oldReturnValueHandlers);
        newReturnValueHandlers.addFirst(new ApiResponseHandlerMethodReturnValueHandler(objectMapper));

        requestMappingHandlerAdapter.setReturnValueHandlers(newReturnValueHandlers);
    }

}
