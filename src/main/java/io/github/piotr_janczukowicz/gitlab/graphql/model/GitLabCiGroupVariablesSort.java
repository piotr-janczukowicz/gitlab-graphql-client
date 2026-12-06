package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiGroupVariablesSort {
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    KEY_DESC("KEY_DESC"),
    KEY_ASC("KEY_ASC");

    private static final EnumUtils.ValueIndex<GitLabCiGroupVariablesSort> VALUE_INDEX =
            EnumUtils.index(GitLabCiGroupVariablesSort.class, GitLabCiGroupVariablesSort::value);

    private final String value;

    GitLabCiGroupVariablesSort(final String value) {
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
    public static GitLabCiGroupVariablesSort of(final String value) {
        return VALUE_INDEX.require(value, "ci group variables sort");
    }
}
