package dev.snaik.review_buddy.users.domain.models;

import java.time.Instant;

public record UserDto(Long id, String name, String email, Role role, Instant createdAt) {}
