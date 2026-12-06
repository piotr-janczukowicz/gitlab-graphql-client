package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTodoSort {
    LABEL_PRIORITY_ASC("LABEL_PRIORITY_ASC"),
    LABEL_PRIORITY_DESC("LABEL_PRIORITY_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabTodoSort> VALUE_INDEX =
            EnumUtils.index(GitLabTodoSort.class, GitLabTodoSort::value);

    private final String value;

    GitLabTodoSort(final String value) {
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
    public static GitLabTodoSort of(final String value) {
        return VALUE_INDEX.require(value, "todo sort");
    }
}
