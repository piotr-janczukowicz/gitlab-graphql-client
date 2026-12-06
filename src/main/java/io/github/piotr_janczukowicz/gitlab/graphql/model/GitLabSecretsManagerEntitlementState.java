package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecretsManagerEntitlementState {
    @Experimental
    TRIAL_ELIGIBLE("TRIAL_ELIGIBLE"),
    @Experimental
    TRIAL("TRIAL"),
    @Experimental
    PAID("PAID"),
    @Experimental
    OFFLINE_PAID("OFFLINE_PAID"),
    @Experimental
    BLOCKED("BLOCKED"),
    @Experimental
    INELIGIBLE("INELIGIBLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecretsManagerEntitlementState> VALUE_INDEX =
            EnumUtils.index(GitLabSecretsManagerEntitlementState.class, GitLabSecretsManagerEntitlementState::value);

    private final String value;

    GitLabSecretsManagerEntitlementState(final String value) {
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
    public static GitLabSecretsManagerEntitlementState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
