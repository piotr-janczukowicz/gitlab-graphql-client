package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabFunctionalVerificationCheckType {
    AGENTIC_CHAT("AGENTIC_CHAT");

    private static final EnumUtils.ValueIndex<GitLabFunctionalVerificationCheckType> VALUE_INDEX =
            EnumUtils.index(GitLabFunctionalVerificationCheckType.class, GitLabFunctionalVerificationCheckType::value);

    private final String value;

    GitLabFunctionalVerificationCheckType(final String value) {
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
    public static GitLabFunctionalVerificationCheckType of(final String value) {
        return VALUE_INDEX.require(value, "functional verification check type");
    }
}
