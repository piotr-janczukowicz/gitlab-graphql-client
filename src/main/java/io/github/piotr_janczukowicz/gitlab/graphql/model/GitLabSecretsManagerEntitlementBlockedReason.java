package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecretsManagerEntitlementBlockedReason {
    @Experimental
    TRIAL_EXPIRED("TRIAL_EXPIRED"),
    @Experimental
    CREDITS_EXHAUSTED("CREDITS_EXHAUSTED"),
    @Experimental
    ON_DEMAND_DISABLED("ON_DEMAND_DISABLED"),
    @Experimental
    GRACE("GRACE"),
    @Experimental
    SUBSCRIPTION_GRACE_PERIOD_EXPIRED("SUBSCRIPTION_GRACE_PERIOD_EXPIRED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecretsManagerEntitlementBlockedReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSecretsManagerEntitlementBlockedReason.class,
                    GitLabSecretsManagerEntitlementBlockedReason::value);

    private final String value;

    GitLabSecretsManagerEntitlementBlockedReason(final String value) {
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
    public static GitLabSecretsManagerEntitlementBlockedReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
