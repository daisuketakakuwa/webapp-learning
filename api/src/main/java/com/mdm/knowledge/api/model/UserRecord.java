package com.mdm.knowledge.api.model;

public record UserRecord(
        String userId,
        String email,
        String passwordHash,
        String displayName,
        String organizationName,
        UserRole role,
        int authVersion) {
}
