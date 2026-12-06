package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIterationSort {
    CADENCE_AND_DUE_DATE_ASC("CADENCE_AND_DUE_DATE_ASC"),
    CADENCE_AND_DUE_DATE_DESC("CADENCE_AND_DUE_DATE_DESC");

    private static final EnumUtils.ValueIndex<GitLabIterationSort> VALUE_INDEX =
            EnumUtils.index(GitLabIterationSort.class, GitLabIterationSort::value);

    private final String value;

    GitLabIterationSort(final String value) {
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
    public static GitLabIterationSort of(final String value) {
        return VALUE_INDEX.require(value, "iteration sort");
    }
}
