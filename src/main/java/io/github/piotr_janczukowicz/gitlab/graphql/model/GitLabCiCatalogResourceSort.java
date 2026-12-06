package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiCatalogResourceSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    LATEST_RELEASED_AT_ASC("LATEST_RELEASED_AT_ASC"),
    LATEST_RELEASED_AT_DESC("LATEST_RELEASED_AT_DESC"),
    CREATED_ASC("CREATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    STAR_COUNT_ASC("STAR_COUNT_ASC"),
    STAR_COUNT_DESC("STAR_COUNT_DESC"),
    USAGE_COUNT_ASC("USAGE_COUNT_ASC"),
    USAGE_COUNT_DESC("USAGE_COUNT_DESC");

    private static final EnumUtils.ValueIndex<GitLabCiCatalogResourceSort> VALUE_INDEX =
            EnumUtils.index(GitLabCiCatalogResourceSort.class, GitLabCiCatalogResourceSort::value);

    private final String value;

    GitLabCiCatalogResourceSort(final String value) {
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
    public static GitLabCiCatalogResourceSort of(final String value) {
        return VALUE_INDEX.require(value, "ci catalog resource sort");
    }
}
