package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiRunnerMembershipFilter {
    DIRECT("DIRECT"),
    DESCENDANTS("DESCENDANTS"),
    @Experimental
    ALL_AVAILABLE("ALL_AVAILABLE");

    private static final EnumUtils.ValueIndex<GitLabCiRunnerMembershipFilter> VALUE_INDEX =
            EnumUtils.index(GitLabCiRunnerMembershipFilter.class, GitLabCiRunnerMembershipFilter::value);

    private final String value;

    GitLabCiRunnerMembershipFilter(final String value) {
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
    public static GitLabCiRunnerMembershipFilter of(final String value) {
        return VALUE_INDEX.require(value, "ci runner membership filter");
    }
}
