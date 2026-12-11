package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemSort {
    @Experimental
    CLOSED_AT_ASC("CLOSED_AT_ASC"),
    @Experimental
    CLOSED_AT_DESC("CLOSED_AT_DESC"),
    @Experimental
    ESCALATION_STATUS_ASC("ESCALATION_STATUS_ASC"),
    @Experimental
    ESCALATION_STATUS_DESC("ESCALATION_STATUS_DESC"),
    @Experimental
    POPULARITY_ASC("POPULARITY_ASC"),
    @Experimental
    POPULARITY_DESC("POPULARITY_DESC"),
    @Experimental
    PRIORITY_ASC("PRIORITY_ASC"),
    @Experimental
    PRIORITY_DESC("PRIORITY_DESC"),
    @Experimental
    RELATIVE_POSITION_ASC("RELATIVE_POSITION_ASC"),
    @Experimental
    SEVERITY_ASC("SEVERITY_ASC"),
    @Experimental
    SEVERITY_DESC("SEVERITY_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    TITLE_ASC("TITLE_ASC"),
    TITLE_DESC("TITLE_DESC"),
    @Experimental
    HEALTH_STATUS_ASC("HEALTH_STATUS_ASC"),
    @Experimental
    HEALTH_STATUS_DESC("HEALTH_STATUS_DESC"),
    LABEL_PRIORITY_ASC("LABEL_PRIORITY_ASC"),
    LABEL_PRIORITY_DESC("LABEL_PRIORITY_DESC"),
    BLOCKING_ISSUES_ASC("BLOCKING_ISSUES_ASC"),
    BLOCKING_ISSUES_DESC("BLOCKING_ISSUES_DESC"),
    MILESTONE_DUE_ASC("MILESTONE_DUE_ASC"),
    MILESTONE_DUE_DESC("MILESTONE_DUE_DESC"),
    @Experimental
    START_DATE_ASC("START_DATE_ASC"),
    @Experimental
    START_DATE_DESC("START_DATE_DESC"),
    @Experimental
    DUE_DATE_ASC("DUE_DATE_ASC"),
    @Experimental
    DUE_DATE_DESC("DUE_DATE_DESC"),
    @Experimental
    STATUS_ASC("STATUS_ASC"),
    @Experimental
    STATUS_DESC("STATUS_DESC"),
    @Experimental
    WEIGHT_ASC("WEIGHT_ASC"),
    @Experimental
    WEIGHT_DESC("WEIGHT_DESC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemSort> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemSort.class, constant -> constant.value);

    private final String value;

    GitLabWorkItemSort(final String value) {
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
    public static GitLabWorkItemSort of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
