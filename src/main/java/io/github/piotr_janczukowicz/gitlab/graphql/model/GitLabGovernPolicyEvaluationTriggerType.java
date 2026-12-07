package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabGovernPolicyEvaluationTriggerType {
    DEPLOYMENT_REQUESTED("DEPLOYMENT_REQUESTED"),
    ENVIRONMENT_ADVANCED("ENVIRONMENT_ADVANCED"),
    DEPLOYMENT_PROMOTED("DEPLOYMENT_PROMOTED"),
    PROJECT_BEFORE_SETTINGS_UPDATE("PROJECT_BEFORE_SETTINGS_UPDATE"),
    PROJECT_SCHEDULED_SETTINGS_DRIFT_CHECK("PROJECT_SCHEDULED_SETTINGS_DRIFT_CHECK"),
    PROJECT_AFTER_CREATE("PROJECT_AFTER_CREATE"),
    PROJECT_AFTER_TRANSFER("PROJECT_AFTER_TRANSFER"),
    AI_AGENT_BEFORE_TOOL_CALL("AI_AGENT_BEFORE_TOOL_CALL"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabGovernPolicyEvaluationTriggerType> VALUE_INDEX = EnumUtils.index(
            GitLabGovernPolicyEvaluationTriggerType.class, GitLabGovernPolicyEvaluationTriggerType::value);

    private final String value;

    GitLabGovernPolicyEvaluationTriggerType(final String value) {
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
    public static GitLabGovernPolicyEvaluationTriggerType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
