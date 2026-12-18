package com.sciatta.dist.biz.web.client.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * RestTemplateConfiguration
 */
@Configuration
public class RestTemplateConfiguration {
    @Bean
    public RestTemplate restTemplate(Validator validator, ObjectMapper objectMapper) {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.setInterceptors(List.of(
                new ValidatingClientHttpRequestInterceptor(validator, objectMapper)
        ));
        return restTemplate;
    }
}
