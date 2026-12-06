package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabEpicSort {
    START_DATE_DESC("START_DATE_DESC"),
    START_DATE_ASC("START_DATE_ASC"),
    END_DATE_DESC("END_DATE_DESC"),
    END_DATE_ASC("END_DATE_ASC"),
    TITLE_DESC("TITLE_DESC"),
    TITLE_ASC("TITLE_ASC"),
    CREATED_AT_ASC("CREATED_AT_ASC"),
    CREATED_AT_DESC("CREATED_AT_DESC"),
    UPDATED_AT_ASC("UPDATED_AT_ASC"),
    UPDATED_AT_DESC("UPDATED_AT_DESC");

    private static final EnumUtils.ValueIndex<GitLabEpicSort> VALUE_INDEX =
            EnumUtils.index(GitLabEpicSort.class, GitLabEpicSort::value);

    private final String value;

    GitLabEpicSort(final String value) {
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
    public static GitLabEpicSort of(final String value) {
        return VALUE_INDEX.require(value, "epic sort");
    }
}
