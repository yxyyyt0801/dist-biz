package com.sciatta.dist.biz.api.interfaces;

import com.sciatta.dist.biz.api.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

/**
 * Created by Rain on 2026/12/11<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * UserService
 */
@RequestMapping("/user")
@FeignClient(value = "${user-service.name}")
public interface UserService {

    @PostMapping("/register")
    Boolean registerUser(User user);

    @PostMapping("/login")
    User login(Map<String, Object> context);
}
