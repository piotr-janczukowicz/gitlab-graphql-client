package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSecurityAttributeBulkUpdateMode {
    ADD("ADD"),
    REMOVE("REMOVE"),
    REPLACE("REPLACE");

    private static final EnumUtils.ValueIndex<GitLabSecurityAttributeBulkUpdateMode> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityAttributeBulkUpdateMode.class, GitLabSecurityAttributeBulkUpdateMode::value);

    private final String value;

    GitLabSecurityAttributeBulkUpdateMode(final String value) {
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
    public static GitLabSecurityAttributeBulkUpdateMode of(final String value) {
        return VALUE_INDEX.require(value, "security attribute bulk update mode");
    }
}
