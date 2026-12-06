package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCdDeploymentState {
    PENDING("PENDING"),
    DEPLOYING("DEPLOYING"),
    HEALTHY("HEALTHY"),
    DEGRADED("DEGRADED"),
    FAILED("FAILED"),
    CANCELLED("CANCELLED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCdDeploymentState> VALUE_INDEX =
            EnumUtils.index(GitLabCdDeploymentState.class, GitLabCdDeploymentState::value);

    private final String value;

    GitLabCdDeploymentState(final String value) {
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
    public static GitLabCdDeploymentState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
