package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrbitTurnOnDenialReason {
    @Experimental
    FORBIDDEN("FORBIDDEN"),
    @Experimental
    TRIAL_REQUIRED("TRIAL_REQUIRED"),
    @Experimental
    PURCHASE_REQUIRED("PURCHASE_REQUIRED"),
    @Experimental
    TRIAL_ENDED("TRIAL_ENDED"),
    @Experimental
    UNAVAILABLE("UNAVAILABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrbitTurnOnDenialReason> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitTurnOnDenialReason.class, GitLabOrbitTurnOnDenialReason::value);

    private final String value;

    GitLabOrbitTurnOnDenialReason(final String value) {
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
    public static GitLabOrbitTurnOnDenialReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
