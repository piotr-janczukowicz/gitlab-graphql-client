package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrbitAccessState {
    @Experimental
    NOT_CONFIGURED("NOT_CONFIGURED"),
    @Experimental
    UNLICENSED("UNLICENSED"),
    @Experimental
    TRIAL_ELIGIBLE("TRIAL_ELIGIBLE"),
    @Experimental
    TRIAL_ACTIVE("TRIAL_ACTIVE"),
    @Experimental
    TRIAL_ENDED("TRIAL_ENDED"),
    @Experimental
    TRIAL_NOT_ELIGIBLE("TRIAL_NOT_ELIGIBLE"),
    @Experimental
    TRIAL_STATUS_UNAVAILABLE("TRIAL_STATUS_UNAVAILABLE"),
    @Experimental
    LICENSED("LICENSED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrbitAccessState> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitAccessState.class, GitLabOrbitAccessState::value);

    private final String value;

    GitLabOrbitAccessState(final String value) {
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
    public static GitLabOrbitAccessState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
