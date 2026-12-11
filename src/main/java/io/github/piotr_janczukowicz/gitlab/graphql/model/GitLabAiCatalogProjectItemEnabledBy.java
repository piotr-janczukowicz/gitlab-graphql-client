package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogProjectItemEnabledBy {
    DIRECT("DIRECT"),
    GROUP_INHERITANCE("GROUP_INHERITANCE"),
    NONE("NONE");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogProjectItemEnabledBy> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogProjectItemEnabledBy.class, GitLabAiCatalogProjectItemEnabledBy::value);

    private final String value;

    GitLabAiCatalogProjectItemEnabledBy(final String value) {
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
    public static GitLabAiCatalogProjectItemEnabledBy of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog project item enabled by");
    }
}
