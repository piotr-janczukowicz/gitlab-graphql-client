package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemRelatedLinkType {
    RELATED("RELATED"),
    BLOCKED_BY("BLOCKED_BY"),
    BLOCKS("BLOCKS");

    private static final EnumUtils.ValueIndex<GitLabWorkItemRelatedLinkType> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemRelatedLinkType.class, GitLabWorkItemRelatedLinkType::value);

    private final String value;

    GitLabWorkItemRelatedLinkType(final String value) {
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
    public static GitLabWorkItemRelatedLinkType of(final String value) {
        return VALUE_INDEX.require(value, "work item related link type");
    }
}
