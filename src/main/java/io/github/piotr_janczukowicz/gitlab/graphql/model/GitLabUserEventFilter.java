package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserEventFilter {
    ALL("ALL"),
    PUSH("PUSH"),
    MERGED("MERGED"),
    ISSUE("ISSUE"),
    COMMENTS("COMMENTS"),
    TEAM("TEAM"),
    WIKI("WIKI"),
    DESIGNS("DESIGNS");

    private static final EnumUtils.ValueIndex<GitLabUserEventFilter> VALUE_INDEX =
            EnumUtils.index(GitLabUserEventFilter.class, GitLabUserEventFilter::value);

    private final String value;

    GitLabUserEventFilter(final String value) {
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
    public static GitLabUserEventFilter of(final String value) {
        return VALUE_INDEX.require(value, "user event filter");
    }
}
