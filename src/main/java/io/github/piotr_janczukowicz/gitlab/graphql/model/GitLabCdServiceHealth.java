package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCdServiceHealth {
    UNKNOWN("UNKNOWN"),
    HEALTHY("HEALTHY"),
    DEGRADED("DEGRADED"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCdServiceHealth> VALUE_INDEX =
            EnumUtils.index(GitLabCdServiceHealth.class, GitLabCdServiceHealth::value);

    private final String value;

    GitLabCdServiceHealth(final String value) {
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
    public static GitLabCdServiceHealth of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
