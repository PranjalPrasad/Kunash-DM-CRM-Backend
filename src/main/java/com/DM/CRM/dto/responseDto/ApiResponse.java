package com.DM.CRM.dto.responseDto;

/**
 * Every API answer has this shape.
 * Success: { status: 'SUCCESS', data, message }
 * Error:   { status: 'ERROR', message, code }
 */
public record ApiResponse<T>(String status, T data, String message, String code) {

    public static final String SUCCESS = "SUCCESS";
    public static final String ERROR = "ERROR";

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(SUCCESS, data, "OK", null);
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(SUCCESS, data, message, null);
    }

    public static ApiResponse<Void> error(String message, String code) {
        return new ApiResponse<>(ERROR, null, message, code);
    }
}
