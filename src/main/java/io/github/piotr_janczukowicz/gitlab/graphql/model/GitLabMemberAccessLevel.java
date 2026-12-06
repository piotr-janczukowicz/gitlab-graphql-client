package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMemberAccessLevel {
    GUEST("GUEST"),
    PLANNER("PLANNER"),
    REPORTER("REPORTER"),
    SECURITY_MANAGER("SECURITY_MANAGER"),
    DEVELOPER("DEVELOPER"),
    MAINTAINER("MAINTAINER"),
    OWNER("OWNER"),
    MINIMAL_ACCESS("MINIMAL_ACCESS");

    private static final EnumUtils.ValueIndex<GitLabMemberAccessLevel> VALUE_INDEX =
            EnumUtils.index(GitLabMemberAccessLevel.class, GitLabMemberAccessLevel::value);

    private final String value;

    GitLabMemberAccessLevel(final String value) {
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
    public static GitLabMemberAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "member access level");
    }
}
