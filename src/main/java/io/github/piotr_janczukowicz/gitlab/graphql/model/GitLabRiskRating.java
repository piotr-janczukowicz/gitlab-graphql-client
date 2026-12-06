package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabRiskRating {
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH("HIGH"),
    CRITICAL("CRITICAL"),
    UNKNOWN("UNKNOWN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabRiskRating> VALUE_INDEX =
            EnumUtils.index(GitLabRiskRating.class, GitLabRiskRating::value);

    private final String value;

    GitLabRiskRating(final String value) {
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
    public static GitLabRiskRating of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
