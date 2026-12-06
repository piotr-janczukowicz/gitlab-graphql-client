package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMergeRequestNewState {
    OPEN("OPEN"),
    CLOSED("CLOSED");

    private static final EnumUtils.ValueIndex<GitLabMergeRequestNewState> VALUE_INDEX =
            EnumUtils.index(GitLabMergeRequestNewState.class, GitLabMergeRequestNewState::value);

    private final String value;

    GitLabMergeRequestNewState(final String value) {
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
    public static GitLabMergeRequestNewState of(final String value) {
        return VALUE_INDEX.require(value, "merge request new state");
    }
}
