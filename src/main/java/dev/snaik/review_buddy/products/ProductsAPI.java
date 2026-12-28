package dev.snaik.review_buddy.products;

import dev.snaik.review_buddy.products.domain.CategoryDto;
import dev.snaik.review_buddy.products.domain.ProductSearchCriteria;
import dev.snaik.review_buddy.products.domain.ProductService;
import dev.snaik.review_buddy.products.domain.ProductSummaryDto;
import dev.snaik.review_buddy.shared.PagedResult;
import java.util.List;
import org.springframework.stereotype.Component;

/** Public entry point of the products module for other modules. */
@Component
public class ProductsAPI {
    private final ProductService productService;

    ProductsAPI(ProductService productService) {
        this.productService = productService;
    }

    public PagedResult<ProductSummaryDto> findProducts(ProductSearchCriteria criteria) {
        return productService.findProducts(criteria);
    }

    public List<CategoryDto> findCategories() {
        return productService.findCategories();
    }
}
