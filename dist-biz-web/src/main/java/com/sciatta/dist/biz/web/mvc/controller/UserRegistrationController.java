package com.sciatta.dist.biz.web.mvc.controller;

import com.sciatta.dist.biz.api.ApiRequest;
import com.sciatta.dist.biz.api.ApiResponse;
import com.sciatta.dist.biz.api.interfaces.UserRegistrationService;
import com.sciatta.dist.biz.api.model.User;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * UserRegistrationController
 */
@RestController
public class UserRegistrationController implements UserRegistrationService {

    @Override
    public ApiResponse<Boolean> registerUser(ApiRequest<User> user) {
        return ApiResponse.success(true);
    }

    @Override
    public ApiResponse<Boolean> registerUser(User user) {
        return ApiResponse.success(true);
    }
}
