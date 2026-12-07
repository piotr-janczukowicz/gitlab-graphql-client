package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactRegistryTrialState {
    @Experimental
    ELIGIBLE("ELIGIBLE"),
    @Experimental
    NOT_ELIGIBLE("NOT_ELIGIBLE"),
    @Experimental
    ACTIVE("ACTIVE"),
    @Experimental
    ENDED("ENDED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabArtifactRegistryTrialState> VALUE_INDEX =
            EnumUtils.index(GitLabArtifactRegistryTrialState.class, GitLabArtifactRegistryTrialState::value);

    private final String value;

    GitLabArtifactRegistryTrialState(final String value) {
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
    public static GitLabArtifactRegistryTrialState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
