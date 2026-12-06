package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerRepositorySort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabContainerRepositorySort> VALUE_INDEX =
            EnumUtils.index(GitLabContainerRepositorySort.class, GitLabContainerRepositorySort::value);

    private final String value;

    GitLabContainerRepositorySort(final String value) {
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
    public static GitLabContainerRepositorySort of(final String value) {
        return VALUE_INDEX.require(value, "container repository sort");
    }
}
