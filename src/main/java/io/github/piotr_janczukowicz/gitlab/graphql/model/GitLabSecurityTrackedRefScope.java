package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecurityTrackedRefScope {
    DEFAULT_BRANCHES("DEFAULT_BRANCHES"),
    ALL_REFS("ALL_REFS");

    private static final EnumUtils.ValueIndex<GitLabSecurityTrackedRefScope> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityTrackedRefScope.class, GitLabSecurityTrackedRefScope::value);

    private final String value;

    GitLabSecurityTrackedRefScope(final String value) {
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
    public static GitLabSecurityTrackedRefScope of(final String value) {
        return VALUE_INDEX.require(value, "security tracked ref scope");
    }
}
