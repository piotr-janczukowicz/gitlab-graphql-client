package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiVariableSort {
    KEY_ASC("KEY_ASC"),
    KEY_DESC("KEY_DESC");

    private static final EnumUtils.ValueIndex<GitLabCiVariableSort> VALUE_INDEX =
            EnumUtils.index(GitLabCiVariableSort.class, GitLabCiVariableSort::value);

    private final String value;

    GitLabCiVariableSort(final String value) {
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
    public static GitLabCiVariableSort of(final String value) {
        return VALUE_INDEX.require(value, "ci variable sort");
    }
}
