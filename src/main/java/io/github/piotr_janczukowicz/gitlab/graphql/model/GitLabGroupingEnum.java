package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupingEnum {
    INSTANCE_AGGREGATE("INSTANCE_AGGREGATE"),
    PER_ROOT_NAMESPACE("PER_ROOT_NAMESPACE");

    private static final EnumUtils.ValueIndex<GitLabGroupingEnum> VALUE_INDEX =
            EnumUtils.index(GitLabGroupingEnum.class, GitLabGroupingEnum::value);

    private final String value;

    GitLabGroupingEnum(final String value) {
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
    public static GitLabGroupingEnum of(final String value) {
        return VALUE_INDEX.require(value, "grouping enum");
    }
}
