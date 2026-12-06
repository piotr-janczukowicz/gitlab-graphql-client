package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAssigneeWildcardId {
    NONE("NONE"),
    ANY("ANY"),
    ME("ME");

    private static final EnumUtils.ValueIndex<GitLabAssigneeWildcardId> VALUE_INDEX =
            EnumUtils.index(GitLabAssigneeWildcardId.class, GitLabAssigneeWildcardId::value);

    private final String value;

    GitLabAssigneeWildcardId(final String value) {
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
    public static GitLabAssigneeWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "assignee wildcard id");
    }
}
