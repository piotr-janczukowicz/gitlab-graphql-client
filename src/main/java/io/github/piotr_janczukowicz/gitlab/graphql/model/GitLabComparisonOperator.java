package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabComparisonOperator {
    LESS_THAN_OR_EQUAL_TO("LESS_THAN_OR_EQUAL_TO"),
    EQUAL_TO("EQUAL_TO"),
    GREATER_THAN_OR_EQUAL_TO("GREATER_THAN_OR_EQUAL_TO");

    private static final EnumUtils.ValueIndex<GitLabComparisonOperator> VALUE_INDEX =
            EnumUtils.index(GitLabComparisonOperator.class, GitLabComparisonOperator::value);

    private final String value;

    GitLabComparisonOperator(final String value) {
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
    public static GitLabComparisonOperator of(final String value) {
        return VALUE_INDEX.require(value, "comparison operator");
    }
}
