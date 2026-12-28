package dev.snaik.review_buddy.users.domain;

import java.time.Instant;
import org.springframework.modulith.NamedInterface;

@NamedInterface("users-public-api")
public record UserDto(Long id, String name, String email, Role role, Instant createdAt) {}
