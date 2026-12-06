package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiFlowTriggerSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    CREATED_ASC("CREATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    UPDATED_DESC("UPDATED_DESC"),
    LAST_RUN_ASC("LAST_RUN_ASC"),
    LAST_RUN_DESC("LAST_RUN_DESC"),
    TOTAL_RUNS_ASC("TOTAL_RUNS_ASC"),
    TOTAL_RUNS_DESC("TOTAL_RUNS_DESC");

    private static final EnumUtils.ValueIndex<GitLabAiFlowTriggerSort> VALUE_INDEX =
            EnumUtils.index(GitLabAiFlowTriggerSort.class, GitLabAiFlowTriggerSort::value);

    private final String value;

    GitLabAiFlowTriggerSort(final String value) {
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
    public static GitLabAiFlowTriggerSort of(final String value) {
        return VALUE_INDEX.require(value, "ai flow trigger sort");
    }
}
