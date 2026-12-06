package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCreditsDenialReason {
    USAGE_BILLING_FORBIDDEN("USAGE_BILLING_FORBIDDEN"),
    NAMESPACE_MISSING("NAMESPACE_MISSING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiCreditsDenialReason> VALUE_INDEX =
            EnumUtils.index(GitLabAiCreditsDenialReason.class, GitLabAiCreditsDenialReason::value);

    private final String value;

    GitLabAiCreditsDenialReason(final String value) {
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
    public static GitLabAiCreditsDenialReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
