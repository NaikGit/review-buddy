package dev.snaik.review_buddy.config;

import dev.snaik.review_buddy.users.UsersAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
class PersistenceConfig {

    @Bean
    AuditorAware<Long> auditorProvider(UsersAPI usersAPI) {
        return usersAPI::getCurrentUserId;
    }
}
