package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkspaceVariableInputType {
    ENVIRONMENT("ENVIRONMENT");

    private static final EnumUtils.ValueIndex<GitLabWorkspaceVariableInputType> VALUE_INDEX =
            EnumUtils.index(GitLabWorkspaceVariableInputType.class, GitLabWorkspaceVariableInputType::value);

    private final String value;

    GitLabWorkspaceVariableInputType(final String value) {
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
    public static GitLabWorkspaceVariableInputType of(final String value) {
        return VALUE_INDEX.require(value, "workspace variable input type");
    }
}
