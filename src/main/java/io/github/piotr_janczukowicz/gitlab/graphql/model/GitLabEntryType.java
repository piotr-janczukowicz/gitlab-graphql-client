package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabEntryType {
    TREE("tree"),
    BLOB("blob"),
    COMMIT("commit"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabEntryType> VALUE_INDEX =
            EnumUtils.index(GitLabEntryType.class, GitLabEntryType::value);

    private final String value;

    GitLabEntryType(final String value) {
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
    public static GitLabEntryType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
