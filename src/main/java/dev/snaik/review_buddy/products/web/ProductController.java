package dev.snaik.review_buddy.products.web;

import dev.snaik.review_buddy.products.domain.ProductService;
import dev.snaik.review_buddy.products.domain.models.ProductSearchCriteria;
import dev.snaik.review_buddy.products.domain.models.ProductSort;
import dev.snaik.review_buddy.products.domain.models.ProductSummaryDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
class ProductController {
    private final ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    String listProducts(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "sort", required = false) String sort,
            @RequestParam(name = "page", defaultValue = "1") int page,
            Model model) {
        var criteria = new ProductSearchCriteria(query, category, ProductSort.fromParam(sort), page);
        model.addAttribute("criteria", criteria);
        model.addAttribute("urls", new ProductListUrls(criteria));
        model.addAttribute("products", productService.findProducts(criteria));
        model.addAttribute("categories", productService.findCategories());
        model.addAttribute("sortOptions", ProductSort.values());
        model.addAttribute("maxRating", ProductSummaryDto.MAX_RATING);
        return "products/list";
    }
}
