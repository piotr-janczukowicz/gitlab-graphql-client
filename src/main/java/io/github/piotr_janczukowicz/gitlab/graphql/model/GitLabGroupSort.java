package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupSort {
    SIMILARITY("SIMILARITY"),
    CREATED_AT_ASC("CREATED_AT_ASC"),
    CREATED_AT_DESC("CREATED_AT_DESC"),
    UPDATED_AT_ASC("UPDATED_AT_ASC"),
    UPDATED_AT_DESC("UPDATED_AT_DESC"),
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    PATH_ASC("PATH_ASC"),
    PATH_DESC("PATH_DESC"),
    ID_ASC("ID_ASC"),
    ID_DESC("ID_DESC");

    private static final EnumUtils.ValueIndex<GitLabGroupSort> VALUE_INDEX =
            EnumUtils.index(GitLabGroupSort.class, GitLabGroupSort::value);

    private final String value;

    GitLabGroupSort(final String value) {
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
    public static GitLabGroupSort of(final String value) {
        return VALUE_INDEX.require(value, "group sort");
    }
}
