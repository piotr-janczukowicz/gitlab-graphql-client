package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMutationOperationMode {
    REPLACE("REPLACE"),
    APPEND("APPEND"),
    REMOVE("REMOVE");

    private static final EnumUtils.ValueIndex<GitLabMutationOperationMode> VALUE_INDEX =
            EnumUtils.index(GitLabMutationOperationMode.class, GitLabMutationOperationMode::value);

    private final String value;

    GitLabMutationOperationMode(final String value) {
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
    public static GitLabMutationOperationMode of(final String value) {
        return VALUE_INDEX.require(value, "mutation operation mode");
    }
}
