package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserType {
    HUMAN("HUMAN"),
    SUPPORT_BOT("SUPPORT_BOT"),
    ALERT_BOT("ALERT_BOT"),
    VISUAL_REVIEW_BOT("VISUAL_REVIEW_BOT"),
    SERVICE_USER("SERVICE_USER"),
    GHOST("GHOST"),
    PROJECT_BOT("PROJECT_BOT"),
    SECURITY_BOT("SECURITY_BOT"),
    AUTOMATION_BOT("AUTOMATION_BOT"),
    SECURITY_POLICY_BOT("SECURITY_POLICY_BOT"),
    ADMIN_BOT("ADMIN_BOT"),
    SERVICE_ACCOUNT("SERVICE_ACCOUNT"),
    PLACEHOLDER("PLACEHOLDER"),
    DUO_CODE_REVIEW_BOT("DUO_CODE_REVIEW_BOT"),
    IMPORT_USER("IMPORT_USER"),
    ORBIT_BOT("ORBIT_BOT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabUserType> VALUE_INDEX =
            EnumUtils.index(GitLabUserType.class, constant -> constant.value);

    private final String value;

    GitLabUserType(final String value) {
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
    public static GitLabUserType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
