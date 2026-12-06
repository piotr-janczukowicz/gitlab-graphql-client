package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCdRolloutStatus {
    ACTIVE("ACTIVE"),
    SUCCEEDED("SUCCEEDED"),
    FAILED("FAILED");

    private static final EnumUtils.ValueIndex<GitLabCdRolloutStatus> VALUE_INDEX =
            EnumUtils.index(GitLabCdRolloutStatus.class, GitLabCdRolloutStatus::value);

    private final String value;

    GitLabCdRolloutStatus(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabCdRolloutStatus of(final String value) {
        return VALUE_INDEX.require(value, "cd rollout status");
    }
}
