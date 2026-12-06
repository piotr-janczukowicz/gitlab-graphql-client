package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogItemsSort {
    CATALOG_PRIORITY("CATALOG_PRIORITY"),
    STAR_COUNT_ASC("STAR_COUNT_ASC"),
    STAR_COUNT_DESC("STAR_COUNT_DESC"),
    USAGE_COUNT_ASC("USAGE_COUNT_ASC"),
    USAGE_COUNT_DESC("USAGE_COUNT_DESC");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogItemsSort> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogItemsSort.class, GitLabAiCatalogItemsSort::value);

    private final String value;

    GitLabAiCatalogItemsSort(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabAiCatalogItemsSort of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog items sort");
    }
}
