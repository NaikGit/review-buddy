package dev.snaik.review_buddy.users.domain;

import org.springframework.modulith.NamedInterface;

@NamedInterface("users-public-api")
public enum Role {
    ROLE_USER,
    ROLE_ADMIN;

    public static String getRoleHierarchy() {
        return ROLE_ADMIN.name() + " > " + ROLE_USER.name();
    }
}
