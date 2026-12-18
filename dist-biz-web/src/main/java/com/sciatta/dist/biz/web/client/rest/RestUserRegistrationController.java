package com.sciatta.dist.biz.web.client.rest;

import com.sciatta.dist.biz.api.ApiResponse;
import com.sciatta.dist.biz.api.enums.StatusCode;
import com.sciatta.dist.biz.api.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * RestUserRegistrationController
 */
@RestController
@RequestMapping("/api/user")
public class RestUserRegistrationController {
    @Value("${server.port:8080}")
    private Integer port;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/register-rest/v2")
    @ValidateRequestBody(value = User.class)
    public Boolean restTemplateCall(@RequestParam(value = "name", required = false) String name,
                                    @RequestParam(value = "id", required = false) Long id) {
        String url = "http://127.0.0.1:{port}/api/user/register/v2";
        User user = new User();
        user.setId(id);
        user.setName(name);
        ApiResponse<Boolean> apiResponse = restTemplate.postForObject(url, user, ApiResponse.class, port);

        if (!ObjectUtils.isEmpty(apiResponse) && StatusCode.SUCCESS.getCode() == apiResponse.getCode()) {
            return apiResponse.getBody();
        }

        return false;
    }

}
