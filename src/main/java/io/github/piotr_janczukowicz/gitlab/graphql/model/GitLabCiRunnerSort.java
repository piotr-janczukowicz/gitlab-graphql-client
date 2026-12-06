package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiRunnerSort {
    CONTACTED_ASC("CONTACTED_ASC"),
    CONTACTED_DESC("CONTACTED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    TOKEN_EXPIRES_AT_ASC("TOKEN_EXPIRES_AT_ASC"),
    TOKEN_EXPIRES_AT_DESC("TOKEN_EXPIRES_AT_DESC"),
    @Experimental
    MOST_ACTIVE_DESC("MOST_ACTIVE_DESC");

    private static final EnumUtils.ValueIndex<GitLabCiRunnerSort> VALUE_INDEX =
            EnumUtils.index(GitLabCiRunnerSort.class, GitLabCiRunnerSort::value);

    private final String value;

    GitLabCiRunnerSort(final String value) {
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
    public static GitLabCiRunnerSort of(final String value) {
        return VALUE_INDEX.require(value, "ci runner sort");
    }
}
