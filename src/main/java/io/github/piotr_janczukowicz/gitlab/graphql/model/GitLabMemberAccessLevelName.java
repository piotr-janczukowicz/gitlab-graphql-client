package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMemberAccessLevelName {
    GUEST("GUEST"),
    PLANNER("PLANNER"),
    REPORTER("REPORTER"),
    SECURITY_MANAGER("SECURITY_MANAGER"),
    DEVELOPER("DEVELOPER"),
    MAINTAINER("MAINTAINER"),
    OWNER("OWNER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMemberAccessLevelName> VALUE_INDEX =
            EnumUtils.index(GitLabMemberAccessLevelName.class, GitLabMemberAccessLevelName::value);

    private final String value;

    GitLabMemberAccessLevelName(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabMemberAccessLevelName of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
