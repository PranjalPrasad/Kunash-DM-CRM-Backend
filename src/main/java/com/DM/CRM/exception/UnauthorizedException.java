package com.DM.CRM.exception;
import org.springframework.http.HttpStatus;

/** 401: not signed in, wrong credentials, or the token is invalid or expired. */
public class UnauthorizedException extends AppException {

    public UnauthorizedException(String message) {
        super("UNAUTHORIZED", message, HttpStatus.UNAUTHORIZED);
    }
}
