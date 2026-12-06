package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserState {
    ACTIVE("active"),
    BLOCKED("blocked"),
    DEACTIVATED("deactivated"),
    BANNED("banned"),
    LDAP_BLOCKED("ldap_blocked"),
    BLOCKED_PENDING_APPROVAL("blocked_pending_approval"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabUserState> VALUE_INDEX =
            EnumUtils.index(GitLabUserState.class, GitLabUserState::value);

    private final String value;

    GitLabUserState(final String value) {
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
    public static GitLabUserState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
