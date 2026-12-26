package dev.snaik.review_buddy.users.domain.models;

public record CreateUserCmd(String name, String email, String password, Role role) {}
