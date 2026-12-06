package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabPolicyScheduleTestRunState {
    PENDING("PENDING"),
    CREATING("CREATING"),
    RUNNING("RUNNING"),
    COMPLETE("COMPLETE"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPolicyScheduleTestRunState> VALUE_INDEX =
            EnumUtils.index(GitLabPolicyScheduleTestRunState.class, GitLabPolicyScheduleTestRunState::value);

    private final String value;

    GitLabPolicyScheduleTestRunState(final String value) {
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
    public static GitLabPolicyScheduleTestRunState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
