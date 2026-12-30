package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiModelSelectionErrorCode {
    MODEL_REQUIRES_CREDITS("MODEL_REQUIRES_CREDITS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiModelSelectionErrorCode> VALUE_INDEX =
            EnumUtils.index(GitLabAiModelSelectionErrorCode.class, GitLabAiModelSelectionErrorCode::value);

    private final String value;

    GitLabAiModelSelectionErrorCode(final String value) {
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
    public static GitLabAiModelSelectionErrorCode of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
