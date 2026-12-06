package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCdRolloutGateStatus {
    APPROVED("APPROVED"),
    REJECTED("REJECTED");

    private static final EnumUtils.ValueIndex<GitLabCdRolloutGateStatus> VALUE_INDEX =
            EnumUtils.index(GitLabCdRolloutGateStatus.class, GitLabCdRolloutGateStatus::value);

    private final String value;

    GitLabCdRolloutGateStatus(final String value) {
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
    public static GitLabCdRolloutGateStatus of(final String value) {
        return VALUE_INDEX.require(value, "cd rollout gate status");
    }
}
