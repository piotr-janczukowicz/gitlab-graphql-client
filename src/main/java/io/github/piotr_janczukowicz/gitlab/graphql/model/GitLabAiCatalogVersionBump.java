package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogVersionBump {
    MAJOR("MAJOR"),
    MINOR("MINOR"),
    PATCH("PATCH");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogVersionBump> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogVersionBump.class, GitLabAiCatalogVersionBump::value);

    private final String value;

    GitLabAiCatalogVersionBump(final String value) {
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
    public static GitLabAiCatalogVersionBump of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog version bump");
    }
}
