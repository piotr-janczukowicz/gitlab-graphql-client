package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackageTypeEnum {
    MAVEN("MAVEN"),
    NPM("NPM"),
    CONAN("CONAN"),
    NUGET("NUGET"),
    PYPI("PYPI"),
    COMPOSER("COMPOSER"),
    GENERIC("GENERIC"),
    GOLANG("GOLANG"),
    DEBIAN("DEBIAN"),
    RUBYGEMS("RUBYGEMS"),
    HELM("HELM"),
    TERRAFORM_MODULE("TERRAFORM_MODULE"),
    RPM("RPM"),
    ML_MODEL("ML_MODEL"),
    CARGO("CARGO"),
    SWIFT("SWIFT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPackageTypeEnum> VALUE_INDEX =
            EnumUtils.index(GitLabPackageTypeEnum.class, constant -> constant.value);

    private final String value;

    GitLabPackageTypeEnum(final String value) {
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
    public static GitLabPackageTypeEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
