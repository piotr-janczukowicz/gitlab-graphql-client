package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogFlowConfigType {
    CHAT("CHAT");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogFlowConfigType> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogFlowConfigType.class, GitLabAiCatalogFlowConfigType::value);

    private final String value;

    GitLabAiCatalogFlowConfigType(final String value) {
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
    public static GitLabAiCatalogFlowConfigType of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog flow config type");
    }
}
