package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIterationWildcardId {
    NONE("NONE"),
    ANY("ANY"),
    CURRENT("CURRENT");

    private static final EnumUtils.ValueIndex<GitLabIterationWildcardId> VALUE_INDEX =
            EnumUtils.index(GitLabIterationWildcardId.class, GitLabIterationWildcardId::value);

    private final String value;

    GitLabIterationWildcardId(final String value) {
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
    public static GitLabIterationWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "iteration wildcard id");
    }
}
