package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemWidgetType {
    AGENT_PLAN("AGENT_PLAN"),
    AI_SESSION("AI_SESSION"),
    ASSIGNEES("ASSIGNEES"),
    AWARD_EMOJI("AWARD_EMOJI"),
    CRM_CONTACTS("CRM_CONTACTS"),
    CURRENT_USER_TODOS("CURRENT_USER_TODOS"),
    CUSTOM_FIELDS("CUSTOM_FIELDS"),
    DECISION_LOG("DECISION_LOG"),
    DESCRIPTION("DESCRIPTION"),
    DESIGNS("DESIGNS"),
    DEVELOPMENT("DEVELOPMENT"),
    EMAIL_PARTICIPANTS("EMAIL_PARTICIPANTS"),
    ERROR_TRACKING("ERROR_TRACKING"),
    HEALTH_STATUS("HEALTH_STATUS"),
    HIERARCHY("HIERARCHY"),
    ITERATION("ITERATION"),
    LABELS("LABELS"),
    LINKED_ITEMS("LINKED_ITEMS"),
    MILESTONE("MILESTONE"),
    NOTES("NOTES"),
    NOTIFICATIONS("NOTIFICATIONS"),
    PARTICIPANTS("PARTICIPANTS"),
    START_AND_DUE_DATE("START_AND_DUE_DATE"),
    TIME_TRACKING("TIME_TRACKING"),
    VULNERABILITIES("VULNERABILITIES"),
    LINKED_RESOURCES("LINKED_RESOURCES"),
    WEIGHT("WEIGHT"),
    STATUS("STATUS"),
    ESCALATION_POLICY("ESCALATION_POLICY"),
    ESCALATION_STATUS("ESCALATION_STATUS"),
    SEVERITY("SEVERITY"),
    REQUIREMENT_LEGACY("REQUIREMENT_LEGACY"),
    VERIFICATION_STATUS("VERIFICATION_STATUS"),
    TEST_REPORTS("TEST_REPORTS"),
    PROGRESS("PROGRESS"),
    COLOR("COLOR"),
    REQUESTER("REQUESTER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemWidgetType> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemWidgetType.class, constant -> constant.value);

    private final String value;

    GitLabWorkItemWidgetType(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabWorkItemWidgetType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
