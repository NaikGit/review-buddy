package dev.snaik.review_buddy.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Enables {@code @CreatedDate}/{@code @LastModifiedDate} on {@link dev.snaik.review_buddy.shared.BaseEntity}.
 *
 * <p>No {@code AuditorAware} is registered: ownership columns such as {@code products.created_by} are set
 * explicitly from the command, so persistence config does not depend on the users module.
 */
@Configuration
@EnableJpaAuditing
class PersistenceConfig {}
