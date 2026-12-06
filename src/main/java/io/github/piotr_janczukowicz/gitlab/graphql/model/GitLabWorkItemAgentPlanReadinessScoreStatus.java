package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabWorkItemAgentPlanReadinessScoreStatus {
    EVALUATED("EVALUATED"),
    EVALUATING("EVALUATING"),
    FAILED("FAILED"),
    CANCELED("CANCELED"),
    NOT_EVALUATED("NOT_EVALUATED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemAgentPlanReadinessScoreStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemAgentPlanReadinessScoreStatus.class,
                    GitLabWorkItemAgentPlanReadinessScoreStatus::value);

    private final String value;

    GitLabWorkItemAgentPlanReadinessScoreStatus(final String value) {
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
    public static GitLabWorkItemAgentPlanReadinessScoreStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
