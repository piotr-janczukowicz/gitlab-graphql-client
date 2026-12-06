package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAnthropicComplianceIntegrationDisabledReason {
    INVALID_KEY("INVALID_KEY"),
    LOCAL_SESSIONS_UNAVAILABLE("LOCAL_SESSIONS_UNAVAILABLE"),
    REPEATED_FAILURES("REPEATED_FAILURES"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAnthropicComplianceIntegrationDisabledReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabAnthropicComplianceIntegrationDisabledReason.class,
                    GitLabAnthropicComplianceIntegrationDisabledReason::value);

    private final String value;

    GitLabAnthropicComplianceIntegrationDisabledReason(final String value) {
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
    public static GitLabAnthropicComplianceIntegrationDisabledReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
