package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabRefType {
    HEADS("HEADS"),
    TAGS("TAGS");

    private static final EnumUtils.ValueIndex<GitLabRefType> VALUE_INDEX =
            EnumUtils.index(GitLabRefType.class, GitLabRefType::value);

    private final String value;

    GitLabRefType(final String value) {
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
    public static GitLabRefType of(final String value) {
        return VALUE_INDEX.require(value, "ref type");
    }
}
