package dev.snaik.review_buddy.users.domain;

public record UserCredentialsDto(Long id, String name, String email, String password, Role role) {}
