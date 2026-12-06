package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCustomDashboardScope {
    ALL("ALL"),
    GITLAB("GITLAB"),
    USER("USER");

    private static final EnumUtils.ValueIndex<GitLabCustomDashboardScope> VALUE_INDEX =
            EnumUtils.index(GitLabCustomDashboardScope.class, GitLabCustomDashboardScope::value);

    private final String value;

    GitLabCustomDashboardScope(final String value) {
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
    public static GitLabCustomDashboardScope of(final String value) {
        return VALUE_INDEX.require(value, "custom dashboard scope");
    }
}
