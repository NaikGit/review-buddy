package dev.snaik.review_buddy;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "review-buddy")
@Validated
public record ApplicationProperties() {}
