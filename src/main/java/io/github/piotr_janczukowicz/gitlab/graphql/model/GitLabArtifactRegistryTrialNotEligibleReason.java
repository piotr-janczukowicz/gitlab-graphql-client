package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactRegistryTrialNotEligibleReason {
    @Experimental
    NO_TOP_LEVEL_GROUP("NO_TOP_LEVEL_GROUP"),
    @Experimental
    MULTIPLE_TOP_LEVEL_GROUPS("MULTIPLE_TOP_LEVEL_GROUPS"),
    @Experimental
    NOT_OFFERED("NOT_OFFERED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabArtifactRegistryTrialNotEligibleReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabArtifactRegistryTrialNotEligibleReason.class,
                    GitLabArtifactRegistryTrialNotEligibleReason::value);

    private final String value;

    GitLabArtifactRegistryTrialNotEligibleReason(final String value) {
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
    public static GitLabArtifactRegistryTrialNotEligibleReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
