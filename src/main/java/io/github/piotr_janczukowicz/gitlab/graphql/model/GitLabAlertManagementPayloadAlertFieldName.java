package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAlertManagementPayloadAlertFieldName {
    TITLE("TITLE"),
    DESCRIPTION("DESCRIPTION"),
    START_TIME("START_TIME"),
    END_TIME("END_TIME"),
    SERVICE("SERVICE"),
    MONITORING_TOOL("MONITORING_TOOL"),
    HOSTS("HOSTS"),
    SEVERITY("SEVERITY"),
    FINGERPRINT("FINGERPRINT"),
    GITLAB_ENVIRONMENT_NAME("GITLAB_ENVIRONMENT_NAME"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAlertManagementPayloadAlertFieldName> VALUE_INDEX =
            EnumUtils.index(GitLabAlertManagementPayloadAlertFieldName.class, constant -> constant.value);

    private final String value;

    GitLabAlertManagementPayloadAlertFieldName(final String value) {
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
    public static GitLabAlertManagementPayloadAlertFieldName of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
