package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiFlowTriggerLastRunStatus {
    PENDING("PENDING"),
    RUNNING("RUNNING"),
    AWAITING_INPUT("AWAITING_INPUT"),
    SUCCEEDED("SUCCEEDED"),
    FAILED("FAILED"),
    CANCELED("CANCELED"),
    SKIPPED("SKIPPED"),
    NEVER("NEVER");

    private static final EnumUtils.ValueIndex<GitLabAiFlowTriggerLastRunStatus> VALUE_INDEX =
            EnumUtils.index(GitLabAiFlowTriggerLastRunStatus.class, GitLabAiFlowTriggerLastRunStatus::value);

    private final String value;

    GitLabAiFlowTriggerLastRunStatus(final String value) {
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
    public static GitLabAiFlowTriggerLastRunStatus of(final String value) {
        return VALUE_INDEX.require(value, "ai flow trigger last run status");
    }
}
