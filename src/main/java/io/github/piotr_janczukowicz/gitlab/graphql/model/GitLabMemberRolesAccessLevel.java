package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMemberRolesAccessLevel {
    MINIMAL_ACCESS("MINIMAL_ACCESS"),
    GUEST("GUEST"),
    PLANNER("PLANNER"),
    REPORTER("REPORTER"),
    SECURITY_MANAGER("SECURITY_MANAGER"),
    DEVELOPER("DEVELOPER"),
    MAINTAINER("MAINTAINER");

    private static final EnumUtils.ValueIndex<GitLabMemberRolesAccessLevel> VALUE_INDEX =
            EnumUtils.index(GitLabMemberRolesAccessLevel.class, GitLabMemberRolesAccessLevel::value);

    private final String value;

    GitLabMemberRolesAccessLevel(final String value) {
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
    public static GitLabMemberRolesAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "member roles access level");
    }
}
