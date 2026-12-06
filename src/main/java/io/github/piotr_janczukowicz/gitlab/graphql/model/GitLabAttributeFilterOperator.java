package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAttributeFilterOperator {
    IS_ONE_OF("IS_ONE_OF"),
    IS_NOT_ONE_OF("IS_NOT_ONE_OF");

    private static final EnumUtils.ValueIndex<GitLabAttributeFilterOperator> VALUE_INDEX =
            EnumUtils.index(GitLabAttributeFilterOperator.class, GitLabAttributeFilterOperator::value);

    private final String value;

    GitLabAttributeFilterOperator(final String value) {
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
    public static GitLabAttributeFilterOperator of(final String value) {
        return VALUE_INDEX.require(value, "attribute filter operator");
    }
}
