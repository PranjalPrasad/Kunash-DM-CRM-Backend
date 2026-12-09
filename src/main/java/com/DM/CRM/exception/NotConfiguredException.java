package com.DM.CRM.exception;

import org.springframework.http.HttpStatus;

/**
 * 503: a Live provider class was selected (app.provider.xxx=live) but its API call is not finished
 * or its keys are missing. In mock mode this is never thrown.
 */
public class NotConfiguredException extends AppException {

    public NotConfiguredException(String message) {
        super("NOT_CONFIGURED", message, HttpStatus.SERVICE_UNAVAILABLE);
    }
}
