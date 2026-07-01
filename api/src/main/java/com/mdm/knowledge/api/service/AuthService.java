package com.mdm.knowledge.api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mdm.knowledge.api.components.JwtProvider;
import com.mdm.knowledge.api.dto.LoginRequest;
import com.mdm.knowledge.api.dto.LoginResponse;
import com.mdm.knowledge.api.dto.UserDto;
import com.mdm.knowledge.api.exceptions.LoginFailedException;
import com.mdm.knowledge.api.exceptions.NotFoundException;
import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.model.UserRecord;
import com.mdm.knowledge.api.repository.InMemoryUserRepository;

@Service
public class AuthService {

    private final InMemoryUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public AuthService(InMemoryUserRepository userRepository, PasswordEncoder passwordEncoder, JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
    }

    public LoginResponse login(LoginRequest request) {
        UserRecord user = userRepository.findByEmail(request.email()).orElseThrow(LoginFailedException::new);
        if (!passwordEncoder.matches(request.password(), user.passwordHash())) {
            throw new LoginFailedException();
        }

        return new LoginResponse(UserDto.from(user));
    }

    public String createSessionToken(String userId) {
        UserRecord user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("ユーザーが見つかりません。"));
        return jwtProvider.generateToken(AuthenticatedUser.from(user));
    }

    public UserDto getCurrentUser(String userId) {
        UserRecord user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("ユーザーが見つかりません。"));
        return UserDto.from(user);
    }
}
