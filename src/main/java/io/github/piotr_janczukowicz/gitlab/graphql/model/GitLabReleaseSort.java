package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabReleaseSort {
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    RELEASED_AT_DESC("RELEASED_AT_DESC"),
    RELEASED_AT_ASC("RELEASED_AT_ASC");

    private static final EnumUtils.ValueIndex<GitLabReleaseSort> VALUE_INDEX =
            EnumUtils.index(GitLabReleaseSort.class, GitLabReleaseSort::value);

    private final String value;

    GitLabReleaseSort(final String value) {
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
    public static GitLabReleaseSort of(final String value) {
        return VALUE_INDEX.require(value, "release sort");
    }
}
