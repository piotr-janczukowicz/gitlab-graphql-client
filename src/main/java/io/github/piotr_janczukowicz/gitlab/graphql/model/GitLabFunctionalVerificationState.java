package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabFunctionalVerificationState {
    NOT_RUN("NOT_RUN"),
    RUNNING("RUNNING"),
    PASSED("PASSED"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabFunctionalVerificationState> VALUE_INDEX =
            EnumUtils.index(GitLabFunctionalVerificationState.class, GitLabFunctionalVerificationState::value);

    private final String value;

    GitLabFunctionalVerificationState(final String value) {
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
    public static GitLabFunctionalVerificationState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
