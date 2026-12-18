package com.sciatta.dist.biz.web.client.rest;

/**
 * Created by Rain on 2026/12/17<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ClientConstraintViolationException
 */
public class ClientConstraintViolationException extends RuntimeException {
    public ClientConstraintViolationException(String message) {
        super(message);
    }

    public ClientConstraintViolationException(String message, Throwable cause) {
        super(message, cause);
    }
}