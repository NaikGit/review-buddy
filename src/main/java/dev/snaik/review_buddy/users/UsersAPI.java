package dev.snaik.review_buddy.users;

import dev.snaik.review_buddy.users.config.AuthUtils;
import dev.snaik.review_buddy.users.domain.UserService;
import dev.snaik.review_buddy.users.domain.models.UserDto;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class UsersAPI {
    private final UserService userService;

    UsersAPI(UserService userService) {
        this.userService = userService;
    }

    public Optional<UserDto> findById(Long id) {
        return userService.findById(id);
    }

    public Optional<String> getCurrentUserName() {
        return getCurrentUserId().flatMap(userService::findById).map(UserDto::name);
    }

    public Optional<Long> getCurrentUserId() {
        return Optional.ofNullable(AuthUtils.getCurrentUserId());
    }
}
