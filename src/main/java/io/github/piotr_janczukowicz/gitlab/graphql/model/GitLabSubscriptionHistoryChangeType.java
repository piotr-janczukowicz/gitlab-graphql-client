package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSubscriptionHistoryChangeType {
    GITLAB_SUBSCRIPTION_UPDATED("GITLAB_SUBSCRIPTION_UPDATED"),
    GITLAB_SUBSCRIPTION_DESTROYED("GITLAB_SUBSCRIPTION_DESTROYED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionHistoryChangeType> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionHistoryChangeType.class, GitLabSubscriptionHistoryChangeType::value);

    private final String value;

    GitLabSubscriptionHistoryChangeType(final String value) {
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
    public static GitLabSubscriptionHistoryChangeType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
