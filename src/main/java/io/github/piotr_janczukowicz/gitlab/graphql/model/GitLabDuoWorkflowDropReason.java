package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDuoWorkflowDropReason {
    JOB_FAILED("JOB_FAILED"),
    NO_STATUS_REPORTED("NO_STATUS_REPORTED"),
    NO_ACTIVITY("NO_ACTIVITY"),
    WORKLOAD_NOT_CREATED("WORKLOAD_NOT_CREATED"),
    API_REPORTED("API_REPORTED"),
    PRECONDITIONS_NOT_MET("PRECONDITIONS_NOT_MET"),
    COMPUTE_MINUTES_USED_UP("COMPUTE_MINUTES_USED_UP"),
    COULD_NOT_PREPARE_SESSION("COULD_NOT_PREPARE_SESSION"),
    START_FAILED("START_FAILED"),
    TOKEN_REJECTED("TOKEN_REJECTED"),
    TOOL_RULES_UNAVAILABLE("TOOL_RULES_UNAVAILABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowDropReason> VALUE_INDEX =
            EnumUtils.index(GitLabDuoWorkflowDropReason.class, GitLabDuoWorkflowDropReason::value);

    private final String value;

    GitLabDuoWorkflowDropReason(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabDuoWorkflowDropReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
