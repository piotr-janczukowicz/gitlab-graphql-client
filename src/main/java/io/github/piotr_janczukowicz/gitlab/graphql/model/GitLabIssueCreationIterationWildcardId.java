package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIssueCreationIterationWildcardId {
    CURRENT("CURRENT");

    private static final EnumUtils.ValueIndex<GitLabIssueCreationIterationWildcardId> VALUE_INDEX = EnumUtils.index(
            GitLabIssueCreationIterationWildcardId.class, GitLabIssueCreationIterationWildcardId::value);

    private final String value;

    GitLabIssueCreationIterationWildcardId(final String value) {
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
    public static GitLabIssueCreationIterationWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "issue creation iteration wildcard id");
    }
}
