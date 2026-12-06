package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabReviewerWildcardId {
    NONE("NONE"),
    ANY("ANY");

    private static final EnumUtils.ValueIndex<GitLabReviewerWildcardId> VALUE_INDEX =
            EnumUtils.index(GitLabReviewerWildcardId.class, GitLabReviewerWildcardId::value);

    private final String value;

    GitLabReviewerWildcardId(final String value) {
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
    public static GitLabReviewerWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "reviewer wildcard id");
    }
}
