package com.mdm.knowledge.api.model;

public record JwtUserClaims(
        String userId,
        String email,
        String displayName,
        String organizationName,
        UserRole role,
        int authVersion) {
}
