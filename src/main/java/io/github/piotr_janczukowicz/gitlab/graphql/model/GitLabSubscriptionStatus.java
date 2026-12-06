package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSubscriptionStatus {
    EXPLICITLY_SUBSCRIBED("EXPLICITLY_SUBSCRIBED"),
    EXPLICITLY_UNSUBSCRIBED("EXPLICITLY_UNSUBSCRIBED");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionStatus> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionStatus.class, GitLabSubscriptionStatus::value);

    private final String value;

    GitLabSubscriptionStatus(final String value) {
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
    public static GitLabSubscriptionStatus of(final String value) {
        return VALUE_INDEX.require(value, "subscription status");
    }
}
