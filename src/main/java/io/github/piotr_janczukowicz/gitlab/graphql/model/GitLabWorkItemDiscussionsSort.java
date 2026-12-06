package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemDiscussionsSort {
    CREATED_ASC("CREATED_ASC"),
    CREATED_DESC("CREATED_DESC");

    private static final EnumUtils.ValueIndex<GitLabWorkItemDiscussionsSort> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemDiscussionsSort.class, GitLabWorkItemDiscussionsSort::value);

    private final String value;

    GitLabWorkItemDiscussionsSort(final String value) {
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
    public static GitLabWorkItemDiscussionsSort of(final String value) {
        return VALUE_INDEX.require(value, "work item discussions sort");
    }
}
