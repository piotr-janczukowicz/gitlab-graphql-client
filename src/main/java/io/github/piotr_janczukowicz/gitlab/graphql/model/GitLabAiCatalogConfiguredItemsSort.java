package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogConfiguredItemsSort {
    USAGE_COUNT_ASC("USAGE_COUNT_ASC"),
    USAGE_COUNT_DESC("USAGE_COUNT_DESC");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogConfiguredItemsSort> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogConfiguredItemsSort.class, GitLabAiCatalogConfiguredItemsSort::value);

    private final String value;

    GitLabAiCatalogConfiguredItemsSort(final String value) {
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
    public static GitLabAiCatalogConfiguredItemsSort of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog configured items sort");
    }
}
