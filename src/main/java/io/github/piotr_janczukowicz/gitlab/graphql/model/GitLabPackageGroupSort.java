package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackageGroupSort {
    PROJECT_PATH_DESC("PROJECT_PATH_DESC"),
    PROJECT_PATH_ASC("PROJECT_PATH_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    NAME_DESC("NAME_DESC"),
    NAME_ASC("NAME_ASC"),
    VERSION_DESC("VERSION_DESC"),
    VERSION_ASC("VERSION_ASC"),
    TYPE_DESC("TYPE_DESC"),
    TYPE_ASC("TYPE_ASC");

    private static final EnumUtils.ValueIndex<GitLabPackageGroupSort> VALUE_INDEX =
            EnumUtils.index(GitLabPackageGroupSort.class, GitLabPackageGroupSort::value);

    private final String value;

    GitLabPackageGroupSort(final String value) {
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
    public static GitLabPackageGroupSort of(final String value) {
        return VALUE_INDEX.require(value, "package group sort");
    }
}
