package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiFlowTriggerRunStatus {
    PENDING("PENDING"),
    RUNNING("RUNNING"),
    AWAITING_INPUT("AWAITING_INPUT"),
    SUCCEEDED("SUCCEEDED"),
    FAILED("FAILED"),
    CANCELED("CANCELED"),
    SKIPPED("SKIPPED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiFlowTriggerRunStatus> VALUE_INDEX =
            EnumUtils.index(GitLabAiFlowTriggerRunStatus.class, GitLabAiFlowTriggerRunStatus::value);

    private final String value;

    GitLabAiFlowTriggerRunStatus(final String value) {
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
    public static GitLabAiFlowTriggerRunStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
