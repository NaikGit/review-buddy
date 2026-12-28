package dev.snaik.review_buddy.users.domain;

import org.springframework.modulith.NamedInterface;

@NamedInterface("users-public-api")
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("An account with email " + email + " already exists");
    }
}
