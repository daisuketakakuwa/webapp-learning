package com.mdm.knowledge.api.dto;

import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.model.UserRecord;
import com.mdm.knowledge.api.model.UserRole;

public record UserDto(
        String userId,
        String email,
        String displayName,
        String organizationName,
        UserRole role) {

    public static UserDto from(UserRecord user) {
        return new UserDto(user.userId(), user.email(), user.displayName(), user.organizationName(), user.role());
    }

    public static UserDto from(AuthenticatedUser user) {
        return new UserDto(user.userId(), user.email(), user.displayName(), user.organizationName(), user.role());
    }
}
