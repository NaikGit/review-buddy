package dev.snaik.review_buddy.products.web;

import dev.snaik.review_buddy.products.domain.models.ProductSearchCriteria;
import dev.snaik.review_buddy.products.domain.models.ProductSort;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Builds listing links that keep the current search, category and sort, leaving out empty or default values.
 * Relative to the context path; templates pass them through {@code @{...}}.
 */
public record ProductListUrls(ProductSearchCriteria criteria) {

    /** The same listing on another page. */
    public String page(int pageNo) {
        return build(criteria.categorySlug(), pageNo);
    }

    /** The first page of another category, by slug; blank means all categories. */
    public String category(String categorySlug) {
        return build(categorySlug, 1);
    }

    private String build(String categorySlug, int pageNo) {
        var uri = UriComponentsBuilder.fromPath("/products");
        if (!criteria.query().isEmpty()) {
            uri.queryParam("q", criteria.query());
        }
        if (categorySlug != null && !categorySlug.isBlank()) {
            uri.queryParam("category", categorySlug);
        }
        if (criteria.sort() != ProductSort.NEWEST) {
            uri.queryParam("sort", criteria.sort().param());
        }
        if (pageNo > 1) {
            uri.queryParam("page", pageNo);
        }
        return uri.encode().build().toUriString();
    }
}
