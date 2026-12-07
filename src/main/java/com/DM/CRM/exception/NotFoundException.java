package com.DM.CRM.exception;


import org.springframework.http.HttpStatus;

/** 404: the record does not exist (or the caller must not know it exists). */
public class NotFoundException extends AppException {

    public NotFoundException(String message) {
        super("NOT_FOUND", message, HttpStatus.NOT_FOUND);
    }
}
