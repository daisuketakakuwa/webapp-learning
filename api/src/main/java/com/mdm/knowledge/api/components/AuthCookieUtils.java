package com.mdm.knowledge.api.components;

import java.time.Duration;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;

import com.mdm.knowledge.api.constants.AppConstants;

import jakarta.servlet.http.HttpServletResponse;

public final class AuthCookieUtils {

    private AuthCookieUtils() {
    }

    public static void addJwtCookie(String token, HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from(AppConstants.AUTH_COOKIE_NAME, token)
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofHours(1))
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    public static void removeJwtCookie(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from(AppConstants.AUTH_COOKIE_NAME, "")
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ZERO)
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
