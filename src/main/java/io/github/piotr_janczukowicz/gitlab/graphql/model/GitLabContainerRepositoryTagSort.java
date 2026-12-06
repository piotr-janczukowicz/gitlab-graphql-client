package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerRepositoryTagSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    PUBLISHED_AT_ASC("PUBLISHED_AT_ASC"),
    PUBLISHED_AT_DESC("PUBLISHED_AT_DESC");

    private static final EnumUtils.ValueIndex<GitLabContainerRepositoryTagSort> VALUE_INDEX =
            EnumUtils.index(GitLabContainerRepositoryTagSort.class, GitLabContainerRepositoryTagSort::value);

    private final String value;

    GitLabContainerRepositoryTagSort(final String value) {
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
    public static GitLabContainerRepositoryTagSort of(final String value) {
        return VALUE_INDEX.require(value, "container repository tag sort");
    }
}
