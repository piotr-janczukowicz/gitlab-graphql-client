package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSubscriptionUsageBlockedCapType {
    FLAT_USER_CAP("FLAT_USER_CAP"),
    USER_OVERRIDE_CAP("USER_OVERRIDE_CAP"),
    @Experimental
    DAILY_FLAT_USER_CAP("DAILY_FLAT_USER_CAP"),
    @Experimental
    DAILY_USER_OVERRIDE_CAP("DAILY_USER_OVERRIDE_CAP"),
    @Experimental
    SPEND_PROFILE_SHARED_CAP("SPEND_PROFILE_SHARED_CAP"),
    @Experimental
    INCLUDED_CREDITS_EXHAUSTED("INCLUDED_CREDITS_EXHAUSTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionUsageBlockedCapType> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionUsageBlockedCapType.class, GitLabSubscriptionUsageBlockedCapType::value);

    private final String value;

    GitLabSubscriptionUsageBlockedCapType(final String value) {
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
    public static GitLabSubscriptionUsageBlockedCapType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
