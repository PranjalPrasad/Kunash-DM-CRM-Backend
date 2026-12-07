package com.DM.CRM.exception;


import org.springframework.http.HttpStatus;

/** 403: the user is signed in but not allowed (role or client access). */
public class ForbiddenException extends AppException {

    public ForbiddenException(String message) {
        super("FORBIDDEN", message, HttpStatus.FORBIDDEN);
    }
}