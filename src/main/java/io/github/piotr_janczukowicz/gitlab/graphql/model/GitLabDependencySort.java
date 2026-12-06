package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDependencySort {
    NAME_DESC("NAME_DESC"),
    NAME_ASC("NAME_ASC"),
    PACKAGER_DESC("PACKAGER_DESC"),
    PACKAGER_ASC("PACKAGER_ASC"),
    SEVERITY_DESC("SEVERITY_DESC"),
    SEVERITY_ASC("SEVERITY_ASC"),
    LICENSE_ASC("LICENSE_ASC"),
    LICENSE_DESC("LICENSE_DESC");

    private static final EnumUtils.ValueIndex<GitLabDependencySort> VALUE_INDEX =
            EnumUtils.index(GitLabDependencySort.class, GitLabDependencySort::value);

    private final String value;

    GitLabDependencySort(final String value) {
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
    public static GitLabDependencySort of(final String value) {
        return VALUE_INDEX.require(value, "dependency sort");
    }
}
