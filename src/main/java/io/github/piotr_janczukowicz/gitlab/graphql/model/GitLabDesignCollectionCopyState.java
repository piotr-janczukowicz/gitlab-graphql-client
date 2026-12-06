package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDesignCollectionCopyState {
    READY("READY"),
    IN_PROGRESS("IN_PROGRESS"),
    ERROR("ERROR"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDesignCollectionCopyState> VALUE_INDEX =
            EnumUtils.index(GitLabDesignCollectionCopyState.class, GitLabDesignCollectionCopyState::value);

    private final String value;

    GitLabDesignCollectionCopyState(final String value) {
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
    public static GitLabDesignCollectionCopyState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
