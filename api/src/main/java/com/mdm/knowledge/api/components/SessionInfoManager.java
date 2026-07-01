package com.mdm.knowledge.api.components;

import java.util.Objects;

import org.springframework.stereotype.Component;

import com.mdm.knowledge.api.constants.AppConstants;
import com.mdm.knowledge.api.exceptions.UnauthorizedException;
import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.model.JwtUserClaims;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class SessionInfoManager {

    private final JwtProvider jwtProvider;

    public SessionInfoManager(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    public String getCookieValue(HttpServletRequest request, String cookieName) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return null;
        }

        for (Cookie cookie : cookies) {
            if (Objects.equals(cookie.getName(), cookieName)) {
                return cookie.getValue();
            }
        }
        return null;
    }

    public JwtUserClaims getJwtClaims(HttpServletRequest request) {
        String token = getCookieValue(request, AppConstants.AUTH_COOKIE_NAME);
        if (token == null) {
            throw new UnauthorizedException();
        }
        return jwtProvider.validateAndParse(token);
    }

    public AuthenticatedUser getCurrentUser(HttpServletRequest request) {
        Object currentUser = request.getAttribute(AppConstants.CURRENT_USER_REQUEST_KEY);
        if (currentUser instanceof AuthenticatedUser authenticatedUser) {
            return authenticatedUser;
        }
        throw new UnauthorizedException();
    }
}
