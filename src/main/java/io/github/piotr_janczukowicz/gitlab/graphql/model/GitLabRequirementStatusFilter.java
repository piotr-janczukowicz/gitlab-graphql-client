package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabRequirementStatusFilter {
    MISSING("MISSING"),
    PASSED("PASSED"),
    FAILED("FAILED");

    private static final EnumUtils.ValueIndex<GitLabRequirementStatusFilter> VALUE_INDEX =
            EnumUtils.index(GitLabRequirementStatusFilter.class, GitLabRequirementStatusFilter::value);

    private final String value;

    GitLabRequirementStatusFilter(final String value) {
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
    public static GitLabRequirementStatusFilter of(final String value) {
        return VALUE_INDEX.require(value, "requirement status filter");
    }
}
