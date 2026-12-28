package dev.snaik.review_buddy.users.domain;

import org.springframework.modulith.NamedInterface;

@NamedInterface("users-public-api")
public record CreateUserCmd(String name, String email, String password, Role role) {}
