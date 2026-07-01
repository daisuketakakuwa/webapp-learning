package com.mdm.knowledge.api.model;

public record AuthenticatedUser(
        String userId,
        String email,
        String displayName,
        String organizationName,
        UserRole role,
        int authVersion) {

    public static AuthenticatedUser from(UserRecord user) {
        return new AuthenticatedUser(
                user.userId(),
                user.email(),
                user.displayName(),
                user.organizationName(),
                user.role(),
                user.authVersion());
    }
}
