package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGeoRegistrySort {
    ID_ASC("ID_ASC"),
    ID_DESC("ID_DESC"),
    VERIFIED_AT_ASC("VERIFIED_AT_ASC"),
    VERIFIED_AT_DESC("VERIFIED_AT_DESC"),
    LAST_SYNCED_AT_ASC("LAST_SYNCED_AT_ASC"),
    LAST_SYNCED_AT_DESC("LAST_SYNCED_AT_DESC");

    private static final EnumUtils.ValueIndex<GitLabGeoRegistrySort> VALUE_INDEX =
            EnumUtils.index(GitLabGeoRegistrySort.class, GitLabGeoRegistrySort::value);

    private final String value;

    GitLabGeoRegistrySort(final String value) {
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
    public static GitLabGeoRegistrySort of(final String value) {
        return VALUE_INDEX.require(value, "geo registry sort");
    }
}
