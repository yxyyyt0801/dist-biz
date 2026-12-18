package com.sciatta.dist.biz.api;

import com.sciatta.dist.biz.api.enums.StatusCode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ApiResponse
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ApiResponse<T> extends ApiBase<T> {

    private int code;   // int 类型，必须存在

    private String message;

    public static <T> ApiResponse<T> success(T body) {
        return of(body, StatusCode.SUCCESS);
    }

    public static <T> ApiResponse<T> fail(T body) {
        return of(body, StatusCode.FAIL);
    }

    public static <T> ApiResponse<T> fail(T body, String errorMessage) {
        ApiResponse<T> apiResponse = of(body, StatusCode.FAIL);
        apiResponse.setMessage(errorMessage);
        return apiResponse;
    }

    public static <T> ApiResponse<T> fail(T body, StatusCode statusCode, String errorMessage) {
        ApiResponse<T> apiResponse = of(body, statusCode);
        apiResponse.setMessage(errorMessage);
        return apiResponse;
    }

    public static <T> ApiResponse<T> of(T body, StatusCode statusCode) {
        ApiResponse<T> apiResponse = new ApiResponse<>();
        apiResponse.setCode(statusCode.getCode());
        apiResponse.setMessage(statusCode.getMessage());
        apiResponse.setBody(body);
        return apiResponse;
    }
}
