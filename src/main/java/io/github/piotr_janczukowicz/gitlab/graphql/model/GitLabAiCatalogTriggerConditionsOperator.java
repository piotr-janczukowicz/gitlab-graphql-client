package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogTriggerConditionsOperator {
    EQ("EQ"),
    NE("NE"),
    GT("GT"),
    LT("LT"),
    CONTAINS("CONTAINS"),
    NOT_CONTAINS("NOT_CONTAINS"),
    IN("IN"),
    NOT_IN("NOT_IN");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogTriggerConditionsOperator> VALUE_INDEX = EnumUtils.index(
            GitLabAiCatalogTriggerConditionsOperator.class, GitLabAiCatalogTriggerConditionsOperator::value);

    private final String value;

    GitLabAiCatalogTriggerConditionsOperator(final String value) {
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
    public static GitLabAiCatalogTriggerConditionsOperator of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog trigger conditions operator");
    }
}
