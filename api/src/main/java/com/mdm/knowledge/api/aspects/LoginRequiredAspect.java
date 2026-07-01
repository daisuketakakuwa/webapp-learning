package com.mdm.knowledge.api.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.mdm.knowledge.api.components.SessionInfoManager;
import com.mdm.knowledge.api.constants.AppConstants;
import com.mdm.knowledge.api.exceptions.UnauthorizedException;
import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.model.JwtUserClaims;
import com.mdm.knowledge.api.model.UserRecord;
import com.mdm.knowledge.api.repository.InMemoryUserRepository;

import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
public class LoginRequiredAspect {

    private final SessionInfoManager sessionInfoManager;
    private final InMemoryUserRepository userRepository;

    public LoginRequiredAspect(SessionInfoManager sessionInfoManager, InMemoryUserRepository userRepository) {
        this.sessionInfoManager = sessionInfoManager;
        this.userRepository = userRepository;
    }

    @Before("@annotation(com.mdm.knowledge.api.annotations.LoginRequired)")
    public void authorize() {
        HttpServletRequest request = currentRequest();
        JwtUserClaims claims = sessionInfoManager.getJwtClaims(request);
        UserRecord user = userRepository.findById(claims.userId()).orElseThrow(UnauthorizedException::new);

        if (user.authVersion() != claims.authVersion()) {
            throw new UnauthorizedException();
        }

        request.setAttribute(AppConstants.CURRENT_USER_REQUEST_KEY, AuthenticatedUser.from(user));
    }

    private HttpServletRequest currentRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new UnauthorizedException();
        }
        return attributes.getRequest();
    }
}
