package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabShaFormat {
    SHORT("SHORT"),
    LONG("LONG");

    private static final EnumUtils.ValueIndex<GitLabShaFormat> VALUE_INDEX =
            EnumUtils.index(GitLabShaFormat.class, GitLabShaFormat::value);

    private final String value;

    GitLabShaFormat(final String value) {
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
    public static GitLabShaFormat of(final String value) {
        return VALUE_INDEX.require(value, "sha format");
    }
}
