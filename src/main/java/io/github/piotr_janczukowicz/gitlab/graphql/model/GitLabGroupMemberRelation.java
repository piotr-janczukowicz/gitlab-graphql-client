package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupMemberRelation {
    DIRECT("DIRECT"),
    INHERITED("INHERITED"),
    DESCENDANTS("DESCENDANTS"),
    SHARED_FROM_GROUPS("SHARED_FROM_GROUPS");

    private static final EnumUtils.ValueIndex<GitLabGroupMemberRelation> VALUE_INDEX =
            EnumUtils.index(GitLabGroupMemberRelation.class, GitLabGroupMemberRelation::value);

    private final String value;

    GitLabGroupMemberRelation(final String value) {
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
    public static GitLabGroupMemberRelation of(final String value) {
        return VALUE_INDEX.require(value, "group member relation");
    }
}
