package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCdRolloutEnvironmentState {
    PENDING("PENDING"),
    IN_PROGRESS("IN_PROGRESS"),
    PAUSED("PAUSED"),
    COMPLETED("COMPLETED"),
    FAILED("FAILED"),
    CANCELLED("CANCELLED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCdRolloutEnvironmentState> VALUE_INDEX =
            EnumUtils.index(GitLabCdRolloutEnvironmentState.class, GitLabCdRolloutEnvironmentState::value);

    private final String value;

    GitLabCdRolloutEnvironmentState(final String value) {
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
    public static GitLabCdRolloutEnvironmentState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
