package dev.snaik.review_buddy.products.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import dev.snaik.review_buddy.TestcontainersConfiguration;
import dev.snaik.review_buddy.products.domain.models.CategoryDto;
import dev.snaik.review_buddy.products.domain.models.ProductSummaryDto;
import dev.snaik.review_buddy.shared.PagedResult;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class ProductControllerTests {

    @Autowired
    MockMvcTester mockMvcTester;

    @Test
    void shouldShowFirstPageOfProductsNewestFirstToAnonymousUsers() {
        var result = mockMvcTester.get().uri("/products").exchange();

        assertThat(result).hasStatusOk().hasViewName("products/list");
        var page = productsOf(result);
        assertThat(page.currentPageNo()).isEqualTo(1);
        assertThat(page.totalElements()).isEqualTo(8);
        assertThat(page.totalPages()).isEqualTo(2);
        assertThat(page.hasNextPage()).isTrue();
        assertThat(page.hasPreviousPage()).isFalse();
        assertThat(page.data()).hasSize(6);
        assertThat(page.data().getFirst().name()).isEqualTo("Tallyboard");
        assertThat(page.data()).allSatisfy(p -> assertThat(p.rating()).isEqualTo(4));
        assertThat(result)
                .bodyText()
                .contains("Tallyboard", "Rated 4 out of 5", "Page 1 of 2", "Next →")
                .doesNotContain("← Previous");
    }

    @Test
    void shouldShowRequestedPage() {
        var result = mockMvcTester.get().uri("/products?page=2").exchange();

        assertThat(result).hasStatusOk();
        var page = productsOf(result);
        assertThat(page.currentPageNo()).isEqualTo(2);
        assertThat(names(page)).containsExactly("Marginalia", "Sprout Log");
        assertThat(result).bodyText().contains("Page 2 of 2", "← Previous").doesNotContain("Next →");
    }

    @Test
    void shouldTreatPageBelowOneAsFirstPage() {
        var result = mockMvcTester.get().uri("/products?page=0").exchange();

        assertThat(result).hasStatusOk().bodyText().contains("Page 1 of 2");
    }

    @Test
    void shouldSearchNameTaglineAndDescriptionIgnoringCase() {
        // "fridge" is only in Platewise's tagline, "PULL REQUESTS" in Shipnote's tagline and description
        assertThat(names(
                        productsOf(mockMvcTester.get().uri("/products?q=fridge").exchange())))
                .containsExactly("Platewise");
        assertThat(names(productsOf(mockMvcTester
                        .get()
                        .uri("/products?q={q}", "PULL REQUESTS")
                        .exchange())))
                .containsExactly("Shipnote");
        assertThat(names(productsOf(mockMvcTester.get().uri("/products?q=tally").exchange())))
                .containsExactly("Tallyboard");
    }

    @Test
    void shouldTreatLikeWildcardsInSearchLiterally() {
        var result = mockMvcTester.get().uri("/products?q={q}", "%").exchange();

        assertThat(productsOf(result).totalElements()).isZero();
        assertThat(result).bodyText().contains("No products match your search.");
    }

    @Test
    void shouldFilterByCategorySlug() {
        var result = mockMvcTester.get().uri("/products?category=health").exchange();

        assertThat(names(productsOf(result))).containsExactly("Platewise", "Repmate");
        assertThat(productsOf(result).data())
                .allSatisfy(p -> assertThat(p.category().name()).isEqualTo("Health"));
    }

    @Test
    void shouldListCategoriesByNameWithHyphenatedSlugs() {
        var result = mockMvcTester.get().uri("/products").exchange();

        assertThat(result).model().hasEntrySatisfying("categories", value -> {
            @SuppressWarnings("unchecked")
            var categories = (List<CategoryDto>) value;
            assertThat(categories)
                    .extracting(CategoryDto::name, CategoryDto::slug)
                    .containsExactly(
                            tuple("Analytics", "analytics"),
                            tuple("Developer tools", "developer-tools"),
                            tuple("Finance", "finance"),
                            tuple("Health", "health"),
                            tuple("Lifestyle", "lifestyle"),
                            tuple("Productivity", "productivity"));
        });
        assertThat(result).bodyText().contains("href=\"/products?category=developer-tools\"");
    }

    @Test
    void shouldFilterByMultiWordCategorySlug() {
        var result =
                mockMvcTester.get().uri("/products?category=developer-tools").exchange();

        assertThat(names(productsOf(result))).containsExactly("Shipnote");
    }

    @Test
    void shouldShowNoProductsForUnknownCategorySlug() {
        var result =
                mockMvcTester.get().uri("/products?category=no-such-category").exchange();

        assertThat(productsOf(result).totalElements()).isZero();
        assertThat(result).bodyText().contains("No products match your search.");
    }

    @Test
    void shouldCombineSearchAndCategory() {
        var result = mockMvcTester
                .get()
                .uri("/products?category=productivity&q=five")
                .exchange();

        assertThat(names(productsOf(result))).containsExactly("Tickwise");
    }

    @Test
    void shouldSortByName() {
        var asc = productsOf(mockMvcTester.get().uri("/products?sort=name").exchange());
        assertThat(names(asc))
                .containsExactly("Marginalia", "Platewise", "Receiptly", "Repmate", "Shipnote", "Sprout Log");

        var desc =
                productsOf(mockMvcTester.get().uri("/products?sort=name-desc").exchange());
        assertThat(names(desc).getFirst()).isEqualTo("Tickwise");
    }

    @Test
    void shouldKeepSearchCategoryAndSortInPaginationAndCategoryLinks() {
        var result = mockMvcTester.get().uri("/products?sort=name").exchange();

        assertThat(result)
                .bodyText()
                .contains("href=\"/products?sort=name&amp;page=2\"")
                .contains("href=\"/products?category=health&amp;sort=name\"");
    }

    @SuppressWarnings("unchecked")
    private static PagedResult<ProductSummaryDto> productsOf(MvcTestResult result) {
        assertThat(result).hasStatusOk();
        return (PagedResult<ProductSummaryDto>)
                result.getMvcResult().getModelAndView().getModel().get("products");
    }

    private static List<String> names(PagedResult<ProductSummaryDto> page) {
        return page.data().stream().map(ProductSummaryDto::name).toList();
    }
}
