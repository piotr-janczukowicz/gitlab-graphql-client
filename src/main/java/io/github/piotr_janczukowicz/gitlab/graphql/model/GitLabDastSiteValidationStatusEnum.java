package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDastSiteValidationStatusEnum {
    PENDING_VALIDATION("PENDING_VALIDATION"),
    INPROGRESS_VALIDATION("INPROGRESS_VALIDATION"),
    PASSED_VALIDATION("PASSED_VALIDATION"),
    FAILED_VALIDATION("FAILED_VALIDATION");

    private static final EnumUtils.ValueIndex<GitLabDastSiteValidationStatusEnum> VALUE_INDEX =
            EnumUtils.index(GitLabDastSiteValidationStatusEnum.class, GitLabDastSiteValidationStatusEnum::value);

    private final String value;

    GitLabDastSiteValidationStatusEnum(final String value) {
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
    public static GitLabDastSiteValidationStatusEnum of(final String value) {
        return VALUE_INDEX.require(value, "dast site validation status enum");
    }
}
