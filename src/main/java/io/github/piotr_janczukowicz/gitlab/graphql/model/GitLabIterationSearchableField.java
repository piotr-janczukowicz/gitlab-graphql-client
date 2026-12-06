package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIterationSearchableField {
    TITLE("TITLE"),
    CADENCE_TITLE("CADENCE_TITLE");

    private static final EnumUtils.ValueIndex<GitLabIterationSearchableField> VALUE_INDEX =
            EnumUtils.index(GitLabIterationSearchableField.class, GitLabIterationSearchableField::value);

    private final String value;

    GitLabIterationSearchableField(final String value) {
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
    public static GitLabIterationSearchableField of(final String value) {
        return VALUE_INDEX.require(value, "iteration searchable field");
    }
}
