package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiToolAccessType {
    WEB_ACCESS("WEB_ACCESS"),
    LOCAL_ACCESS("LOCAL_ACCESS"),
    BACKGROUND_ACCESS("BACKGROUND_ACCESS"),
    @Experimental
    EXTERNAL_SURFACE_ACCESS("EXTERNAL_SURFACE_ACCESS");

    private static final EnumUtils.ValueIndex<GitLabAiToolAccessType> VALUE_INDEX =
            EnumUtils.index(GitLabAiToolAccessType.class, GitLabAiToolAccessType::value);

    private final String value;

    GitLabAiToolAccessType(final String value) {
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
    public static GitLabAiToolAccessType of(final String value) {
        return VALUE_INDEX.require(value, "ai tool access type");
    }
}
