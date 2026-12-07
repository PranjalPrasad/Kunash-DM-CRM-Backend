package com.DM.CRM.controller;

import com.DM.CRM.dto.requestDto.LoginRequest;
import com.DM.CRM.dto.requestDto.MfaSecretRequest;
import com.DM.CRM.dto.requestDto.MfaVerifyRequest;
import com.DM.CRM.dto.requestDto.RefreshTokenRequest;
import com.DM.CRM.dto.responseDto.*;
import com.DM.CRM.service.AuthService;
import com.DM.CRM.service.LoginAttemptService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public: login, mfa/verify, refresh. Everything else needs a token (see SecurityConfig).
 * forgot-password and reset-password are added after the email provider exists (Steps 7 and 11).
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final LoginAttemptService loginAttemptService;

    public AuthController(AuthService authService, LoginAttemptService loginAttemptService) {
        this.authService = authService;
        this.loginAttemptService = loginAttemptService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request, HttpServletRequest http) {
        return ApiResponse.success(authService.login(request, http.getRemoteAddr(), http.getHeader("User-Agent")));
    }

    @PostMapping("/mfa/verify")
    public ApiResponse<LoginResponse> verifyMfa(@Valid @RequestBody MfaVerifyRequest request, HttpServletRequest http) {
        return ApiResponse.success(authService.verifyMfa(request, http.getRemoteAddr(), http.getHeader("User-Agent")));
    }

    @PostMapping("/mfa/setup")
    public ApiResponse<MfaSecretResponse> setupMfa() {
        return ApiResponse.success(authService.setupMfa());
    }

    @PostMapping("/mfa/enable")
    public ApiResponse<MfaSecretResponse> enableMfa(@Valid @RequestBody MfaSecretRequest request) {
        return ApiResponse.success(authService.enableMfa(request), "Two-step login is on");
    }

    @PostMapping("/refresh")
    public ApiResponse<RefreshTokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest request, HttpServletRequest http) {
        return ApiResponse.success(authService.refresh(request, http.getRemoteAddr(), http.getHeader("User-Agent")));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(@Valid @RequestBody RefreshTokenRequest request) {
        authService.logout(request);
        return ApiResponse.success(null, "Signed out");
    }

    @GetMapping("/me")
    public ApiResponse<UserResponse> me() {
        return ApiResponse.success(authService.me());
    }

    @GetMapping("/login-attempts")
    @PreAuthorize("hasRole('OWNER')")
    public ApiResponse<PageResponse<LoginAttemptResponse>> loginAttempts(@RequestParam(required = false) String email,
                                                                         @RequestParam(defaultValue = "0") int page,
                                                                         @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.success(loginAttemptService.list(email, page, size));
    }
}
