package dev.snaik.review_buddy.products.domain;

import dev.snaik.review_buddy.shared.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "categories")
class CategoryEntity extends BaseEntity {

    protected CategoryEntity() {}

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "category_id_generator")
    @SequenceGenerator(name = "category_id_generator", sequenceName = "category_id_seq")
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    /** URL-safe identifier: lower-case words joined by hyphens, e.g. {@code developer-tools}. */
    @Column(nullable = false, unique = true)
    private String slug;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }
}
