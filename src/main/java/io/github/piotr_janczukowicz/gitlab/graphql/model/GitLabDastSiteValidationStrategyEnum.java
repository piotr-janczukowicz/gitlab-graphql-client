package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDastSiteValidationStrategyEnum {
    TEXT_FILE("TEXT_FILE"),
    HEADER("HEADER"),
    META_TAG("META_TAG");

    private static final EnumUtils.ValueIndex<GitLabDastSiteValidationStrategyEnum> VALUE_INDEX =
            EnumUtils.index(GitLabDastSiteValidationStrategyEnum.class, GitLabDastSiteValidationStrategyEnum::value);

    private final String value;

    GitLabDastSiteValidationStrategyEnum(final String value) {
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
    public static GitLabDastSiteValidationStrategyEnum of(final String value) {
        return VALUE_INDEX.require(value, "dast site validation strategy enum");
    }
}
