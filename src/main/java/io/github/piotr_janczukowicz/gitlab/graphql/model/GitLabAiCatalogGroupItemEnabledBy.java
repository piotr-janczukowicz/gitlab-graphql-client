package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogGroupItemEnabledBy {
    INHERITANCE("INHERITANCE"),
    PROJECT_DIRECT("PROJECT_DIRECT"),
    NONE("NONE");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogGroupItemEnabledBy> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogGroupItemEnabledBy.class, GitLabAiCatalogGroupItemEnabledBy::value);

    private final String value;

    GitLabAiCatalogGroupItemEnabledBy(final String value) {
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
    public static GitLabAiCatalogGroupItemEnabledBy of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog group item enabled by");
    }
}
