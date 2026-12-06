package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackagesProtectionRulePackageType {
    CONAN("CONAN"),
    HELM("HELM"),
    GENERIC("GENERIC"),
    MAVEN("MAVEN"),
    NPM("NPM"),
    NUGET("NUGET"),
    PYPI("PYPI"),
    RUBYGEMS("RUBYGEMS"),
    TERRAFORM_MODULE("TERRAFORM_MODULE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPackagesProtectionRulePackageType> VALUE_INDEX =
            EnumUtils.index(GitLabPackagesProtectionRulePackageType.class, constant -> constant.value);

    private final String value;

    GitLabPackagesProtectionRulePackageType(final String value) {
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
    public static GitLabPackagesProtectionRulePackageType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
