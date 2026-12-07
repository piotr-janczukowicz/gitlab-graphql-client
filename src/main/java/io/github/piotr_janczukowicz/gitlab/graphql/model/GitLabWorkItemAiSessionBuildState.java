package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabWorkItemAiSessionBuildState {
    DEVELOPING("DEVELOPING"),
    AWAITING_INPUT("AWAITING_INPUT"),
    UPDATING("UPDATING"),
    FAILED("FAILED"),
    CANCELED("CANCELED"),
    NEEDS_ATTENTION("NEEDS_ATTENTION"),
    READY_FOR_REVIEW("READY_FOR_REVIEW"),
    IN_REVIEW("IN_REVIEW"),
    MERGED("MERGED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemAiSessionBuildState> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemAiSessionBuildState.class, GitLabWorkItemAiSessionBuildState::value);

    private final String value;

    GitLabWorkItemAiSessionBuildState(final String value) {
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
    public static GitLabWorkItemAiSessionBuildState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
