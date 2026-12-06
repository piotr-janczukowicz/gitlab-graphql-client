package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIssuableSearchableField {
    TITLE("TITLE"),
    DESCRIPTION("DESCRIPTION");

    private static final EnumUtils.ValueIndex<GitLabIssuableSearchableField> VALUE_INDEX =
            EnumUtils.index(GitLabIssuableSearchableField.class, GitLabIssuableSearchableField::value);

    private final String value;

    GitLabIssuableSearchableField(final String value) {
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
    public static GitLabIssuableSearchableField of(final String value) {
        return VALUE_INDEX.require(value, "issuable searchable field");
    }
}
