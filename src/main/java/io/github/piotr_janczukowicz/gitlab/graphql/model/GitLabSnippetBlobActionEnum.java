package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSnippetBlobActionEnum {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    MOVE("move");

    private static final EnumUtils.ValueIndex<GitLabSnippetBlobActionEnum> VALUE_INDEX =
            EnumUtils.index(GitLabSnippetBlobActionEnum.class, GitLabSnippetBlobActionEnum::value);

    private final String value;

    GitLabSnippetBlobActionEnum(final String value) {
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
    public static GitLabSnippetBlobActionEnum of(final String value) {
        return VALUE_INDEX.require(value, "snippet blob action enum");
    }
}
