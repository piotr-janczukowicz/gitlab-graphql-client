package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSubscriptionSpendProfileMemberErrorReason {
    IN_OTHER_SPEND_PROFILE("IN_OTHER_SPEND_PROFILE"),
    INVALID_ENTITY_ID("INVALID_ENTITY_ID"),
    OTHER("OTHER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionSpendProfileMemberErrorReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSubscriptionSpendProfileMemberErrorReason.class,
                    GitLabSubscriptionSpendProfileMemberErrorReason::value);

    private final String value;

    GitLabSubscriptionSpendProfileMemberErrorReason(final String value) {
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
    public static GitLabSubscriptionSpendProfileMemberErrorReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
