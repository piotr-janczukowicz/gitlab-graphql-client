package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSort {
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabSort> VALUE_INDEX =
            EnumUtils.index(GitLabSort.class, GitLabSort::value);

    private final String value;

    GitLabSort(final String value) {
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
    public static GitLabSort of(final String value) {
        return VALUE_INDEX.require(value, "sort");
    }
}
