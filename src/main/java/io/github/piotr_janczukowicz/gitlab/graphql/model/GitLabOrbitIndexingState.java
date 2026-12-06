package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrbitIndexingState {
    NOT_STARTED("NOT_STARTED"),
    INDEXING("INDEXING"),
    READY("READY"),
    FAILED("FAILED"),
    UNKNOWN("UNKNOWN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrbitIndexingState> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitIndexingState.class, GitLabOrbitIndexingState::value);

    private final String value;

    GitLabOrbitIndexingState(final String value) {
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
    public static GitLabOrbitIndexingState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
