package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogItemType {
    AGENT("AGENT"),
    FLOW("FLOW"),
    THIRD_PARTY_FLOW("THIRD_PARTY_FLOW"),
    FOUNDATIONAL_AGENT("FOUNDATIONAL_AGENT"),
    SKILL("SKILL"),
    SOFTWARE_FACTORY("SOFTWARE_FACTORY"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogItemType> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogItemType.class, constant -> constant.value);

    private final String value;

    GitLabAiCatalogItemType(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabAiCatalogItemType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
