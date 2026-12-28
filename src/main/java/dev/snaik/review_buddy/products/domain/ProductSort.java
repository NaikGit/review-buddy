package dev.snaik.review_buddy.products.domain;

import java.util.Arrays;
import org.springframework.modulith.NamedInterface;

/** Sort orders offered on the product listing. {@code param} is the value used in the URL. */
@NamedInterface("products-public-api")
public enum ProductSort {
    NEWEST("newest", "Newest first"),
    OLDEST("oldest", "Oldest first"),
    NAME_ASC("name", "Name A–Z"),
    NAME_DESC("name-desc", "Name Z–A");

    private final String param;
    private final String label;

    ProductSort(String param, String label) {
        this.param = param;
        this.label = label;
    }

    public String param() {
        return param;
    }

    public String label() {
        return label;
    }

    /** Parses a URL value; anything unknown or missing falls back to {@link #NEWEST}. */
    public static ProductSort fromParam(String value) {
        return Arrays.stream(values())
                .filter(s -> s.param.equalsIgnoreCase(value))
                .findFirst()
                .orElse(NEWEST);
    }
}
