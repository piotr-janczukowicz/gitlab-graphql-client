package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactCentralTrialState {
    @Experimental
    ELIGIBLE("ELIGIBLE"),
    @Experimental
    NOT_ELIGIBLE("NOT_ELIGIBLE"),
    @Experimental
    ACTIVE("ACTIVE"),
    @Experimental
    ENDED("ENDED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabArtifactCentralTrialState> VALUE_INDEX =
            EnumUtils.index(GitLabArtifactCentralTrialState.class, GitLabArtifactCentralTrialState::value);

    private final String value;

    GitLabArtifactCentralTrialState(final String value) {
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
    public static GitLabArtifactCentralTrialState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
