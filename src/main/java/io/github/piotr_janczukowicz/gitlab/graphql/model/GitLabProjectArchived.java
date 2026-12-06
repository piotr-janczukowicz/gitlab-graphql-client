package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectArchived {
    ONLY("ONLY"),
    INCLUDE("INCLUDE"),
    EXCLUDE("EXCLUDE");

    private static final EnumUtils.ValueIndex<GitLabProjectArchived> VALUE_INDEX =
            EnumUtils.index(GitLabProjectArchived.class, GitLabProjectArchived::value);

    private final String value;

    GitLabProjectArchived(final String value) {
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
    public static GitLabProjectArchived of(final String value) {
        return VALUE_INDEX.require(value, "project archived");
    }
}
