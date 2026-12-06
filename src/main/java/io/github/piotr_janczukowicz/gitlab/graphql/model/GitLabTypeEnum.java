package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTypeEnum {
    PERSONAL("personal"),
    PROJECT("project");

    private static final EnumUtils.ValueIndex<GitLabTypeEnum> VALUE_INDEX =
            EnumUtils.index(GitLabTypeEnum.class, GitLabTypeEnum::value);

    private final String value;

    GitLabTypeEnum(final String value) {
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
    public static GitLabTypeEnum of(final String value) {
        return VALUE_INDEX.require(value, "type enum");
    }
}
