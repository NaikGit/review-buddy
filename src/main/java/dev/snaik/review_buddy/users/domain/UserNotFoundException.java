package dev.snaik.review_buddy.users.domain;

import org.springframework.modulith.NamedInterface;

@NamedInterface("users-public-api")
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
