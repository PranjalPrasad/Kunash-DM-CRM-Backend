package com.DM.CRM.service;


import com.DM.CRM.dto.requestDto.LoginAttemptRequest;
import com.DM.CRM.dto.responseDto.LoginAttemptResponse;
import com.DM.CRM.dto.responseDto.PageResponse;

public interface LoginAttemptService {

    /** Saves one sign-in try. Called by AuthService (no signed-in user yet). */
    void record(LoginAttemptRequest request);

    /** Owner only. email is optional filter. */
    PageResponse<LoginAttemptResponse> list(String email, int page, int size);
}
