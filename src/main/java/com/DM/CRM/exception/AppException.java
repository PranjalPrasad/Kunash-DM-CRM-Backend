package com.DM.CRM.exception;

import org.springframework.http.HttpStatus;

/**
 * Parent of all business errors. GlobalExceptionHandler turns it into an ApiResponse error.
 */
public class AppException extends RuntimeException {

    private final String code;
    private final HttpStatus status;

    public AppException(String code, String message, HttpStatus status) {
        super(message);
        this.code = code;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
