package com.sciatta.dist.biz.api;

import lombok.Data;
import org.springframework.util.MultiValueMap;

import jakarta.validation.Valid;
import java.util.Map;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ApiBase
 */
@Data
public abstract class ApiBase<T> {

    @Deprecated
    protected Map<String, String> headers;

    @Deprecated
    protected MultiValueMap<String, String> metadata;

    @Valid
    protected T body;
}
