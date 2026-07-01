package com.mdm.knowledge.api.repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import com.mdm.knowledge.api.model.UserRecord;
import com.mdm.knowledge.api.model.UserRole;

@Repository
public class InMemoryUserRepository {

    private final Map<String, UserRecord> users = new ConcurrentHashMap<>();

    public InMemoryUserRepository(PasswordEncoder passwordEncoder) {
        UserRecord demoUser = new UserRecord(
                "user-001",
                "demo@example.com",
                passwordEncoder.encode("password123"),
                "Demo User",
                "Medical Digital Model",
                UserRole.USER,
                1);
        users.put(demoUser.userId(), demoUser);
    }

    public Optional<UserRecord> findByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.email().equalsIgnoreCase(email))
                .findFirst();
    }

    public Optional<UserRecord> findById(String userId) {
        return Optional.ofNullable(users.get(userId));
    }
}
