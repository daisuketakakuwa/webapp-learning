package com.mdm.knowledge.api.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdm.knowledge.api.annotations.LoginRequired;
import com.mdm.knowledge.api.components.AuthCookieUtils;
import com.mdm.knowledge.api.components.SessionInfoManager;
import com.mdm.knowledge.api.dto.LoginRequest;
import com.mdm.knowledge.api.dto.LoginResponse;
import com.mdm.knowledge.api.dto.UserDto;
import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final SessionInfoManager sessionInfoManager;

    public AuthController(AuthService authService, SessionInfoManager sessionInfoManager) {
        this.authService = authService;
        this.sessionInfoManager = sessionInfoManager;
    }

    @PostMapping("/login")
    public LoginResponse login(@Validated @RequestBody LoginRequest request, HttpServletResponse response) {
        LoginResponse loginResponse = authService.login(request);
        String token = authService.createSessionToken(loginResponse.user().userId());
        AuthCookieUtils.addJwtCookie(token, response);
        return loginResponse;
    }

    @PostMapping("/logout")
    public void logout(HttpServletResponse response) {
        AuthCookieUtils.removeJwtCookie(response);
    }

    @LoginRequired
    @GetMapping("/me")
    public UserDto currentUser(HttpServletRequest request) {
        AuthenticatedUser user = sessionInfoManager.getCurrentUser(request);
        return authService.getCurrentUser(user.userId());
    }
}
