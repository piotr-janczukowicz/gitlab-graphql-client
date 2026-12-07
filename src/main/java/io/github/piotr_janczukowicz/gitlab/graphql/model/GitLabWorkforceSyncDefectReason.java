package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabWorkforceSyncDefectReason {
    MISSING_IDENTIFIER("MISSING_IDENTIFIER"),
    DUPLICATE_IDENTIFIER("DUPLICATE_IDENTIFIER"),
    DUPLICATE_EMAIL("DUPLICATE_EMAIL"),
    MISSING_NAME("MISSING_NAME"),
    VALUE_TOO_LONG("VALUE_TOO_LONG"),
    PARENT_NOT_FOUND("PARENT_NOT_FOUND"),
    PARENT_CYCLE("PARENT_CYCLE"),
    MANAGER_NOT_FOUND("MANAGER_NOT_FOUND"),
    MISSING_UNIT("MISSING_UNIT"),
    UNIT_NOT_FOUND("UNIT_NOT_FOUND"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkforceSyncDefectReason> VALUE_INDEX =
            EnumUtils.index(GitLabWorkforceSyncDefectReason.class, GitLabWorkforceSyncDefectReason::value);

    private final String value;

    GitLabWorkforceSyncDefectReason(final String value) {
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
    public static GitLabWorkforceSyncDefectReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
