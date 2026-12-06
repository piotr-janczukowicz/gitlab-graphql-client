package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoWorkflowsWorkflowSort {
    STATUS_ASC("STATUS_ASC"),
    STATUS_DESC("STATUS_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowsWorkflowSort> VALUE_INDEX =
            EnumUtils.index(GitLabDuoWorkflowsWorkflowSort.class, GitLabDuoWorkflowsWorkflowSort::value);

    private final String value;

    GitLabDuoWorkflowsWorkflowSort(final String value) {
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
    public static GitLabDuoWorkflowsWorkflowSort of(final String value) {
        return VALUE_INDEX.require(value, "duo workflows workflow sort");
    }
}
