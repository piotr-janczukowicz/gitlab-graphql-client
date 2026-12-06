package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPipelineScheduleSort {
    ID_DESC("ID_DESC"),
    ID_ASC("ID_ASC"),
    DESCRIPTION_DESC("DESCRIPTION_DESC"),
    DESCRIPTION_ASC("DESCRIPTION_ASC"),
    REF_DESC("REF_DESC"),
    REF_ASC("REF_ASC"),
    NEXT_RUN_AT_DESC("NEXT_RUN_AT_DESC"),
    NEXT_RUN_AT_ASC("NEXT_RUN_AT_ASC"),
    CREATED_AT_DESC("CREATED_AT_DESC"),
    CREATED_AT_ASC("CREATED_AT_ASC"),
    UPDATED_AT_DESC("UPDATED_AT_DESC"),
    UPDATED_AT_ASC("UPDATED_AT_ASC");

    private static final EnumUtils.ValueIndex<GitLabPipelineScheduleSort> VALUE_INDEX =
            EnumUtils.index(GitLabPipelineScheduleSort.class, GitLabPipelineScheduleSort::value);

    private final String value;

    GitLabPipelineScheduleSort(final String value) {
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
    public static GitLabPipelineScheduleSort of(final String value) {
        return VALUE_INDEX.require(value, "pipeline schedule sort");
    }
}
