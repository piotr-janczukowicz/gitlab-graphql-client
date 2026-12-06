package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecretsManagerWriteDenialReason {
    INELIGIBLE("INELIGIBLE"),
    TRIAL_REQUIRED("TRIAL_REQUIRED"),
    TRIAL_EXPIRED("TRIAL_EXPIRED"),
    CREDITS_EXHAUSTED("CREDITS_EXHAUSTED"),
    ON_DEMAND_DISABLED("ON_DEMAND_DISABLED"),
    GRACE("GRACE"),
    SUBSCRIPTION_GRACE_PERIOD_EXPIRED("SUBSCRIPTION_GRACE_PERIOD_EXPIRED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecretsManagerWriteDenialReason> VALUE_INDEX =
            EnumUtils.index(GitLabSecretsManagerWriteDenialReason.class, GitLabSecretsManagerWriteDenialReason::value);

    private final String value;

    GitLabSecretsManagerWriteDenialReason(final String value) {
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
    public static GitLabSecretsManagerWriteDenialReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
