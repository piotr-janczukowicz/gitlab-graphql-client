package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabComplianceFrameworkSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    UPDATED_AT_ASC("UPDATED_AT_ASC"),
    UPDATED_AT_DESC("UPDATED_AT_DESC");

    private static final EnumUtils.ValueIndex<GitLabComplianceFrameworkSort> VALUE_INDEX =
            EnumUtils.index(GitLabComplianceFrameworkSort.class, GitLabComplianceFrameworkSort::value);

    private final String value;

    GitLabComplianceFrameworkSort(final String value) {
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
    public static GitLabComplianceFrameworkSort of(final String value) {
        return VALUE_INDEX.require(value, "compliance framework sort");
    }
}
