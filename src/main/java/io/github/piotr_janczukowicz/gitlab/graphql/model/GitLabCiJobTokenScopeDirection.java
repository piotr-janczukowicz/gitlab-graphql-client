package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiJobTokenScopeDirection {
    OUTBOUND("OUTBOUND"),
    INBOUND("INBOUND");

    private static final EnumUtils.ValueIndex<GitLabCiJobTokenScopeDirection> VALUE_INDEX =
            EnumUtils.index(GitLabCiJobTokenScopeDirection.class, GitLabCiJobTokenScopeDirection::value);

    private final String value;

    GitLabCiJobTokenScopeDirection(final String value) {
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
    public static GitLabCiJobTokenScopeDirection of(final String value) {
        return VALUE_INDEX.require(value, "ci job token scope direction");
    }
}
