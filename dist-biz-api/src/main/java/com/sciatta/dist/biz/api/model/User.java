package com.sciatta.dist.biz.api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * Created by Rain on 2026/12/11<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * User
 */
@Data
public class User {

    @NotNull
    private Long id;    // Long 型有语义，当不存在时为 null

    @NotNull
    @NotBlank
    private String name;
}
