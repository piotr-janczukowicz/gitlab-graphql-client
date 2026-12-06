package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabNotesFilterType {
    ALL_NOTES("ALL_NOTES"),
    ONLY_COMMENTS("ONLY_COMMENTS"),
    ONLY_ACTIVITY("ONLY_ACTIVITY");

    private static final EnumUtils.ValueIndex<GitLabNotesFilterType> VALUE_INDEX =
            EnumUtils.index(GitLabNotesFilterType.class, GitLabNotesFilterType::value);

    private final String value;

    GitLabNotesFilterType(final String value) {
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
    public static GitLabNotesFilterType of(final String value) {
        return VALUE_INDEX.require(value, "notes filter type");
    }
}
