package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoWorkflowStatus {
    CREATED("CREATED"),
    RUNNING("RUNNING"),
    PAUSED("PAUSED"),
    INPUT_REQUIRED("INPUT_REQUIRED"),
    PLAN_APPROVAL_REQUIRED("PLAN_APPROVAL_REQUIRED"),
    TOOL_CALL_APPROVAL_REQUIRED("TOOL_CALL_APPROVAL_REQUIRED"),
    IDLE("IDLE"),
    STOPPED("STOPPED"),
    FAILED("FAILED"),
    FINISHED("FINISHED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDuoWorkflowStatus.class, constant -> constant.value);

    private final String value;

    GitLabDuoWorkflowStatus(final String value) {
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
    public static GitLabDuoWorkflowStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
