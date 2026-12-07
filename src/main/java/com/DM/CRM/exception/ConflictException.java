package com.DM.CRM.exception;

import org.springframework.http.HttpStatus;

/** 409: the action clashes with existing data, for example a duplicate email. */
public class ConflictException extends AppException {

    public ConflictException(String message) {
        super("CONFLICT", message, HttpStatus.CONFLICT);
    }
}
