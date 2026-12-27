package dev.snaik.review_buddy.products.domain;

import dev.snaik.review_buddy.products.domain.models.CategoryDto;
import dev.snaik.review_buddy.products.domain.models.ProductSearchCriteria;
import dev.snaik.review_buddy.products.domain.models.ProductSort;
import dev.snaik.review_buddy.products.domain.models.ProductSummaryDto;
import dev.snaik.review_buddy.shared.PagedResult;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    public static final int PAGE_SIZE = 6;

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    /** Returns one page of products matching the search text and category, in the requested order. */
    @Transactional(readOnly = true)
    public PagedResult<ProductSummaryDto> findProducts(ProductSearchCriteria criteria) {
        var pageable = PageRequest.of(criteria.pageNo() - 1, PAGE_SIZE, toSort(criteria.sort()));
        var page = productRepository.findAll(ProductSpecifications.matching(criteria), pageable);
        return PagedResult.from(page.map(this::toSummary));
    }

    /** All categories, alphabetically by name. */
    @Transactional(readOnly = true)
    public List<CategoryDto> findCategories() {
        return categoryRepository.findAll(Sort.by("name")).stream()
                .map(ProductService::toDto)
                .toList();
    }

    private static Sort toSort(ProductSort sort) {
        // id breaks ties so paging stays stable when values are equal
        return switch (sort) {
            case NEWEST -> Sort.by(Sort.Order.desc("createdAt"), Sort.Order.desc("id"));
            case OLDEST -> Sort.by(Sort.Order.asc("createdAt"), Sort.Order.asc("id"));
            case NAME_ASC -> Sort.by(Sort.Order.asc("name").ignoreCase(), Sort.Order.asc("id"));
            case NAME_DESC -> Sort.by(Sort.Order.desc("name").ignoreCase(), Sort.Order.desc("id"));
        };
    }

    private ProductSummaryDto toSummary(ProductEntity product) {
        return new ProductSummaryDto(
                product.getId(),
                product.getName(),
                product.getTagline(),
                toDto(product.getCategory()),
                product.getImageUrl(),
                ProductSummaryDto.STATIC_RATING);
    }

    private static CategoryDto toDto(CategoryEntity category) {
        return new CategoryDto(category.getId(), category.getName(), category.getSlug());
    }
}
