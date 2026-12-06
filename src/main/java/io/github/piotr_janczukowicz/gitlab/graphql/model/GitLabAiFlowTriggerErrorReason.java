package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiFlowTriggerErrorReason {
    INSUFFICIENT_SERVICE_ACCOUNT_ACCESS("INSUFFICIENT_SERVICE_ACCOUNT_ACCESS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiFlowTriggerErrorReason> VALUE_INDEX =
            EnumUtils.index(GitLabAiFlowTriggerErrorReason.class, GitLabAiFlowTriggerErrorReason::value);

    private final String value;

    GitLabAiFlowTriggerErrorReason(final String value) {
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
    public static GitLabAiFlowTriggerErrorReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
