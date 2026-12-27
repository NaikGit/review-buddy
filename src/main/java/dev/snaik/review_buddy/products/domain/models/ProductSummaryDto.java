package dev.snaik.review_buddy.products.domain.models;

/**
 * A product as shown on the listing page.
 *
 * <p>{@code rating} is a placeholder until reviews exist: every product reports {@link #STATIC_RATING}.
 */
public record ProductSummaryDto(
        Long id, String name, String tagline, CategoryDto category, String imageUrl, int rating) {
    public static final int MAX_RATING = 5;
    public static final int STATIC_RATING = 4;
}
