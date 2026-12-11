package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiCatalogBundledResourceSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    LATEST_RELEASED_AT_ASC("LATEST_RELEASED_AT_ASC"),
    LATEST_RELEASED_AT_DESC("LATEST_RELEASED_AT_DESC");

    private static final EnumUtils.ValueIndex<GitLabCiCatalogBundledResourceSort> VALUE_INDEX =
            EnumUtils.index(GitLabCiCatalogBundledResourceSort.class, GitLabCiCatalogBundledResourceSort::value);

    private final String value;

    GitLabCiCatalogBundledResourceSort(final String value) {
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
    public static GitLabCiCatalogBundledResourceSort of(final String value) {
        return VALUE_INDEX.require(value, "ci catalog bundled resource sort");
    }
}
