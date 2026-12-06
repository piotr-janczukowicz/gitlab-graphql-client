package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCdRolloutStepState {
    PENDING("PENDING"),
    RUNNING("RUNNING"),
    AWAITING_APPROVAL("AWAITING_APPROVAL"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED"),
    SUCCESS("SUCCESS"),
    FAILED("FAILED"),
    SKIPPED("SKIPPED"),
    CANCELLED("CANCELLED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCdRolloutStepState> VALUE_INDEX =
            EnumUtils.index(GitLabCdRolloutStepState.class, GitLabCdRolloutStepState::value);

    private final String value;

    GitLabCdRolloutStepState(final String value) {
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
    public static GitLabCdRolloutStepState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
