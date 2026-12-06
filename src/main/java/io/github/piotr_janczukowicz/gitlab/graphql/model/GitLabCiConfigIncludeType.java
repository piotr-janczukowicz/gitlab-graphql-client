package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiConfigIncludeType {
    REMOTE("remote"),
    LOCAL("local"),
    FILE("file"),
    TEMPLATE("template"),
    COMPONENT("component"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiConfigIncludeType> VALUE_INDEX =
            EnumUtils.index(GitLabCiConfigIncludeType.class, GitLabCiConfigIncludeType::value);

    private final String value;

    GitLabCiConfigIncludeType(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabCiConfigIncludeType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
