package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSortDirectionEnum {
    ASC("ASC"),
    DESC("DESC");

    private static final EnumUtils.ValueIndex<GitLabSortDirectionEnum> VALUE_INDEX =
            EnumUtils.index(GitLabSortDirectionEnum.class, GitLabSortDirectionEnum::value);

    private final String value;

    GitLabSortDirectionEnum(final String value) {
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
    public static GitLabSortDirectionEnum of(final String value) {
        return VALUE_INDEX.require(value, "sort direction enum");
    }
}
