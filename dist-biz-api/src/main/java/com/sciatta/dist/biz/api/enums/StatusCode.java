package com.sciatta.dist.biz.api.enums;

import lombok.Getter;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * StatusCode
 *
 * @see org.springframework.http.HttpStatus
 */
public enum StatusCode {
    SUCCESS(0, "success"),
    FAIL(-1, "fail"),
    CLIENT_VIOLATION_EXCEPTION(-2, "client violation exception"),
    SERVER_VIOLATION_EXCEPTION(-3, "server violation exception"),
    CONTINUE(1, "{status-code.continue}"),
    ;

    @Getter
    private final int code;

    private final String message;

    StatusCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getMessage() {
        return getLocalizedMessage();
    }

    public String getLocalizedMessage() {
        // TODO 占位符支持国际化
        return message;
    }
}
