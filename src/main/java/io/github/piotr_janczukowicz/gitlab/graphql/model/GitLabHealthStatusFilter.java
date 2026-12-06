package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabHealthStatusFilter {
    NONE("NONE"),
    ANY("ANY"),
    ON_TRACK("onTrack"),
    NEEDS_ATTENTION("needsAttention"),
    AT_RISK("atRisk");

    private static final EnumUtils.ValueIndex<GitLabHealthStatusFilter> VALUE_INDEX =
            EnumUtils.index(GitLabHealthStatusFilter.class, GitLabHealthStatusFilter::value);

    private final String value;

    GitLabHealthStatusFilter(final String value) {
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
    public static GitLabHealthStatusFilter of(final String value) {
        return VALUE_INDEX.require(value, "health status filter");
    }
}
