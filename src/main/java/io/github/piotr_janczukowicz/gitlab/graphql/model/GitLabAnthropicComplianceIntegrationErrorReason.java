package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAnthropicComplianceIntegrationErrorReason {
    INVALID_KEY("INVALID_KEY"),
    RATE_LIMITED("RATE_LIMITED"),
    VERIFICATION_FAILED("VERIFICATION_FAILED"),
    BLANK_KEY("BLANK_KEY"),
    INVALID_INTEGRATION("INVALID_INTEGRATION"),
    NOT_FOUND("NOT_FOUND"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAnthropicComplianceIntegrationErrorReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabAnthropicComplianceIntegrationErrorReason.class,
                    GitLabAnthropicComplianceIntegrationErrorReason::value);

    private final String value;

    GitLabAnthropicComplianceIntegrationErrorReason(final String value) {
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
    public static GitLabAnthropicComplianceIntegrationErrorReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
