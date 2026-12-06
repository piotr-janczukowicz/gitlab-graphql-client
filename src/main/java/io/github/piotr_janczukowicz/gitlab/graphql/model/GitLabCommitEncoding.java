package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCommitEncoding {
    TEXT("TEXT"),
    BASE64("BASE64");

    private static final EnumUtils.ValueIndex<GitLabCommitEncoding> VALUE_INDEX =
            EnumUtils.index(GitLabCommitEncoding.class, GitLabCommitEncoding::value);

    private final String value;

    GitLabCommitEncoding(final String value) {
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
    public static GitLabCommitEncoding of(final String value) {
        return VALUE_INDEX.require(value, "commit encoding");
    }
}
