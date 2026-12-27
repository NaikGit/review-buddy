package dev.snaik.review_buddy.products.domain;

import dev.snaik.review_buddy.shared.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
class ProductEntity extends BaseEntity {

    protected ProductEntity() {}

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_id_generator")
    @SequenceGenerator(name = "product_id_generator", sequenceName = "product_id_seq")
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String tagline;

    @Column(nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryEntity category;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTagline() {
        return tagline;
    }

    public String getDescription() {
        return description;
    }

    public CategoryEntity getCategory() {
        return category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Long getCreatedBy() {
        return createdBy;
    }
}
