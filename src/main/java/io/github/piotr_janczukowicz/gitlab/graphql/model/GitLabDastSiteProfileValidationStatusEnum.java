package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDastSiteProfileValidationStatusEnum {
    NONE("NONE"),
    PENDING_VALIDATION("PENDING_VALIDATION"),
    INPROGRESS_VALIDATION("INPROGRESS_VALIDATION"),
    PASSED_VALIDATION("PASSED_VALIDATION"),
    FAILED_VALIDATION("FAILED_VALIDATION"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDastSiteProfileValidationStatusEnum> VALUE_INDEX = EnumUtils.index(
            GitLabDastSiteProfileValidationStatusEnum.class, GitLabDastSiteProfileValidationStatusEnum::value);

    private final String value;

    GitLabDastSiteProfileValidationStatusEnum(final String value) {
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
    public static GitLabDastSiteProfileValidationStatusEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
