package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupPermission {
    CREATE_PROJECTS("CREATE_PROJECTS"),
    TRANSFER_PROJECTS("TRANSFER_PROJECTS"),
    IMPORT_PROJECTS("IMPORT_PROJECTS");

    private static final EnumUtils.ValueIndex<GitLabGroupPermission> VALUE_INDEX =
            EnumUtils.index(GitLabGroupPermission.class, GitLabGroupPermission::value);

    private final String value;

    GitLabGroupPermission(final String value) {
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
    public static GitLabGroupPermission of(final String value) {
        return VALUE_INDEX.require(value, "group permission");
    }
}
