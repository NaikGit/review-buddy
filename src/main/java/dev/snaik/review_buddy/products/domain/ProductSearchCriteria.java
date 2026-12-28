package dev.snaik.review_buddy.products.domain;

import org.springframework.modulith.NamedInterface;

/**
 * What the product listing should show.
 *
 * @param query free text matched against name, tagline and description; blank means no text filter
 * @param categorySlug slug of the category to show; blank means all categories
 * @param sort sort order; {@code null} means {@link ProductSort#NEWEST}
 * @param pageNo 1-based page number; values below 1 mean the first page
 */
@NamedInterface("products-public-api")
public record ProductSearchCriteria(String query, String categorySlug, ProductSort sort, int pageNo) {
    public ProductSearchCriteria {
        query = query == null ? "" : query.strip();
        categorySlug = categorySlug == null ? "" : categorySlug.strip();
        sort = sort == null ? ProductSort.NEWEST : sort;
        pageNo = Math.max(pageNo, 1);
    }

    public boolean hasFilters() {
        return !query.isEmpty() || !categorySlug.isEmpty();
    }
}
