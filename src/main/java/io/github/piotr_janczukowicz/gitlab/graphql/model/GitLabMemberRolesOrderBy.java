package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMemberRolesOrderBy {
    NAME("NAME"),
    CREATED_AT("CREATED_AT"),
    ID("ID");

    private static final EnumUtils.ValueIndex<GitLabMemberRolesOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabMemberRolesOrderBy.class, GitLabMemberRolesOrderBy::value);

    private final String value;

    GitLabMemberRolesOrderBy(final String value) {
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
    public static GitLabMemberRolesOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "member roles order by");
    }
}
