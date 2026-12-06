package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabVisibilityScopesEnum {
    PRIVATE("private"),
    INTERNAL("internal"),
    PUBLIC("public");

    private static final EnumUtils.ValueIndex<GitLabVisibilityScopesEnum> VALUE_INDEX =
            EnumUtils.index(GitLabVisibilityScopesEnum.class, GitLabVisibilityScopesEnum::value);

    private final String value;

    GitLabVisibilityScopesEnum(final String value) {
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
    public static GitLabVisibilityScopesEnum of(final String value) {
        return VALUE_INDEX.require(value, "visibility scopes enum");
    }
}
