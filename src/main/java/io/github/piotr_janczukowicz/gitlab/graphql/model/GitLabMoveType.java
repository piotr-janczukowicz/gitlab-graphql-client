package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitLabMoveType {
    BEFORE("before"),
    AFTER("after");

    private static final EnumUtils.ValueIndex<GitLabMoveType> VALUE_INDEX =
            EnumUtils.index(GitLabMoveType.class, GitLabMoveType::value);

    private final String value;

    GitLabMoveType(final String value) {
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
    public static GitLabMoveType of(final String value) {
        return VALUE_INDEX.require(value, "move type");
    }
}
