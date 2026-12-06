package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSubscriptionsUserRole {
    GUEST("GUEST"),
    PLANNER("PLANNER"),
    REPORTER("REPORTER"),
    SECURITY_MANAGER("SECURITY_MANAGER"),
    DEVELOPER("DEVELOPER"),
    MAINTAINER("MAINTAINER"),
    OWNER("OWNER");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionsUserRole> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionsUserRole.class, GitLabSubscriptionsUserRole::value);

    private final String value;

    GitLabSubscriptionsUserRole(final String value) {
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
    public static GitLabSubscriptionsUserRole of(final String value) {
        return VALUE_INDEX.require(value, "subscriptions user role");
    }
}
