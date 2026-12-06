package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPrincipalType {
    USER("USER"),
    MEMBER_ROLE("MEMBER_ROLE"),
    ROLE("ROLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPrincipalType> VALUE_INDEX =
            EnumUtils.index(GitLabPrincipalType.class, constant -> constant.value);

    private final String value;

    GitLabPrincipalType(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabPrincipalType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
