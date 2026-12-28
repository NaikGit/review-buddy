package dev.snaik.review_buddy.products.domain;

import org.springframework.modulith.NamedInterface;

@NamedInterface("products-public-api")
public record CategoryDto(Long id, String name, String slug) {}
