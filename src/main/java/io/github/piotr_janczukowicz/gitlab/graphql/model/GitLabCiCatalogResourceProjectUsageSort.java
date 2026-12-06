package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiCatalogResourceProjectUsageSort {
    OLDEST_VERSION_ASC("OLDEST_VERSION_ASC"),
    OLDEST_VERSION_DESC("OLDEST_VERSION_DESC"),
    VERSION_ASC("VERSION_ASC"),
    VERSION_DESC("VERSION_DESC"),
    LAST_USED_ASC("LAST_USED_ASC"),
    LAST_USED_DESC("LAST_USED_DESC"),
    PROJECT_NAME_ASC("PROJECT_NAME_ASC"),
    PROJECT_NAME_DESC("PROJECT_NAME_DESC");

    private static final EnumUtils.ValueIndex<GitLabCiCatalogResourceProjectUsageSort> VALUE_INDEX = EnumUtils.index(
            GitLabCiCatalogResourceProjectUsageSort.class, GitLabCiCatalogResourceProjectUsageSort::value);

    private final String value;

    GitLabCiCatalogResourceProjectUsageSort(final String value) {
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
    public static GitLabCiCatalogResourceProjectUsageSort of(final String value) {
        return VALUE_INDEX.require(value, "ci catalog resource project usage sort");
    }
}
