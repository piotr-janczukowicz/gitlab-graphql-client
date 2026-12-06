package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTimelogSort {
    SPENT_AT_ASC("SPENT_AT_ASC"),
    SPENT_AT_DESC("SPENT_AT_DESC"),
    TIME_SPENT_ASC("TIME_SPENT_ASC"),
    TIME_SPENT_DESC("TIME_SPENT_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabTimelogSort> VALUE_INDEX =
            EnumUtils.index(GitLabTimelogSort.class, GitLabTimelogSort::value);

    private final String value;

    GitLabTimelogSort(final String value) {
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
    public static GitLabTimelogSort of(final String value) {
        return VALUE_INDEX.require(value, "timelog sort");
    }
}
