package dev.snaik.review_buddy.users.domain.models;

public record UserCredentialsDto(Long id, String name, String email, String password, Role role) {}
