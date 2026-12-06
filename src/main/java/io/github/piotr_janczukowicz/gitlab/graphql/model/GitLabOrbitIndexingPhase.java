package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrbitIndexingPhase {
    NOT_STARTED("NOT_STARTED"),
    SYNCING("SYNCING"),
    READY("READY"),
    ERROR("ERROR"),
    UNKNOWN("UNKNOWN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrbitIndexingPhase> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitIndexingPhase.class, GitLabOrbitIndexingPhase::value);

    private final String value;

    GitLabOrbitIndexingPhase(final String value) {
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
    public static GitLabOrbitIndexingPhase of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
