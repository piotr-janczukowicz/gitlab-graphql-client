package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabFlowTypeSort {
    SESSIONS_COUNT_ASC("SESSIONS_COUNT_ASC"),
    SESSIONS_COUNT_DESC("SESSIONS_COUNT_DESC"),
    USERS_COUNT_ASC("USERS_COUNT_ASC"),
    USERS_COUNT_DESC("USERS_COUNT_DESC"),
    MEDIAN_TIME_ASC("MEDIAN_TIME_ASC"),
    MEDIAN_TIME_DESC("MEDIAN_TIME_DESC");

    private static final EnumUtils.ValueIndex<GitLabFlowTypeSort> VALUE_INDEX =
            EnumUtils.index(GitLabFlowTypeSort.class, GitLabFlowTypeSort::value);

    private final String value;

    GitLabFlowTypeSort(final String value) {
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
    public static GitLabFlowTypeSort of(final String value) {
        return VALUE_INDEX.require(value, "flow type sort");
    }
}
