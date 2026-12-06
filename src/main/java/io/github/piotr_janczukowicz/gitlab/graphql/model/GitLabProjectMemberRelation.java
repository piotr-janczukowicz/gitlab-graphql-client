package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMemberRelation {
    DIRECT("DIRECT"),
    INHERITED("INHERITED"),
    DESCENDANTS("DESCENDANTS"),
    INVITED_GROUPS("INVITED_GROUPS"),
    SHARED_INTO_ANCESTORS("SHARED_INTO_ANCESTORS");

    private static final EnumUtils.ValueIndex<GitLabProjectMemberRelation> VALUE_INDEX =
            EnumUtils.index(GitLabProjectMemberRelation.class, GitLabProjectMemberRelation::value);

    private final String value;

    GitLabProjectMemberRelation(final String value) {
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
    public static GitLabProjectMemberRelation of(final String value) {
        return VALUE_INDEX.require(value, "project member relation");
    }
}
