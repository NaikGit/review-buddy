package dev.snaik.review_buddy.products.domain;

import dev.snaik.review_buddy.products.domain.models.ProductSearchCriteria;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.Locale;
import org.springframework.data.jpa.domain.Specification;

final class ProductSpecifications {
    private static final char LIKE_ESCAPE = '\\';

    private ProductSpecifications() {}

    static Specification<ProductEntity> matching(ProductSearchCriteria criteria) {
        return (root, query, cb) -> {
            var predicates = new ArrayList<Predicate>();
            if (!criteria.categorySlug().isEmpty()) {
                predicates.add(cb.equal(root.get("category").get("slug"), criteria.categorySlug()));
            }
            if (!criteria.query().isEmpty()) {
                var pattern = "%" + escapeLike(criteria.query().toLowerCase(Locale.ROOT)) + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("name")), pattern, LIKE_ESCAPE),
                        cb.like(cb.lower(root.get("tagline")), pattern, LIKE_ESCAPE),
                        cb.like(cb.lower(root.get("description")), pattern, LIKE_ESCAPE)));
            }
            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }

    /** Makes {@code %}, {@code _} and the escape character match literally. */
    private static String escapeLike(String text) {
        return text.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
