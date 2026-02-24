package com.nguyenhien.shopeelike.common.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;

/**
 * Base runtime exception for API errors.
 * Carries an HTTP status and an optional machine code.
 */
public class ApiException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final HttpStatus status;
    private final String code;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status == null ? HttpStatus.INTERNAL_SERVER_ERROR : status;
        this.code = null;
    }

    public ApiException(HttpStatus status, String code, String message) {
        super(message);
        this.status = status == null ? HttpStatus.INTERNAL_SERVER_ERROR : status;
        this.code = code;
    }

    public ApiException(HttpStatus status, String code, String message, Throwable cause) {
        super(message, cause);
        this.status = status == null ? HttpStatus.INTERNAL_SERVER_ERROR : status;
        this.code = code;
    }

    public HttpStatus getStatus() {
        return status;
    }

    @Nullable
    public String getCode() {
        return code;
    }
}
