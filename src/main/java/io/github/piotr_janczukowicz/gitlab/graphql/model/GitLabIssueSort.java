package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIssueSort {
    DUE_DATE_ASC("DUE_DATE_ASC"),
    DUE_DATE_DESC("DUE_DATE_DESC"),
    RELATIVE_POSITION_ASC("RELATIVE_POSITION_ASC"),
    SEVERITY_ASC("SEVERITY_ASC"),
    SEVERITY_DESC("SEVERITY_DESC"),
    TITLE_ASC("TITLE_ASC"),
    TITLE_DESC("TITLE_DESC"),
    POPULARITY_ASC("POPULARITY_ASC"),
    POPULARITY_DESC("POPULARITY_DESC"),
    ESCALATION_STATUS_ASC("ESCALATION_STATUS_ASC"),
    ESCALATION_STATUS_DESC("ESCALATION_STATUS_DESC"),
    CLOSED_AT_ASC("CLOSED_AT_ASC"),
    CLOSED_AT_DESC("CLOSED_AT_DESC"),
    WEIGHT_ASC("WEIGHT_ASC"),
    WEIGHT_DESC("WEIGHT_DESC"),
    PUBLISHED_ASC("PUBLISHED_ASC"),
    PUBLISHED_DESC("PUBLISHED_DESC"),
    SLA_DUE_AT_ASC("SLA_DUE_AT_ASC"),
    SLA_DUE_AT_DESC("SLA_DUE_AT_DESC"),
    BLOCKING_ISSUES_ASC("BLOCKING_ISSUES_ASC"),
    BLOCKING_ISSUES_DESC("BLOCKING_ISSUES_DESC"),
    HEALTH_STATUS_ASC("HEALTH_STATUS_ASC"),
    HEALTH_STATUS_DESC("HEALTH_STATUS_DESC"),
    @Experimental
    STATUS_ASC("STATUS_ASC"),
    @Experimental
    STATUS_DESC("STATUS_DESC"),
    PRIORITY_ASC("PRIORITY_ASC"),
    PRIORITY_DESC("PRIORITY_DESC"),
    LABEL_PRIORITY_ASC("LABEL_PRIORITY_ASC"),
    LABEL_PRIORITY_DESC("LABEL_PRIORITY_DESC"),
    MILESTONE_DUE_ASC("MILESTONE_DUE_ASC"),
    MILESTONE_DUE_DESC("MILESTONE_DUE_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabIssueSort> VALUE_INDEX =
            EnumUtils.index(GitLabIssueSort.class, constant -> constant.value);

    private final String value;

    GitLabIssueSort(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabIssueSort of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
