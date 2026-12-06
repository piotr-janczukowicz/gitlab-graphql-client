package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSecurityCategoryEditableState {
    LOCKED("LOCKED"),
    EDITABLE_ATTRIBUTES("EDITABLE_ATTRIBUTES"),
    EDITABLE("EDITABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecurityCategoryEditableState> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityCategoryEditableState.class, GitLabSecurityCategoryEditableState::value);

    private final String value;

    GitLabSecurityCategoryEditableState(final String value) {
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
    public static GitLabSecurityCategoryEditableState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
