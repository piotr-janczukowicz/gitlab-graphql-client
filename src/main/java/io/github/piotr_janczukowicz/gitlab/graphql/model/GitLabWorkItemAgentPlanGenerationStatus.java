package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabWorkItemAgentPlanGenerationStatus {
    NOT_STARTED("NOT_STARTED"),
    GENERATING("GENERATING"),
    NEEDS_INPUT("NEEDS_INPUT"),
    COMPLETED("COMPLETED"),
    CANCELED("CANCELED"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemAgentPlanGenerationStatus> VALUE_INDEX = EnumUtils.index(
            GitLabWorkItemAgentPlanGenerationStatus.class, GitLabWorkItemAgentPlanGenerationStatus::value);

    private final String value;

    GitLabWorkItemAgentPlanGenerationStatus(final String value) {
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
    public static GitLabWorkItemAgentPlanGenerationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
