package com.DM.CRM.exception;

import org.springframework.http.HttpStatus;

/** 400: a business rule on the input failed (bean validation errors are handled separately). */
public class ValidationException extends AppException {

    public ValidationException(String message) {
        super("VALIDATION_ERROR", message, HttpStatus.BAD_REQUEST);
    }
}
