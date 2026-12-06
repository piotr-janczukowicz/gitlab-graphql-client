package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabComplianceViolationSort {
    SEVERITY_LEVEL_DESC("SEVERITY_LEVEL_DESC"),
    SEVERITY_LEVEL_ASC("SEVERITY_LEVEL_ASC"),
    VIOLATION_REASON_DESC("VIOLATION_REASON_DESC"),
    VIOLATION_REASON_ASC("VIOLATION_REASON_ASC"),
    MERGE_REQUEST_TITLE_DESC("MERGE_REQUEST_TITLE_DESC"),
    MERGE_REQUEST_TITLE_ASC("MERGE_REQUEST_TITLE_ASC"),
    MERGED_AT_DESC("MERGED_AT_DESC"),
    MERGED_AT_ASC("MERGED_AT_ASC");

    private static final EnumUtils.ValueIndex<GitLabComplianceViolationSort> VALUE_INDEX =
            EnumUtils.index(GitLabComplianceViolationSort.class, GitLabComplianceViolationSort::value);

    private final String value;

    GitLabComplianceViolationSort(final String value) {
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
    public static GitLabComplianceViolationSort of(final String value) {
        return VALUE_INDEX.require(value, "compliance violation sort");
    }
}
