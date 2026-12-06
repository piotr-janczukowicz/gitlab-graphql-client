package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOrganizationSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    DESCRIPTION_ASC("DESCRIPTION_ASC"),
    DESCRIPTION_DESC("DESCRIPTION_DESC"),
    DEFAULT_RATE_ASC("DEFAULT_RATE_ASC"),
    DEFAULT_RATE_DESC("DEFAULT_RATE_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabOrganizationSort> VALUE_INDEX =
            EnumUtils.index(GitLabOrganizationSort.class, GitLabOrganizationSort::value);

    private final String value;

    GitLabOrganizationSort(final String value) {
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
    public static GitLabOrganizationSort of(final String value) {
        return VALUE_INDEX.require(value, "organization sort");
    }
}
